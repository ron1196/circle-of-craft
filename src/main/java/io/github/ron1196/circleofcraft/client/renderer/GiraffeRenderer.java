package io.github.ron1196.circleofcraft.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.client.model.GiraffeBabyModel;
import io.github.ron1196.circleofcraft.client.model.GiraffeModel;
import io.github.ron1196.circleofcraft.entity.animal.GiraffeEntity;
import io.github.ron1196.circleofcraft.event.ClientEvents;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class GiraffeRenderer extends MobRenderer<GiraffeEntity, HierarchicalModel<GiraffeEntity>> {

    private static final ResourceLocation ADULT = CircleOfCraftMod.id("textures/entity/giraffe/giraffe.png");
    private static final ResourceLocation BABY = CircleOfCraftMod.id("textures/entity/giraffe/giraffe_baby.png");

    private final HierarchicalModel<GiraffeEntity> adult;
    private final HierarchicalModel<GiraffeEntity> baby;

    public GiraffeRenderer(EntityRendererProvider.Context context) {
        super(context, new GiraffeModel<>(context.bakeLayer(ClientEvents.GIRAFFE_LAYER)), GiraffeEntity.SHADOW_RADIUS);
        this.adult = this.model;
        this.baby = new GiraffeBabyModel<>(context.bakeLayer(ClientEvents.GIRAFFE_BABY_LAYER));
        this.addLayer(new GiraffeOverlayLayer(this));
    }

    @Override
    public void render(
            @NotNull GiraffeEntity entity,
            float entityYaw,
            float partialTick,
            @NotNull PoseStack poseStack,
            @NotNull MultiBufferSource buffer,
            int packedLight) {
        this.model = entity.isBaby() ? this.baby : this.adult;
        this.shadowRadius = entity.isBaby() ? GiraffeEntity.SHADOW_RADIUS * 0.5F : GiraffeEntity.SHADOW_RADIUS;
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull GiraffeEntity entity) {
        return entity.isBaby() ? BABY : ADULT;
    }
}
