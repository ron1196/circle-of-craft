package io.github.ron1196.circleofcraft.entity.hostile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class TermiteQueenAssetsTest {

    @Test
    void approvedGeoHasExpectedBonesAndCuboids() throws IOException {
        JsonObject root = readJson("assets/circleofcraft/geo/entity/termite_queen.geo.json");
        JsonArray bones = root.getAsJsonArray("minecraft:geometry")
                .get(0)
                .getAsJsonObject()
                .getAsJsonArray("bones");

        assertEquals(13, bones.size(), "Approved model must have 13 bones");
        int cubes = 0;
        for (JsonElement element : bones) {
            JsonObject bone = element.getAsJsonObject();
            if (bone.has("cubes")) {
                cubes += bone.getAsJsonArray("cubes").size();
            }
        }
        assertEquals(220, cubes, "Approved model must preserve all 220 cuboids");
    }

    @Test
    void approvedTextureIs512x512Png() throws IOException {
        try (InputStream stream = resource("assets/circleofcraft/textures/entity/termite_queen.png");
                DataInputStream data = new DataInputStream(stream)) {
            byte[] signature = data.readNBytes(8);
            assertEquals((byte) 0x89, signature[0]);
            assertEquals('P', signature[1]);
            assertEquals('N', signature[2]);
            assertEquals('G', signature[3]);
            data.readInt(); // IHDR chunk length
            data.readInt(); // IHDR chunk type
            int width = data.readInt();
            int height = data.readInt();
            assertEquals(512, width);
            assertEquals(512, height);
        }
    }

    @Test
    void allNineApprovedAnimationsPresentWithExactLengthAndLoopMode() throws IOException {
        JsonObject animations = readJson("assets/circleofcraft/animations/entity/termite_queen.animation.json")
                .getAsJsonObject("animations");

        Map<String, double[]> expected = Map.of(
                "animation.termite_queen.idle", new double[] {6.0, 1},
                "animation.termite_queen.walk", new double[] {2.4, 1},
                "animation.termite_queen.attack", new double[] {0.7, 0},
                "animation.termite_queen.death", new double[] {0.8, 0},
                "animation.termite_queen.summon", new double[] {1.5, 0},
                "animation.termite_queen.hurt", new double[] {0.4, 0},
                "animation.termite_queen.alert", new double[] {1.1, 0},
                "animation.termite_queen.combat_idle", new double[] {3.0, 1},
                "animation.termite_queen.enraged", new double[] {1.8, 0});

        assertEquals(expected.size(), animations.size());
        for (var entry : expected.entrySet()) {
            JsonObject clip = animations.getAsJsonObject(entry.getKey());
            assertNotNull(clip, "Missing animation: " + entry.getKey());
            assertEquals(entry.getValue()[0], clip.get("animation_length").getAsDouble(), 1e-6);
            boolean expectedLoop = entry.getValue()[1] == 1;
            boolean actualLoop = clip.has("loop") && clip.get("loop").getAsBoolean();
            assertEquals(expectedLoop, actualLoop, "Loop mismatch for " + entry.getKey());
        }
    }

    @Test
    void customSoundsAndSubtitlesArePackagedAndRegistered() throws IOException {
        JsonObject sounds = readJson("assets/circleofcraft/sounds.json");
        JsonObject lang = readJson("assets/circleofcraft/lang/en_us.json");

        List<String> keys = List.of(
                "entity.termite_queen.summon_tap",
                "entity.termite_queen.summon_release",
                "entity.termite_queen.enraged");

        for (String key : keys) {
            JsonObject entry = sounds.getAsJsonObject(key);
            assertNotNull(entry, "Missing sounds.json entry: " + key);
            String subtitleKey = entry.get("subtitle").getAsString();
            assertEquals("subtitles.circleofcraft." + key, subtitleKey);
            assertTrue(lang.has(subtitleKey), "Missing en_us.json subtitle: " + subtitleKey);

            String soundRef = entry.getAsJsonArray("sounds").get(0).getAsString();
            assertTrue(soundRef.startsWith("circleofcraft:"));
            String oggPath = "assets/circleofcraft/sounds/" + soundRef.substring("circleofcraft:".length()) + ".ogg";
            try (InputStream ogg = resource(oggPath)) {
                byte[] header = ogg.readNBytes(4);
                assertEquals('O', header[0], "Invalid OGG header for " + oggPath);
                assertEquals('g', header[1]);
                assertEquals('g', header[2]);
                assertEquals('S', header[3]);
            }
        }
    }

    private static JsonObject readJson(String path) throws IOException {
        try (InputStream stream = resource(path);
                InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        }
    }

    private static InputStream resource(String path) {
        InputStream stream = TermiteQueenAssetsTest.class.getClassLoader().getResourceAsStream(path);
        assertNotNull(stream, "Missing classpath resource: " + path);
        return stream;
    }
}
