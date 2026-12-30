package io.github.ron1196.circleofcraft.entity;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;

class LionAnimationsTest {

    @Test
    void babiesNeverSelectAlternateSleepPose() {
        assertFalse(LionAnimations.useAlternateSleepPose(true, 0));
        assertFalse(LionAnimations.useAlternateSleepPose(true, 1));
        assertFalse(LionAnimations.useAlternateSleepPose(true, 42));
        assertFalse(LionAnimations.useAlternateSleepPose(true, -2));
    }

    @Test
    void adultsAlternateSleepPoseByUuidHash() {
        assertTrue(LionAnimations.useAlternateSleepPose(false, 0));
        assertFalse(LionAnimations.useAlternateSleepPose(false, 1));
        assertTrue(LionAnimations.useAlternateSleepPose(false, 42));
        assertFalse(LionAnimations.useAlternateSleepPose(false, -1));
    }

    @Test
    void asleepLionTexturesHaveVisibleClosedEyelids() throws IOException {
        for (String name : new String[] {"lion.png", "lioness.png"}) {
            Path path = Path.of("src/main/resources/assets/circleofcraft/textures/entity/lion", name);
            BufferedImage img = ImageIO.read(path.toFile());

            int babyFurLuma = luminance(img.getRGB(97, 22));
            for (int x : new int[] {95, 96, 99, 100}) {
                assertTrue(
                        luminance(img.getRGB(x, 22)) + 60 < babyFurLuma,
                        name + " baby asleep eye pixel (" + x + ", 22) should be darker than fur");
            }

            int adultFurLuma = luminance(img.getRGB(12, 95));
            for (int x : new int[] {9, 10, 11, 14, 15, 16}) {
                assertTrue(
                        luminance(img.getRGB(x, 97)) + 60 < adultFurLuma,
                        name + " adult asleep eye pixel (" + x + ", 97) should be darker than fur");
            }
        }
    }

    private static int luminance(int argb) {
        int r = (argb >> 16) & 0xFF;
        int g = (argb >> 8) & 0xFF;
        int b = argb & 0xFF;
        return (r * 299 + g * 587 + b * 114) / 1000;
    }
}
