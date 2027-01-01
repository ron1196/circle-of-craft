package io.github.ron1196.circleofcraft.quest.actions;

import io.github.ron1196.circleofcraft.entity.animal.ZazuEntity;
import io.github.ron1196.circleofcraft.entity.npc.SarabiEntity;
import io.github.ron1196.circleofcraft.entity.npc.SimbaEntity;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.PathNavigationRegion;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathFinder;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import net.minecraft.world.phys.Vec3;

/** A route from a promontory participant's current position to its mark, owned only by the live ceremony. */
final class CeremonyArrival {
    private final Mob actor;
    private final Deque<Vec3> steps = new ArrayDeque<>();
    private final float finalYaw;
    private final float finalPitch;
    private final double speed;
    private boolean walking;

    CeremonyArrival(Mob actor, Vec3 mark, float yaw, float pitch) {
        this.actor = actor;
        finalYaw = yaw;
        finalPitch = pitch;
        actor.getNavigation().stop();
        speed = actor instanceof SimbaEntity ? 0.064 : actor instanceof ZazuEntity ? 0.18 : 0.1;
        Vec3 start = actor.position();
        if (actor instanceof ZazuEntity) {
            double rise = Math.min(3, start.distanceTo(mark) * 0.4);
            for (int i = 1; i < 16; i++) {
                double u = i / 16.0;
                steps.add(start.lerp(mark, u).add(0, 4 * rise * u * (1 - u), 0));
            }
        } else if (start.distanceToSqr(mark) > 2.25) {
            // Find walkable blocks even under the den roof. The heightmap there is the cliff above.
            BlockPos from = actor.blockPosition();
            BlockPos to = BlockPos.containing(mark);
            PathNavigationRegion region = new PathNavigationRegion(
                    actor.level(),
                    new BlockPos(
                            Math.min(from.getX(), to.getX()) - 8,
                            Math.min(from.getY(), to.getY()) - 8,
                            Math.min(from.getZ(), to.getZ()) - 8),
                    new BlockPos(
                            Math.max(from.getX(), to.getX()) + 8,
                            Math.max(from.getY(), to.getY()) + 8,
                            Math.max(from.getZ(), to.getZ()) + 8));
            Path path =
                    new PathFinder(new WalkNodeEvaluator(), 4096).findPath(region, actor, Set.of(to), 120f, 0, 1.5f);
            if (path != null) {
                for (int i = 1; i < path.getNodeCount(); i++) {
                    Vec3 point = path.getEntityPosAtNode(actor, i);
                    if (point.distanceToSqr(mark) < 1.5) break;
                    addGroundStep(point);
                }
            }
        }
        if (actor instanceof ZazuEntity) steps.add(mark);
        else addGroundStep(mark);
    }

    /**
     * Finds solid terrain ground at (x, z) by scanning beneath tree logs, leaves, and grass plants
     * so savannah animals never spawn or route onto acacia canopies.
     */
    static int findPlainGroundY(Level level, int x, int z) {
        int top = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
        int minY = Math.max(level.getMinBuildHeight() + 2, top - 28);
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos(x, top, z);
        for (int y = top; y >= minY; y--) {
            cursor.setY(y - 1);
            BlockState below = level.getBlockState(cursor);
            if (below.isAir()
                    || below.canBeReplaced()
                    || isTreeBlock(below)
                    || !below.getFluidState().isEmpty()) {
                continue;
            }
            if (below.blocksMotion()) {
                return y;
            }
        }
        return top;
    }

    static boolean isTreeBlock(BlockState state) {
        return state.is(BlockTags.LOGS) || state.is(BlockTags.LEAVES);
    }

    static boolean hasClearHeadroom(Level level, int x, int groundY, int z) {
        BlockPos base = new BlockPos(x, groundY, z);
        BlockState floor = level.getBlockState(base.below());
        if (!floor.blocksMotion()
                || isTreeBlock(floor)
                || !floor.getFluidState().isEmpty()) {
            return false;
        }
        for (int dy = 0; dy < 3; dy++) {
            BlockState above = level.getBlockState(base.above(dy));
            if (above.blocksMotion()
                    || isTreeBlock(above)
                    || !above.getFluidState().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private void addGroundStep(Vec3 next) {
        Vec3 previous = steps.isEmpty() ? actor.position() : steps.getLast();
        // Clear the vertical riser first on ascent and keep the paws up until past it on descent.
        if (Math.abs(next.y - previous.y) > 0.5 && previous.distanceToSqr(next) < 12) {
            Vec3 edge = previous.lerp(next, next.y > previous.y ? 0.27 : 0.73);
            steps.add(new Vec3(edge.x, Math.max(previous.y, next.y), edge.z));
        }
        steps.add(next);
    }

    private double fraction(Vec3 delta) {
        if (actor instanceof ZazuEntity) return Math.min(1, speed / delta.length());
        // Cap horizontal stride independently of the vertical step.
        return 1 / Math.max(1, Math.max(delta.horizontalDistance() / speed, Math.abs(delta.y) / 0.21));
    }

    boolean walking() {
        return walking;
    }

    boolean tick() {
        walking = false;
        if (!actor.isAlive()) return true;
        actor.setDeltaMovement(Vec3.ZERO);
        actor.fallDistance = 0;
        if (actor instanceof SarabiEntity queen && !queen.isStandingForCeremony()) return false;
        while (steps.size() > 1 && actor.distanceToSqr(steps.getFirst()) < 1.0E-6) steps.removeFirst();
        Vec3 delta = steps.getFirst().subtract(actor.position());
        double distance = delta.length();
        boolean atMark = steps.size() == 1 && distance < 1.0E-3;
        float desired = delta.horizontalDistanceSqr() < 1.0E-6
                ? finalYaw
                : (float) (Mth.atan2(delta.z, delta.x) * Mth.RAD_TO_DEG) - 90;
        float yaw = Mth.approachDegrees(actor.getYRot(), desired, 12);
        actor.setYRot(yaw);
        actor.yBodyRot = yaw;
        actor.setYHeadRot(yaw);
        actor.setXRot(Mth.approachDegrees(actor.getXRot(), atMark ? finalPitch : 0, 4));
        if (atMark) return Mth.degreesDifferenceAbs(yaw, finalYaw) < 1;
        if (Mth.degreesDifferenceAbs(yaw, desired) > 35) return false;
        if (distance > 0) {
            actor.setPos(actor.position().add(delta.scale(fraction(delta))));
            actor.setOnGround(!(actor instanceof ZazuEntity) || (steps.size() == 1 && distance <= speed));
            walking = true;
        }
        return false;
    }
}
