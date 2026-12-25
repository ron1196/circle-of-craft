package io.github.ron1196.circleofcraft.entity;

import java.util.Locale;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;

/**
 * Shared animation clip definitions, eyelid blink schedule, and GeckoLib controller registration
 * for Mufasa. State, serial, and elapsed ticks come from the synchronized entity.
 */
public interface MufasaMotion {

    /** Intended walk speed in blocks/sec authored for {@link Clip#WALK}. */
    double WALK_REFERENCE_SPEED = 0.65625D;

    /** Intended run speed in blocks/sec authored for {@link Clip#RUN}. */
    double RUN_REFERENCE_SPEED = 2.411D;

    Clip mufasaClip();

    int mufasaElapsedTicks();

    default int mufasaClipSerial() {
        return 0;
    }

    enum Clip {
        IDLE(120, true),
        WALK(24, true),
        RUN(14, true),
        SWIPE_RIGHT(18, false),
        SWIPE_LEFT(18, false),
        ROAR(58, false),
        BITE(16, false),
        HURT(12, false),
        DEATH(34, false),
        SIT(70, true),
        LIE_DOWN(32, false),
        LIE(72, true),
        SLEEP(100, true),
        LOOK_AROUND(76, false),
        MANE_SHAKE(26, false),
        NUZZLE(48, false),
        INTIMIDATE(46, false),
        JUMP(13, false),
        FALL(20, true),
        LAND(14, false),
        SWIM(30, true),
        STAND_TO_SIT(26, false),
        SIT_TO_STAND(24, false),
        DOZE(34, false),
        WAKE(26, false),
        RISE(30, false);

        public final int ticks;
        public final boolean repeats;
        public final RawAnimation motion;

        Clip(int ticks, boolean repeats) {
            this.ticks = ticks;
            this.repeats = repeats;
            String id = "animation.mufasa." + name().toLowerCase(Locale.ROOT);
            this.motion = RawAnimation.begin().thenPlay(id);
        }

        public boolean canTrack() {
            return switch (this) {
                case IDLE, WALK, RUN, SIT, LIE, SWIM -> true;
                default -> false;
            };
        }
    }

    default int mufasaLid() {
        Clip clip = mufasaClip();
        int elapsed = Math.max(0, mufasaElapsedTicks());
        int t = clip.repeats ? elapsed % clip.ticks : Math.min(elapsed, clip.ticks);
        return switch (clip) {
            case IDLE -> switch (t) {
                case 49, 52, 53 -> 1;
                case 50, 51 -> 2;
                default -> 0;
            };
            case HURT -> switch (t) {
                case 2, 3, 4 -> 2;
                default -> 0;
            };
            case DEATH -> switch (t) {
                case 20 -> 1;
                case 9,
                        10,
                        11,
                        12,
                        13,
                        14,
                        15,
                        16,
                        17,
                        18,
                        19,
                        21,
                        22,
                        23,
                        24,
                        25,
                        26,
                        27,
                        28,
                        29,
                        30,
                        31,
                        32,
                        33,
                        34 -> 2;
                default -> 0;
            };
            case SLEEP -> 2;
            case MANE_SHAKE -> switch (t) {
                case 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18 -> 2;
                default -> 0;
            };
            case NUZZLE -> switch (t) {
                case 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30 -> 2;
                default -> 0;
            };
            case DOZE -> switch (t) {
                case 16, 17 -> 1;
                case 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34 -> 2;
                default -> 0;
            };
            case WAKE -> switch (t) {
                case 13 -> 1;
                case 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12 -> 2;
                default -> 0;
            };
            default -> 0;
        };
    }

    static <T extends LivingEntity & GeoEntity & MufasaMotion> void register(
            T entity, AnimatableManager.ControllerRegistrar controllers) {
        final int[] lastSerial = {-1};
        controllers.add(new AnimationController<>(entity, "mufasa", 2, state -> {
            Clip clip = entity.mufasaClip();
            int serial = entity.mufasaClipSerial();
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
