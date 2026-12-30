package io.github.ron1196.circleofcraft.entity;

import java.util.Locale;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;

/**
 * Shared animation clip definitions and GeckoLib controller registration for Sarabi. State, serial,
 * and elapsed ticks come from the synchronized entity.
 */
public interface SarabiMotion {

    /** Intended walk speed in blocks/sec authored for {@link Clip#WALK}. */
    double WALK_REFERENCE_SPEED = 0.65625D;

    /** Intended run speed in blocks/sec authored for {@link Clip#RUN}. */
    double RUN_REFERENCE_SPEED = 2.4107D;

    Clip sarabiClip();

    int sarabiElapsedTicks();

    default int sarabiClipSerial() {
        return 0;
    }

    String sarabiEyeTexture();

    enum Clip {
        IDLE(120, true),
        WALK(24, true),
        RUN(14, true),
        BITE(16, false),
        SWIPE_RIGHT(18, false),
        HURT(12, false),
        DEATH(34, false),
        STAND_TO_SIT(26, false),
        SIT(70, true),
        SIT_TO_STAND(24, false),
        LIE_DOWN(32, false),
        LIE(72, true),
        DOZE(34, false),
        SLEEP(100, true),
        WAKE(26, false),
        RISE(30, false),
        LOOK_AROUND(76, false),
        BLINK(8, false),
        EAR_TWITCH(21, false),
        ROAR(58, false),
        GROWL(46, false),
        REGAL_STANCE(82, true),
        PROTECTIVE_STANCE(52, false),
        NUZZLE(48, false),
        GROOMING(80, false),
        SORROW(73, false),
        DEFIANCE(56, false),
        TALKING(64, true);

        public final int ticks;
        public final boolean repeats;
        public final String shortName;
        public final String animationId;
        public final RawAnimation motion;

        Clip(int ticks, boolean repeats) {
            this.ticks = ticks;
            this.repeats = repeats;
            this.shortName = name().toLowerCase(Locale.ROOT);
            this.animationId = "animation.sarabi." + this.shortName;
            this.motion = RawAnimation.begin().thenPlay(this.animationId);
        }

        public boolean canTrack() {
            return switch (this) {
                case IDLE, WALK, RUN, SIT, LIE, TALKING -> true;
                default -> false;
            };
        }
    }

    static <T extends LivingEntity & GeoEntity & SarabiMotion> void register(
            T entity, AnimatableManager.ControllerRegistrar controllers) {
        final int[] lastSerial = {-1};
        controllers.add(new AnimationController<>(entity, "sarabi", 2, state -> {
            Clip clip = entity.sarabiClip();
            int serial = entity.sarabiClipSerial();
            if (serial != lastSerial[0]) {
                lastSerial[0] = serial;
                if (!clip.repeats) {
                    state.getController().forceAnimationReset();
                }
            }
            double blocksPerSecond = Math.hypot(entity.getX() - entity.xo, entity.getZ() - entity.zo) * 20.0D;
            if (clip == Clip.WALK) {
                state.getController().setAnimationSpeed(Mth.clamp(blocksPerSecond / WALK_REFERENCE_SPEED, 0.75D, 2.5D));
            } else if (clip == Clip.RUN) {
                state.getController().setAnimationSpeed(Mth.clamp(blocksPerSecond / RUN_REFERENCE_SPEED, 0.75D, 2.0D));
            } else {
                state.getController().setAnimationSpeed(1.0D);
            }
            return state.setAndContinue(clip.motion);
        }));
    }
}
