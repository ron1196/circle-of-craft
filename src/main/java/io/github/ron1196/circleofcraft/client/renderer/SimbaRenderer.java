package io.github.ron1196.circleofcraft.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.client.model.LionBabyModel;
import io.github.ron1196.circleofcraft.client.model.SimbaModel;
import io.github.ron1196.circleofcraft.entity.npc.SimbaEntity;
import io.github.ron1196.circleofcraft.event.ClientEvents;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class SimbaRenderer extends MobRenderer<SimbaEntity, HierarchicalModel<SimbaEntity>> {

    private static final ResourceLocation TEXTURE = CircleOfCraftMod.id("textures/entity/simba/simba.png");

    private final HierarchicalModel<SimbaEntity> adult;
    private final HierarchicalModel<SimbaEntity> baby;

    public SimbaRenderer(EntityRendererProvider.Context context) {
        super(context, new SimbaModel<>(context.bakeLayer(ClientEvents.SIMBA_LAYER)), 0.5F);
        this.adult = this.model;
        this.baby = new LionBabyModel<>(context.bakeLayer(ClientEvents.SIMBA_BABY_LAYER));
    }

    @Override
    public void render(
            @NotNull SimbaEntity entity,
            float entityYaw,
            float partialTick,
            @NotNull PoseStack poseStack,
            @NotNull MultiBufferSource buffer,
            int packedLight) {
        this.model = entity.isBaby() ? this.baby : this.adult;
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull SimbaEntity entity) {
        return TEXTURE;
    }
}
