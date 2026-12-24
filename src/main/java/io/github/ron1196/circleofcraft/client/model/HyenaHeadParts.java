package io.github.ron1196.circleofcraft.client.model;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.HyenaAppearance;
import java.util.EnumMap;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** The same skull, ear and jaw subtrees used by the full-size mobs. */
public final class HyenaHeadParts {
    private static final EnumMap<HyenaAppearance, ResourceLocation> TEXTURES = new EnumMap<>(HyenaAppearance.class);

    static {
        for (HyenaAppearance skin : HyenaAppearance.values()) {
            TEXTURES.put(skin, CircleOfCraftMod.id("textures/entity/" + skin.texture + ".png"));
        }
    }

    public static ResourceLocation texture(HyenaAppearance skin) {
        return TEXTURES.get(skin);
    }

    public final ModelPart head;
    private final ModelPart jaw;

    public HyenaHeadParts(ModelPart baked) {
        head = baked.getChild("root").getChild("body").getChild("head");
        jaw = head.getChild("mandible");
    }

    public void pose(float floor, float scale, float open, float pitch, float yaw) {
        // Center the muzzle and keep the lower jaw above the support surface as it opens.
        head.setPos(0, floor - scale * (5.42F + 4.9F * Mth.sin(open)), scale * 6.1F);
        head.xScale = head.yScale = head.zScale = scale;
        head.setRotation(pitch, yaw, 0);
        jaw.xRot = open;
    }

    public static float poweredJaw(boolean skeletal, float ticks) {
        if (skeletal) {
            float snap = Mth.sin(ticks * Mth.PI / 5F);
            return 0.48F * snap * snap;
        }
        float beat = Mth.sin(ticks * Mth.PI / 8F);
        return beat * beat * (0.42F + 0.15F * Mth.cos(ticks * Mth.PI / 12F));
    }
}
