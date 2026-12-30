package io.github.ron1196.circleofcraft.entity;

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
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class SarabiAssetsAndEyesTest {

    private static final List<String> EXPECTED_BONES = List.of(
            "root",
            "body",
            "neck",
            "head",
            "jaw",
            "ear_R",
            "ear_L",
            "fore_R",
            "forearm_R",
            "front_paw_R",
            "hind_R",
            "shin_R",
            "ankle_R",
            "back_paw_R",
            "fore_L",
            "forearm_L",
            "front_paw_L",
            "hind_L",
            "shin_L",
            "ankle_L",
            "back_paw_L",
            "tail_1",
            "tail_2",
            "tail_3",
            "tail_4",
            "tail_5",
            "tail_6",
            "tail_7");

    private static final Set<String> HOLD_CLIPS =
            Set.of("death", "stand_to_sit", "lie_down", "doze", "wake");

    @Test
    void approvedGeoHasExpectedIdentifierBonesAndCuboids() throws IOException {
        JsonObject geo = readJson("assets/circleofcraft/geo/entity/sarabi.geo.json")
                .getAsJsonArray("minecraft:geometry")
                .get(0)
                .getAsJsonObject();

        JsonObject description = geo.getAsJsonObject("description");
        assertEquals("geometry.sarabi", description.get("identifier").getAsString());
        assertEquals(1024, description.get("texture_width").getAsInt());
        assertEquals(512, description.get("texture_height").getAsInt());

        JsonArray bones = geo.getAsJsonArray("bones");
        assertEquals(28, bones.size(), "Approved Sarabi rig must have 28 bones");
        List<String> actualBoneNames = new ArrayList<>();
        int cubes = 0;
        for (JsonElement element : bones) {
            JsonObject bone = element.getAsJsonObject();
            actualBoneNames.add(bone.get("name").getAsString());
            if (bone.has("cubes")) {
                cubes += bone.getAsJsonArray("cubes").size();
            }
        }
        assertEquals(EXPECTED_BONES, actualBoneNames);
        assertEquals(116, cubes, "Approved Sarabi model must preserve all 116 cuboids");
    }

    @Test
    void allThreeEyelidTexturesAre1024x512Pngs() throws IOException {
        for (String path : List.of(
                "assets/circleofcraft/textures/entity/sarabi.png",
                "assets/circleofcraft/textures/entity/sarabi_half.png",
                "assets/circleofcraft/textures/entity/sarabi_closed.png")) {
            try (InputStream stream = resource(path);
                    DataInputStream data = new DataInputStream(stream)) {
                byte[] signature = data.readNBytes(8);
                assertEquals((byte) 0x89, signature[0], path);
                assertEquals('P', signature[1], path);
                assertEquals('N', signature[2], path);
                assertEquals('G', signature[3], path);
                data.readInt(); // IHDR length
                data.readInt(); // IHDR type
                assertEquals(1024, data.readInt(), path);
                assertEquals(512, data.readInt(), path);
            }
        }
    }

    @Test
    void all28AnimationsMatchSarabiMotionClips() throws IOException {
        JsonObject animations = readJson("assets/circleofcraft/animations/entity/sarabi.animation.json")
                .getAsJsonObject("animations");

        assertEquals(28, SarabiMotion.Clip.values().length);
        assertEquals(28, animations.size());

        for (SarabiMotion.Clip clip : SarabiMotion.Clip.values()) {
            JsonObject json = animations.getAsJsonObject(clip.animationId);
            assertNotNull(json, "Missing animation: " + clip.animationId);
            assertEquals(clip.ticks / 20.0D, json.get("animation_length").getAsDouble(), 1e-6, clip.animationId);

            JsonElement loop = json.get("loop");
            assertNotNull(loop, "Missing loop field on " + clip.animationId);
            if (HOLD_CLIPS.contains(clip.shortName)) {
                assertEquals("hold_on_last_frame", loop.getAsString(), clip.animationId);
            } else {
                assertEquals(clip.repeats, loop.getAsBoolean(), clip.animationId);
            }
        }
    }

    @Test
    void referenceSpeedsMatchAuthoredMotion() {
        assertEquals(0.65625D, SarabiMotion.WALK_REFERENCE_SPEED, 1e-9);
        assertEquals(2.4107D, SarabiMotion.RUN_REFERENCE_SPEED, 1e-9);
    }

    @Test
    void sarabiEyesFollowsSleepDozeWakeBlinkAndRandomIdleBlinks() {
        SarabiEyes eyes = new SarabiEyes(42L);

        // Sleep keeps eyes closed throughout the loop
        for (int t = 0; t < 120; t++) {
            eyes.tick("sleep", t);
            assertEquals("circleofcraft:textures/entity/sarabi_closed.png", eyes.texture());
        }

        // Doze closes eyelids and holds closed at and past tick 34
        eyes.tick("doze", 0);
        assertEquals("circleofcraft:textures/entity/sarabi.png", eyes.texture());
        eyes.tick("doze", 18);
        assertEquals("circleofcraft:textures/entity/sarabi_half.png", eyes.texture());
        eyes.tick("doze", 20);
        assertEquals("circleofcraft:textures/entity/sarabi_closed.png", eyes.texture());
        eyes.tick("doze", 50);
        assertEquals("circleofcraft:textures/entity/sarabi_closed.png", eyes.texture());

        // Wake opens eyes before lifting head
        eyes.tick("wake", 0);
        assertEquals("circleofcraft:textures/entity/sarabi_closed.png", eyes.texture());
        eyes.tick("wake", 6);
        assertEquals("circleofcraft:textures/entity/sarabi_half.png", eyes.texture());
        eyes.tick("wake", 12);
        assertEquals("circleofcraft:textures/entity/sarabi.png", eyes.texture());

        // Deliberate blink closes then reopens
        eyes.tick("blink", 0);
        assertEquals("circleofcraft:textures/entity/sarabi.png", eyes.texture());
        eyes.tick("blink", 1);
        assertEquals("circleofcraft:textures/entity/sarabi_half.png", eyes.texture());
        eyes.tick("blink", 2);
        assertEquals("circleofcraft:textures/entity/sarabi_closed.png", eyes.texture());
        eyes.tick("blink", 6);
        assertEquals("circleofcraft:textures/entity/sarabi.png", eyes.texture());

        // Death keeps approved open eyes
        eyes.tick("death", 33);
        assertEquals("circleofcraft:textures/entity/sarabi.png", eyes.texture());

        // Idle triggers randomized blinks within 160 ticks
        SarabiEyes idleEyes = new SarabiEyes(12345L);
        boolean sawHalf = false;
        boolean sawClosed = false;
        for (int t = 0; t < 160; t++) {
            idleEyes.tick("idle", t);
            if ("circleofcraft:textures/entity/sarabi_half.png".equals(idleEyes.texture())) {
                sawHalf = true;
            }
            if ("circleofcraft:textures/entity/sarabi_closed.png".equals(idleEyes.texture())) {
                sawClosed = true;
            }
        }
        assertTrue(sawHalf && sawClosed, "Idle should perform randomized half and closed eye blink frames");
    }

    private static JsonObject readJson(String path) throws IOException {
        try (InputStream stream = resource(path);
                InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        }
    }

    private static InputStream resource(String path) {
        InputStream stream = SarabiAssetsAndEyesTest.class.getClassLoader().getResourceAsStream(path);
        assertNotNull(stream, "Missing classpath resource: " + path);
        return stream;
    }
}
