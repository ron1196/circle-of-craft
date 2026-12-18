package io.github.ron1196.circleofcraft.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.client.model.LionBabyModel;
import io.github.ron1196.circleofcraft.client.model.LionModel;
import io.github.ron1196.circleofcraft.entity.animal.LionEntity;
import io.github.ron1196.circleofcraft.event.ClientEvents;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class LionRenderer extends MobRenderer<LionEntity, HierarchicalModel<LionEntity>> {

    private static final ResourceLocation MANED_TEXTURE = CircleOfCraftMod.id("textures/entity/lion/lion.png");
    private static final ResourceLocation MANELESS_TEXTURE = CircleOfCraftMod.id("textures/entity/lion/lioness.png");

    private final HierarchicalModel<LionEntity> adult;
    private final HierarchicalModel<LionEntity> baby;

    public LionRenderer(EntityRendererProvider.Context context) {
        super(context, new LionModel<>(context.bakeLayer(ClientEvents.LION_LAYER)), LionEntity.SHADOW_RADIUS);
        this.adult = this.model;
        this.baby = new LionBabyModel<>(context.bakeLayer(ClientEvents.LION_BABY_LAYER));
    }

    @Override
    public void render(
            @NotNull LionEntity entity,
            float entityYaw,
            float partialTick,
            @NotNull PoseStack poseStack,
            @NotNull MultiBufferSource buffer,
            int packedLight) {
        this.model = entity.isBaby() ? this.baby : this.adult;
        this.shadowRadius = entity.isBaby() ? LionEntity.SHADOW_RADIUS * 0.45F : LionEntity.SHADOW_RADIUS;
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull LionEntity entity) {
        return entity.shouldShowMane() ? MANED_TEXTURE : MANELESS_TEXTURE;
    }
}
