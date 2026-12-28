/*
 * Copyright 2026 TerminalMC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.terminalmc.nocapes.util;

public class Capes {
    ///
    /// Given the cape texture file, the SHA256 hash can normally be found and verified using a
    /// simple Python script shown below.
    ///
    /// ```
    /// import hashlib
    /// with open("Valentine_Cape_(texture).png", 'rb') as file:
    ///     print(f"https://textures.minecraft.net/texture/{hashlib.sha256(file.read()).hexdigest()}")
    /// ```
    ///
    /// This method does not currently (2025-04-11) work on the Home and Menace capes, probably due
    /// to their revisions. The original IDs are below.
    ///
    /// - Home: `4b5de481e1b41f51c678155ff965c7e9526c7c641aaaf97a501916c7cb101c4b`
    /// - Menace: `b1fc59bc3de3cda3ed4d99c3d65b721c57cec900ece350cbda6f451099e078e7`
    ///
    /// Cape textures that have not been added to this list will be reported in a chat message when
    /// detected in-game by [dev.terminalmc.nocapes.NoCapes#checkInConfig]. Since 1.21.9, this can
    /// be done quickly for new capes by using [NameMC](https://namemc.com/capes) to find a profile
    /// with the new cape equipped, then using the `/fetchprofile` command in-game to retrieve it.
    ///
    /// Each new cape should be added to the top of this list initially. Then, on a subsequent
    /// update when most of the profiles who will get the cape already have it, it should be moved
    /// to its position in ascending order of rarity as per [NameMC](https://namemc.com/capes).
    ///
    public static final String[] CAPES = {
            //
            // New capes (newest first)
            //

            // Avalanche
            "c275a6908ba69d659dbe4bfbb238d976b49f466c5147942a14c1b11e3360f77a",
            // Winter Wings
            "1c4803aeca9de2a7a493a400313d084db932e2a5f512461cbc2e5586850b55a0",
            // Cold Shoulder
            "55032453be4d78f15d16b12c39147fbf904a25c026e977173eb16d095d81eb9b",
            // Pounce
            "68132f1cd400305b4f8e96657cafb8b3449aefd22cb543061a9854c80a9b51e0",

            //
            // Older capes (most common first)
            //

            // Migrator
            "2340c0e03dd24a11b15a8b33c2a7e9e32abb2051b2481d0ba7defd635ca7a933",
            // Pan
            "28de4a81688ad18b49e735a273e086c18f1e3966956123ccb574034c06f5d336",
            // Common
            "5ec930cdd2629c8771655c60eebeb867b4b6559b0e6d3bc71c40c96347fa03f0",
            // 15th Anniversary
            "cd9d82ab17fd92022dbd4a86cde4c382a7540e117fae7b9a2853658505a80625",
            // Vanilla
            "f9a76537647989f9a0b6d001e320dac591c359e9e61a31f4ce11c88f207f0ad4",
            // Cherry Blossom
            "afd553b39358a24edfe3b8a9a939fa5fa4faa4d9a9c3d6af8eafb377fa05c2bb",
            // Purple Heart (Twitch)
            "cb40a92e32b57fd732a00fc325e7afb00a7ca74936ad50d8e860152e482cfbde",
            // Follower's (TikTok)
            "569b7f2a1d00d26f30efe3f9ab9ac817b1e6d35f4f3cfb0324ef2d328223d350",
            // Menace (TikTok)
            "dbc21e222528e30dc88445314f7be6ff12d3aeebc3c192054fba7e3b3f8c77b1",
            // Aurora
            "7c418dfbd37412a55e9f1425c9807a591ad10cf71b1edb576a587be9114c277f",
            // Copper
            "5e6f3193e74cd16cdd6637d9bae5484e3a37ff2a14c2d157c659a07810b1bdca",
            // Home (Twitch)
            "1de21419009db483900da6298a1e6cbf9f1bc1523a0dcdc16263fab150693edd",
            // Mojang Office
            "5c29410057e32abec02d870ecb52ec25fb45ea81e785a7854ae8429d7236ca26",
            // Builder
            "2c579968c64c1719740fd8c2a451461879b238002574fce48f7d1a7c36a1c7d4",
            // Founder's
            "99aba02ef05ec6aa4d42db8ee43796d6cd50e4b2954ab29f0caeb85f96bf52a1",
            // Yearn
            "308b32a9e303155a0b4262f9e5483ad4a22e3412e84fe8385a0bdd73dc41fa89",
            // Zombie Horse
            "a3f6e4f14801f3ea55e3d95b9b4ef3b5e8802d947f669de93d6ec4b9354a436b",
            // MCC 15th Year
            "56c35628fe1c4d59dd52561a3d03bfa4e1a76d397c8b9c476c2f77cb6aebb1df",
            // Hero
            "bb384a1079b9a6f2811520c7991b6e8150d02e5a96457e44509e30822f72f38e",
            // Twisted
            "24aafc451aa2cc34ddc7265211678585c0ef4da4d32edb75ecec1bd8b5408381",
            // Minecraft Experience
            "7658c5025c77cfac7574aab3af94a46a8886e3b7722a895255fbf22ab8652434",
            // Snow Golem
            "8ceca07cadf7ab8ece2cb9506f440ea3c69c28f6e0aec1c01b7c0e995ab40295",
            // Moonlight Trail
            "fe8a02dfe9e390e44ff33d69feef9d3943f76d3901015bbd50f0b67722d288bd",
            // MineCon 2016
            "e7dfea16dc83c97df01a12fabbd1216359c0cd0ea42f9999b6e97c584963e980",
            // MineCon 2015
            "b0cc08840700447322d953a02b965f1d65a13a603bf64b17c803c21446fe1635",
            // MineCon 2013
            "153b1a0dfcbae953cdeb6f2c2bf6bf79943239b1372780da44bcbb29273131da",
            // Crafter
            "479eacefa3cdd7aca94207f36c0dd449653ddf259daf40544a5866baf05eee22",
            // MineCon 2012
            "a2e8d97ec79100e90a75d369d1b3ba81273c4f82bc1b737e934eed4a854be1b6",
            // MineCon 2011
            "953cac8b779fe41383e675ee2b86071a71658f2180f56fbce8aa315ea70e2ed6",
            // Realms Mapmaker
            "17912790ff164b93196f08ba71d0e62129304776d0f347334f8a6eae509f8a56",
            // Mojang
            "5786fe99be377dfb6858859f926c4dbc995751e91cee373468c5fbf4865e7151",
            // Mojang Studios
            "9e507afc56359978a3eb3e32367042b853cddd0995d17d0da995662913fb00f7",
            // Translator
            "1bf91499701404e21bd46b0191d63239a4ef76ebde88d27e4d430ac211df681e",
            // Mojira Moderator
            "ae677f7d98ac70a533713518416df4452fe5700365c09cf45d0d156ea9396551",
            // Mojang (Classic)
            "8f120319222a9f4a104e2f5cb97b2cda93199a2ee9e1585cb8d09d6f687cb761",
            // Cobalt
            "ca35c56efe71ed290385f4ab5346a1826b546a54d519e6a3ff01efa01acce81",
            // Scrolls
            "3efadf6510961830f9fcc077f19b4daf286d502b5f5aafbd807c7bbffcaca245",
            // Translator (Chinese)
            "2262fb1d24912209490586ecae98aca8500df3eff91f2a07da37ee524e7e3cb6",
            // Turtle
            "5048ea61566353397247d2b7d946034de926b997d5e66c86483dfb1e031aee95",
            // dB
            "bcfbe84c6542a4a5c213c1cacf8979b5e913dcb4ad783a8b80e3c4a7d5c8bdac",
            // Millionth Customer
            "70efffaf86fe5bc089608d3cb297d3e276b9eb7a8f9f2fe6659c23a2d8b18edf",
            // Prismarine
            "d8f8d13a1adf9636a16c31d47f3ecc9bb8d8533108aa5ad2a01b13b1a0c55eac",
            // Snowman
            "23ec737f18bfe4b547c95935fc297dd767bb84ee55bfd855144d279ac9bfd9fe",
            // Spade
            "2e002d5e1758e79ba51d08d92a0f3a95119f2f435ae7704916507b6c565a7da8",
            // Translator (Japanese)
            "ca29f5dd9e94fb1748203b92e36b66fda80750c87ebc18d6eafdb0e28cc1d05f",

            //
            // Extra capes (newest first)
            //

            // Menace (old version)
            "b1fc59bc3de3cda3ed4d99c3d65b721c57cec900ece350cbda6f451099e078e7",
            // Home (old version)
            "4b5de481e1b41f51c678155ff965c7e9526c7c641aaaf97a501916c7cb101c4b",
            // MineCon 2012 (no elytra)
            "c3af7fb821254664558f28361158ca73303c9a85e96e5251102958d7ed60c4a3",
    };
}
