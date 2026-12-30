package io.github.ron1196.circleofcraft.client.model;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.SarabiMotion;
import io.github.ron1196.circleofcraft.entity.npc.RafikiEntity;
import io.github.ron1196.circleofcraft.entity.npc.SarabiEntity;
import io.github.ron1196.circleofcraft.entity.npc.SimbaEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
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
        if (sarabi.isDeadOrDying()) return;
        SimbaEntity cub = sarabi.ceremonyCub();
        if (cub != null) {
            followCub(sarabi, cub, state.getPartialTick());
            return;
        }
        if (!sarabi.sarabiClip().canTrack()) {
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

    private static float ease(float value) {
        float u = Mth.clamp(value, 0, 1);
        return u * u * (3 - 2 * u);
    }

    private void followCub(SarabiEntity sarabi, SimbaEntity cub, float partial) {
        CoreGeoBone neck = getAnimationProcessor().getBone("neck");
        CoreGeoBone head = getAnimationProcessor().getBone("head");
        if (neck == null || head == null) return;
        // Match SimbaRenderer during the lift rather than following delayed network positions.
        RafikiEntity host = cub.presenter();
        double clock = host == null ? -1 : host.presentationTick(partial);
        float size = cub.cubRenderScale();
        Vec3 feet = clock >= 0 ? host.cubPosition(clock, size) : cub.getPosition(partial);
        Vec3 delta = feet.subtract(sarabi.getPosition(partial));
        float body = Mth.rotLerp(partial, sarabi.yBodyRotO, sarabi.yBodyRot);
        float bearing = (float) (Mth.atan2(delta.z, delta.x) * Mth.RAD_TO_DEG) - 90;
        float yaw = Mth.clamp(Mth.wrapDegrees(body - bearing) * 1.18f, -54, 54);
        float pitch = (float) (Mth.atan2(delta.y + size * 0.90 - 1.5, Math.max(0.8, delta.horizontalDistance() - 1))
                * Mth.RAD_TO_DEG);
        float weight = clock < 0 ? 1 : ease((float) clock / 12);
        float bow = 0;
        if (sarabi.sarabiClip() == SarabiMotion.Clip.NUZZLE) {
            float t = sarabi.sarabiElapsedTicks() + partial;
            bow = ease(Math.min(t / 15, (SarabiMotion.Clip.NUZZLE.ticks - t) / 14));
            weight *= ease((SarabiMotion.Clip.NUZZLE.ticks - t) / 10);
        }
        // Transfer the downward reach to the neck, preserving the cheek roll and side sweep.
        float neckPitch = Mth.lerp(bow, pitch * 0.44f, -47 + 32 * (size - 0.55f));
        float headPitch = Mth.lerp(bow, pitch * 0.56f, 4);
        neck.setRotX(Mth.lerp(weight, neck.getRotX(), neckPitch * Mth.DEG_TO_RAD + bow * neck.getRotX()));
        head.setRotX(Mth.lerp(weight, head.getRotX(), headPitch * Mth.DEG_TO_RAD + bow * head.getRotX()));
        neck.setRotY(Mth.lerp(weight, neck.getRotY(), (1 - bow) * yaw * 0.48f * Mth.DEG_TO_RAD + bow * neck.getRotY()));
        head.setRotY(Mth.lerp(weight, head.getRotY(), (1 - bow) * yaw * 0.52f * Mth.DEG_TO_RAD + bow * head.getRotY()));
    }
}
