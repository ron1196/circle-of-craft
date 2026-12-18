package io.github.ron1196.circleofcraft.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.animal.GiraffeEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

/**
 * Colored neck band. The saddle is a part of the giraffe model and uses the main texture.
 */
public class GiraffeOverlayLayer extends RenderLayer<GiraffeEntity, HierarchicalModel<GiraffeEntity>> {

    private static final String[] TIE_NAMES = {
        "tie", "tie_white", "tie_blue", "tie_yellow", "tie_red", "tie_purple", "tie_green", "tie_black"
    };

    public GiraffeOverlayLayer(RenderLayerParent<GiraffeEntity, HierarchicalModel<GiraffeEntity>> parent) {
        super(parent);
    }

    @Override
    public void render(
            @NotNull PoseStack poseStack,
            @NotNull MultiBufferSource buffer,
            int packedLight,
            @NotNull GiraffeEntity giraffe,
            float limbSwing,
            float limbSwingAmount,
            float partialTick,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        if (giraffe.isBaby()) {
            return;
        }
        int tie = giraffe.getTie();
        if (tie < 0 || tie >= TIE_NAMES.length) {
            return;
        }
        ResourceLocation tieTexture = CircleOfCraftMod.id("textures/entity/giraffe/" + TIE_NAMES[tie] + ".png");
        renderColoredCutoutModel(
                getParentModel(), tieTexture, poseStack, buffer, packedLight, giraffe, 1.0F, 1.0F, 1.0F);
    }
}
