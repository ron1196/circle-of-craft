package io.github.ron1196.circleofcraft.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.client.model.ZebraBabyModel;
import io.github.ron1196.circleofcraft.client.model.ZebraModel;
import io.github.ron1196.circleofcraft.entity.animal.ZebraEntity;
import io.github.ron1196.circleofcraft.event.ClientEvents;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class ZebraRenderer extends MobRenderer<ZebraEntity, HierarchicalModel<ZebraEntity>> {

    private static final ResourceLocation ADULT = CircleOfCraftMod.id("textures/entity/zebra/zebra.png");
    private static final ResourceLocation BABY = CircleOfCraftMod.id("textures/entity/zebra/zebra_baby.png");

    private final HierarchicalModel<ZebraEntity> adult;
    private final HierarchicalModel<ZebraEntity> baby;

    public ZebraRenderer(EntityRendererProvider.Context context) {
        super(context, new ZebraModel<>(context.bakeLayer(ClientEvents.ZEBRA_LAYER)), ZebraEntity.SHADOW_RADIUS);
        this.adult = this.model;
        this.baby = new ZebraBabyModel<>(context.bakeLayer(ClientEvents.ZEBRA_BABY_LAYER));
    }

    @Override
    public void render(
            @NotNull ZebraEntity entity,
            float entityYaw,
            float partialTick,
            @NotNull PoseStack poseStack,
            @NotNull MultiBufferSource buffer,
            int packedLight) {
        this.model = entity.isBaby() ? this.baby : this.adult;
        this.shadowRadius = entity.isBaby() ? ZebraEntity.SHADOW_RADIUS * 0.5F : ZebraEntity.SHADOW_RADIUS;
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull ZebraEntity entity) {
        return entity.isBaby() ? BABY : ADULT;
    }
}
