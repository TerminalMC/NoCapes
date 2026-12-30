package dev.terminalmc.nocapes.util;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * A simple script to partially automate sorting of capes in lang files based on a list in a source
 * file.
 * <p>
 * <b>Note:</b> this file is designed to be executed from the project root directory.
 */
class SortCapes {
    
    public static void main(String[] args) throws Exception {
        try {
            File capesFile = new File("common/src/main/java/dev/terminalmc/nocapes/util/Capes.java");
            if (!capesFile.isFile()) {
                throw new IllegalArgumentException("Could not find capes file: "
                                                   + capesFile.getAbsolutePath());
            }
            
            System.out.println("Reading capes file: " + capesFile.getPath());
            Pattern capePattern = Pattern.compile("\"([0-9a-f]{63,64})\",");
            List<String> capes = Files.readAllLines(capesFile.toPath()).stream().map((l) -> {
                Matcher m = capePattern.matcher(l.strip());
                return m.matches()
                    ? m.group(1)
                    : "";
            }).filter((l) -> !l.isBlank()).toList();
            
            if (capes.isEmpty()) {
                throw new IllegalArgumentException(
                    "No capes found in file. Is the file path and regex pattern correct?");
            }
            
            File langDir = new File("common/src/main/resources/assets/nocapes/lang");
            if (!langDir.isDirectory()) {
                throw new IllegalArgumentException("Could not find lang dir: "
                                                   + langDir.getAbsolutePath());
            }
            
            System.out.println("Collecting files from lang dir: " + langDir.getPath());
            List<Path> langFilePaths = new ArrayList<>();
            try (Stream<Path> paths = Files.list(langDir.toPath())) {
                paths.filter(Files::isRegularFile)
                     .filter((p) -> p.getFileName().toString().endsWith(".json"))
                     .forEach(langFilePaths::add);
            }
            
            if (langFilePaths.isEmpty()) {
                throw new IllegalArgumentException(
                    "No lang files found in dir. Is the path correct?");
            }
            
            Pattern translationPattern = Pattern.compile(
                "\\s+\"cape\\.nocapes\\.([0-9a-f]{63,64})\": \".*?\",?");
            for (Path langFilePath : langFilePaths) {
                System.out.println("Sorting capes in lang file: " + langFilePath);
                List<String> langFileLines = Files.readAllLines(langFilePath);
                
                List<String> linesBefore = new ArrayList<>();
                List<String> langFileCapes = new ArrayList<>();
                List<String[]> capeLines = new ArrayList<>();
                List<String> linesAfter = new ArrayList<>();
                
                for (String line : langFileLines) {
                    Matcher m = translationPattern.matcher(line);
                    if (m.matches()) {
                        langFileCapes.add(m.group(1));
                        capeLines.add(new String[]{m.group(1), line});
                    }
                    else if (capeLines.isEmpty()) {
                        linesBefore.add(line);
                    }
                    else {
                        linesAfter.add(line);
                    }
                }
                
                // check that all capes are present
                for (String cape : capes) {
                    if (!langFileCapes.contains(cape)) {
                        throw new IllegalArgumentException("Lang file is missing cape: " + cape);
                    }
                }
                for (String cape : langFileCapes) {
                    if (!capes.contains(cape)) {
                        throw new IllegalArgumentException("Lang file has extra cape: " + cape);
                    }
                }
                
                // sort and recompile
                capeLines.sort(Comparator.comparingInt(capeLine -> capes.indexOf(capeLine[0])));
                List<String> newLangFileLines = new ArrayList<>();
                newLangFileLines.addAll(linesBefore);
                capeLines.forEach((capeLine) -> newLangFileLines.add(capeLine[1]));
                newLangFileLines.addAll(linesAfter);
                
                // fix up commas
                boolean hasSeenQuote = false;
                for (int i = newLangFileLines.size() - 1; i >= 0; i--) {
                    String line = newLangFileLines.get(i);
                    if (line.contains("\"")) {
                        if (hasSeenQuote) {
                            // non-final content line must end with comma
                            if (!line.endsWith(",")) {
                                line = line + ",";
                                newLangFileLines.set(i, line);
                            }
                        }
                        else {
                            // final content line must not end with comma
                            if (line.endsWith(",")) {
                                line = line.substring(0, line.length() - 1);
                                newLangFileLines.set(i, line);
                            }
                        }
                        hasSeenQuote = true;
                    }
                    
                }
                
                Files.write(langFilePath, newLangFileLines);
                
                String langFileText = Files.readString(langFilePath);
                if (langFileText.contains("\r\n")) {
                    System.out.println("Converting line endings to LF");
                    langFileText = langFileText.replace("\r\n", "\n");
                    Files.write(langFilePath, langFileText.getBytes());
                }
            }
        } catch (Throwable ex) {
            System.err.println("Unexpected error while executing SortCapes#main:");
            ex.printStackTrace();
            throw ex;
        }
    }
}
