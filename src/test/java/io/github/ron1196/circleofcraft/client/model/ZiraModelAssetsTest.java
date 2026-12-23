package io.github.ron1196.circleofcraft.client.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import javax.imageio.ImageIO;
import net.minecraft.client.model.geom.ModelPart;
import org.junit.jupiter.api.Test;

class ZiraModelAssetsTest {

    private static final Map<String, Integer> EXPECTED_CLIPS = Map.of(
            "idle", 80,
            "walk", 24,
            "run", 13,
            "attack", 12,
            "combat_idle", 60,
            "hurt", 6,
            "talking", 40,
            "riding", 40,
            "rage_roar", 40,
            "death", 20);

    @Test
    void modelBakesAndPlaysAllTenClips() {
        ModelPart baked = ZiraModel.createBodyLayer().bakeRoot();
        ZiraModel model = new ZiraModel(baked);

        for (var entry : EXPECTED_CLIPS.entrySet()) {
            String clip = entry.getKey();
            int ticks = entry.getValue();
            model.play(clip, 0.0F);
            model.play(clip, ticks * 0.5F);
            model.play(clip, ticks);
        }
    }

    @Test
    void ziraTextureIs256x256Png() throws IOException {
        Path texture = Path.of("src/main/resources/assets/circleofcraft/textures/entity/zira.png");
        assertTrue(Files.exists(texture), "Missing Zira texture: " + texture);
        BufferedImage img = ImageIO.read(texture.toFile());
        assertEquals(256, img.getWidth(), "Expected 256px wide Zira texture");
        assertEquals(256, img.getHeight(), "Expected 256px tall Zira texture");
    }
}
