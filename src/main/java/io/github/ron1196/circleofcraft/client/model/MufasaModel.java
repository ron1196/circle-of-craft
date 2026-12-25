package io.github.ron1196.circleofcraft.client.model;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.npc.MufasaEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public final class MufasaModel extends DefaultedEntityGeoModel<MufasaEntity> {

    private static final ResourceLocation[] COATS = {
        CircleOfCraftMod.id("textures/entity/mufasa.png"),
        CircleOfCraftMod.id("textures/entity/mufasa_lid1.png"),
        CircleOfCraftMod.id("textures/entity/mufasa_lid2.png")
    };

    public MufasaModel() {
        super(CircleOfCraftMod.id(MufasaEntity.REGISTRY_NAME), true);
    }

    @Override
    public @NotNull ResourceLocation getTextureResource(@NotNull MufasaEntity lion) {
        int lid = lion.mufasaLid();
        return COATS[Mth.clamp(lid, 0, COATS.length - 1)];
    }

    @Override
    public void setCustomAnimations(
            @NotNull MufasaEntity lion, long instanceId, @NotNull AnimationState<MufasaEntity> state) {
        if (!lion.mufasaClip().canTrack() || lion.isDeadOrDying()) {
            return;
        }
        CoreGeoBone head = getAnimationProcessor().getBone("head");
        EntityModelData look = state.getData(DataTickets.ENTITY_MODEL_DATA);
        if (head == null || look == null) {
            return;
        }
        head.setRotX(head.getRotX() + Mth.clamp(look.headPitch(), -13.0F, 16.0F) * Mth.DEG_TO_RAD);
        head.setRotY(head.getRotY() + Mth.clamp(look.netHeadYaw(), -24.0F, 24.0F) * Mth.DEG_TO_RAD);
    }
}
