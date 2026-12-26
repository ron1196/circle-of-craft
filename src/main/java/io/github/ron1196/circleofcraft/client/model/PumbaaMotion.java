package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.ron1196.circleofcraft.entity.npc.PumbaaGesture;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Arrays;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.zip.GZIPInputStream;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;

/** Uses the Blender sample clock. Positions are in model pixels and Euler channels in degrees. */
final class PumbaaMotion {
    enum Clip {
        IDLE,
        WALK,
        RUN,
        ATTACK,
        JUMP,
        EAT_BUGS,
        FART,
        COOK_BOX,
        TALK,
        LAUGH,
        SLEEP
    }

    private record Track(int frames, boolean loop, float[][] values) {}

    private static final String RESOURCE = "/assets/circleofcraft/animations/pumbaa.bin.gz";
    private static final String[] PATHS = {
        "",
        "body",
        "body/head",
        "body/tail",
        "body/forel",
        "body/hindl",
        "body/forer",
        "body/hindr",
        "body/head/pinna_l",
        "body/head/lid_l",
        "body/head/pinna_r",
        "body/head/lid_r",
        "body/head/mandible",
        "body/head/lining",
        "body/head/mane",
        "body/tail/brush",
        "body/forel/forelKnee",
        "body/forel/forelKnee/forelFoot",
        "body/hindr/hindrKnee",
        "body/hindr/hindrKnee/hindrFoot",
        "body/forer/forerKnee",
        "body/forer/forerKnee/forerFoot",
        "body/hindl/hindlKnee",
        "body/hindl/hindlKnee/hindlFoot"
    };
    private static final Track[] TRACKS = readTracks();
    private static final float FRAME_RATE = 24F / 20F;
    private final ModelPart[] joints = new ModelPart[PATHS.length];
    private final float[] pose = new float[PATHS.length * 6];
    private final PoseStack contacts = new PoseStack();
    private final ModelPart[][] limbs = new ModelPart[4][3];
    private final Map<Mob, State> states = new WeakHashMap<>();

    private static final class State {
        float lastSwing, lastTick, phase, sleepWeight;
        float attackStart = -1000F, jumpStart = -1000F, landing = -1000F;
        boolean swinging, airborne;
    }

    PumbaaMotion(ModelPart root) {
        for (int i = 0; i < PATHS.length; i++) {
            ModelPart part = root;
            if (!PATHS[i].isEmpty()) {
                for (String child : PATHS[i].split("/")) part = part.getChild(child);
            }
            joints[i] = part;
        }
        int index = 0;
        for (String leg : new String[] {"forel", "forer", "hindl", "hindr"}) {
            ModelPart upper = joints[1].getChild(leg);
            ModelPart knee = upper.getChild(leg + "Knee");
            limbs[index++] = new ModelPart[] {upper, knee, knee.getChild(leg + "Foot")};
        }
    }

    private static Track[] readTracks() {
        var stream = PumbaaMotion.class.getResourceAsStream(RESOURCE);
        if (stream == null) throw new IllegalStateException("Missing " + RESOURCE);
        try (var input = new DataInputStream(new GZIPInputStream(stream))) {
            if (input.readInt() != 0x504D4131 || input.readInt() != PATHS.length) {
                throw new IOException("Pumbaa animation rig mismatch");
            }
            Track[] tracks = new Track[Clip.values().length];
            for (Clip clip : Clip.values()) {
                if (!input.readUTF().equals(clip.name())) throw new IOException("Unexpected clip order");
                int count = input.readInt();
                if (count < 1 || count > 4096) throw new IOException("Invalid clip duration");
                boolean loop = input.readBoolean();
                float[][] frames = new float[count + 1][PATHS.length * 6];
                for (float[] frame : frames) {
                    for (int i = 0; i < frame.length; i++) frame[i] = input.readFloat();
                }
                tracks[clip.ordinal()] = new Track(count, loop, frames);
            }
            if (input.read() != -1) throw new IOException("Extra Pumbaa animation data");
            return tracks;
        } catch (IOException e) {
            throw new UncheckedIOException("Loading " + RESOURCE, e);
        }
    }

    private static float ease(float t) {
        float f = Mth.clamp(t, 0F, 1F);
        return f * f * (3 - 2 * f);
    }

    private void sample(Clip clip, float frame, float alpha) {
        if (alpha <= 0F) return;
        Track track = TRACKS[clip.ordinal()];
        int n = track.frames;
        float t = track.loop ? ((frame % n + n) % n) : Mth.clamp(frame, 0F, (float) n);
        int i = Math.min((int) t, n - 1);
        float u = t - i;
        float[] a = track.values[i > 0 ? i - 1 : (track.loop ? n - 1 : 1)];
        float[] b = track.values[i], c = track.values[i + 1];
        float[] d = track.values[i + 2 <= n ? i + 2 : (track.loop ? 1 : n - 1)];
        for (int ch = 0; ch < pose.length; ch++) {
            float m = (c[ch] - a[ch]) * .5F;
            float v = (d[ch] - b[ch]) * .5F;
            float delta = c[ch] - b[ch];
            float value = b[ch] + u * (m + u * (3 * delta - 2 * m - v + u * (m + v - 2 * delta)));
            pose[ch] += alpha * (value - pose[ch]);
        }
    }

    private void commit() {
        for (int i = 0; i < joints.length; i++) {
            ModelPart joint = joints[i];
            int j = i * 6;
            joint.resetPose();
            joint.xRot += pose[j] * Mth.DEG_TO_RAD;
            joint.yRot += pose[j + 1] * Mth.DEG_TO_RAD;
            joint.zRot += pose[j + 2] * Mth.DEG_TO_RAD;
            joint.x += pose[j + 3];
            joint.y += pose[j + 4];
            joint.z += pose[j + 5];
        }
    }

    // Blending two rotations can move a corner through the floor even if both keys are grounded.
    // Project the three half-edges of each oriented hoof onto the vertical model axis.
    private void correctGroundContact() {
        contacts.pushPose();
        joints[0].translateAndRotate(contacts);
        joints[1].translateAndRotate(contacts);
        float bottom = 1.5F;
        for (ModelPart[] leg : limbs) {
            contacts.pushPose();
            for (ModelPart part : leg) part.translateAndRotate(contacts);
            var matrix = contacts.last().pose();
            float extent = 1.5F * Math.abs(matrix.m01()) + Math.abs(matrix.m11()) + 1.5F * Math.abs(matrix.m21());
            bottom = Math.max(bottom, matrix.m31() + extent / 16F);
            contacts.popPose();
        }
        contacts.popPose();
        joints[0].y -= (bottom - 1.5F) * 16F;
    }

    void preview(Clip clip, float frame) {
        Arrays.fill(pose, 0F);
        sample(clip, frame, 1F);
        commit();
    }

    private static Clip gesture(byte id) {
        return switch (id) {
            case PumbaaGesture.ATTACK -> Clip.ATTACK;
            case PumbaaGesture.JUMP -> Clip.JUMP;
            case PumbaaGesture.EAT_BUGS -> Clip.EAT_BUGS;
            case PumbaaGesture.FART -> Clip.FART;
            case PumbaaGesture.COOK_BOX -> Clip.COOK_BOX;
            case PumbaaGesture.TALK -> Clip.TALK;
            case PumbaaGesture.LAUGH -> Clip.LAUGH;
            default -> null;
        };
    }

    // The client may still report a newly tracked, stationary mob as airborne.
    // Test a thin slice under its feet so idle and gait animation can start
    // before the next ground-state packet. Ignore walls and nearby entities.
    private static boolean airborne(Mob mob) {
        if (mob == null || mob.onGround() || mob.isInWater() || mob.isPassenger()) return false;
        var box = mob.getBoundingBox();
        var feet = new net.minecraft.world.phys.AABB(
                box.minX + .001D,
                box.minY - .02D,
                box.minZ + .001D,
                box.maxX - .001D,
                box.minY + .001D,
                box.maxZ - .001D);
        return !mob.level().getBlockCollisions(mob, feet).iterator().hasNext();
    }

    void play(Mob mob, float swing, float amount, float ticks, float yaw, float pitch) {
        State state = states.computeIfAbsent(mob, key -> new State());
        float dt = Mth.clamp(ticks - state.lastTick, 0F, 5F);
        float run = ease((amount - .38F) / .25F);
        float stride = Mth.lerp(run, 3F, 5.25F);
        state.phase = (state.phase + (swing - state.lastSwing) / stride) % 1F;
        state.lastTick = ticks;
        state.lastSwing = swing;
        byte cue = 0;
        float elapsed = 0;
        if (mob instanceof PumbaaGesture actor) {
            cue = actor.pumbaaGesture();
            elapsed = (ticks - actor.pumbaaGestureTick()) * FRAME_RATE;
        }
        boolean sleeping = mob != null && (mob.isSleeping() || cue == PumbaaGesture.SLEEP);
        boolean air = airborne(mob);
        boolean swinging = mob != null && mob.swinging;
        if (swinging && !state.swinging) state.attackStart = ticks;
        if (air && !state.airborne) state.jumpStart = ticks;
        if (!air && state.airborne) state.landing = ticks;
        state.airborne = air;
        state.swinging = swinging;
        state.sleepWeight = Mth.clamp(state.sleepWeight + (sleeping ? dt : -dt) / 9F, 0F, 1F);
        Clip active = gesture(cue);
        if (active != null && elapsed >= TRACKS[active.ordinal()].frames) active = null;
        boolean physicalJump = false;
        if (active == null) {
            if (air || ticks - state.landing < 6F) {
                active = Clip.JUMP;
                elapsed = air
                        ? Math.min(21F, 7F + (ticks - state.jumpStart) * FRAME_RATE)
                        : 23F + (ticks - state.landing) * FRAME_RATE;
                physicalJump = true;
            } else if ((ticks - state.attackStart) * FRAME_RATE < 28F) {
                active = Clip.ATTACK;
                elapsed = (ticks - state.attackStart) * FRAME_RATE;
            }
        }
        blend(ticks, state.phase, amount, run, active, elapsed, ease(state.sleepWeight), physicalJump, yaw, pitch);
    }

    void blend(
            float ticks,
            float phase,
            float amount,
            float run,
            Clip active,
            float elapsed,
            float sleep,
            boolean physicalJump,
            float yaw,
            float pitch) {
        Arrays.fill(pose, 0F);
        float moving = ease((amount - .005F) / .08F);
        sample(Clip.IDLE, ticks * FRAME_RATE, 1F);
        sample(Clip.WALK, phase * 24F, moving);
        sample(Clip.RUN, phase * 16F, moving * run);
        float focus = 1F;
        if (active != null) {
            float remaining = TRACKS[active.ordinal()].frames - elapsed;
            float action = ease(elapsed / 4F) * ease(remaining / 4F);
            sample(active, elapsed, action);
            if (physicalJump || active == Clip.COOK_BOX) pose[4] *= 1F - action;
            focus -= action * (active == Clip.TALK ? .42F : 1F);
        }
        sample(Clip.SLEEP, ticks * FRAME_RATE, sleep);
        commit();
        correctGroundContact();
        ModelPart head = joints[2];
        head.yRot += Mth.clamp(yaw, -30F, 30F) * Mth.DEG_TO_RAD * focus * (1F - sleep);
        head.xRot += Mth.clamp(pitch, -16F, 17F) * Mth.DEG_TO_RAD * focus * (1F - sleep);
    }
}
