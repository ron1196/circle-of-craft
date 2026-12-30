package io.github.ron1196.circleofcraft.client.model;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.npc.SarabiEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public final class SarabiModel extends DefaultedEntityGeoModel<SarabiEntity> {

    private static final String OPEN_PATH = "circleofcraft:textures/entity/sarabi.png";
    private static final String HALF_PATH = "circleofcraft:textures/entity/sarabi_half.png";
    private static final String CLOSED_PATH = "circleofcraft:textures/entity/sarabi_closed.png";

    private static final ResourceLocation OPEN_TEXTURE = CircleOfCraftMod.id("textures/entity/sarabi.png");
    private static final ResourceLocation HALF_TEXTURE = CircleOfCraftMod.id("textures/entity/sarabi_half.png");
    private static final ResourceLocation CLOSED_TEXTURE = CircleOfCraftMod.id("textures/entity/sarabi_closed.png");

    public SarabiModel() {
        super(CircleOfCraftMod.id(SarabiEntity.REGISTRY_NAME), true);
    }

    @Override
    public @NotNull ResourceLocation getTextureResource(@NotNull SarabiEntity sarabi) {
        String texture = sarabi.sarabiEyeTexture();
        if (CLOSED_PATH.equals(texture)) {
            return CLOSED_TEXTURE;
        }
        if (HALF_PATH.equals(texture)) {
            return HALF_TEXTURE;
        }
        if (OPEN_PATH.equals(texture)) {
            return OPEN_TEXTURE;
        }
        ResourceLocation parsed = ResourceLocation.tryParse(texture);
        return parsed != null ? parsed : OPEN_TEXTURE;
    }

    @Override
    public void setCustomAnimations(
            @NotNull SarabiEntity sarabi, long instanceId, @NotNull AnimationState<SarabiEntity> state) {
        if (!sarabi.sarabiClip().canTrack() || sarabi.isDeadOrDying()) {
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
