package io.github.ron1196.circleofcraft.entity.ai;

import io.github.ron1196.circleofcraft.entity.animal.ElephantEntity;
import io.github.ron1196.circleofcraft.entity.animal.FlamingoEntity;
import io.github.ron1196.circleofcraft.entity.animal.HippoEntity;
import io.github.ron1196.circleofcraft.entity.animal.ModAnimal;
import io.github.ron1196.circleofcraft.quest.actions.PrideRockQuestActions;
import io.github.ron1196.circleofcraft.world.terrain.PrideRockLandmark;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

/**
 * Native Minecraft pathfinding goal that walks savannah herds from across the Pride Lands into the
 * Pride Rock ceremony amphitheater using real MoveControl, LookControl, JumpControl, and vanilla
 * walk animations — then hands them cleanly back to their regular AI when the ceremony ends.
 */
public final class CeremonyGatherGoal extends Goal {

    private static final double BASE_ARRIVAL_RADIUS = 2.4D;
    private static final double OUTER_CROWD_RADIUS_SQ = 6.5D * 6.5D;
    private static final double STEP_WAYPOINT_DISTANCE = 14.0D;
    private static final int STUCK_CHECK_INTERVAL = 25;

    private final ModAnimal animal;
    private int repathCooldown;
    private int stuckTicks;
    private int detourSign = 1;
    private boolean settledInCrowd;
    private double lastCheckX;
    private double lastCheckZ;

    public CeremonyGatherGoal(ModAnimal animal) {
        this.animal = animal;
        // Claim MOVE and LOOK (not JUMP) so FloatGoal still keeps swimming animals afloat in ponds.
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        return PrideRockQuestActions.getSpectatorTarget(animal) != null;
    }

    @Override
    public boolean canContinueToUse() {
        return PrideRockQuestActions.getSpectatorTarget(animal) != null;
    }

    @Override
    public boolean isInterruptable() {
        return false;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void start() {
        this.repathCooldown = 0;
        this.stuckTicks = 0;
        this.settledInCrowd = false;
        this.detourSign = animal.getRandom().nextBoolean() ? 1 : -1;
        this.lastCheckX = animal.getX();
        this.lastCheckZ = animal.getZ();
        if (animal instanceof FlamingoEntity flamingo && flamingo.isStanding()) {
            flamingo.setStanding(false);
        }
    }

    @Override
    public void stop() {
        this.settledInCrowd = false;
        this.stuckTicks = 0;
        animal.setSprinting(false);
        animal.getNavigation().stop();
        if (animal instanceof FlamingoEntity flamingo && flamingo.isStanding()) {
            flamingo.setStanding(false);
        }
    }

    @Override
    public void tick() {
        Vec3 target = PrideRockQuestActions.getSpectatorTarget(animal);
        if (target == null) return;

        double dx = target.x - animal.getX();
        double dz = target.z - animal.getZ();
        double horizDistSq = dx * dx + dz * dz;

        double arrivalRadius = Math.max(BASE_ARRIVAL_RADIUS, animal.getBbWidth() + 1.0D);
        if (horizDistSq <= arrivalRadius * arrivalRadius || (settledInCrowd && horizDistSq <= OUTER_CROWD_RADIUS_SQ)) {
            settledInCrowd = true;
            animal.setSprinting(false);
            if (!animal.getNavigation().isDone()) {
                animal.getNavigation().stop();
            }
            lookTowardCeremony();
            if (PrideRockQuestActions.consumeSpectatorHop(animal) && animal.onGround()) {
                animal.getJumpControl().jump();
            }
            return;
        }
        settledInCrowd = false;

        if (animal instanceof FlamingoEntity flamingo && flamingo.isStanding()) {
            flamingo.setStanding(false);
        }

        // Detect stalled pathfinding (trees, boulders, ponds, or other large animals) and pick a lateral detour.
        stuckTicks++;
        boolean forceDetour = false;
        if (stuckTicks >= STUCK_CHECK_INTERVAL) {
            double movedSq = (animal.getX() - lastCheckX) * (animal.getX() - lastCheckX)
                    + (animal.getZ() - lastCheckZ) * (animal.getZ() - lastCheckZ);
            lastCheckX = animal.getX();
            lastCheckZ = animal.getZ();
            stuckTicks = 0;
            if (movedSq < 0.25D) {
                if (horizDistSq <= OUTER_CROWD_RADIUS_SQ) {
                    // Already right behind the amphitheater crowd; stop and face Pride Rock naturally.
                    settledInCrowd = true;
                    animal.getNavigation().stop();
                    lookTowardCeremony();
                    return;
                }
                detourSign = -detourSign;
                forceDetour = true;
                repathCooldown = 0;
            }
        }

        // Only very far wild herds (> 48 blocks) pick up the pace slightly; otherwise walk naturally.
        double horizDist = Math.sqrt(horizDistSq);
        double speedModifier = speedModifierFor(animal, horizDist);
        animal.setSprinting(false);

        if (forceDetour || --repathCooldown <= 0 || animal.getNavigation().isDone()) {
            repathCooldown = 12 + animal.getRandom().nextInt(6);
            if (forceDetour) {
                double step = Math.min(10.0D, horizDist);
                double baseAngle = Math.atan2(dz, dx);
                double detourAngle = baseAngle + detourSign * (Math.PI / 3.0D);
                double wx = animal.getX() + Math.cos(detourAngle) * step;
                double wz = animal.getZ() + Math.sin(detourAngle) * step;
                int wy = PrideRockQuestActions.findPlainGroundY(animal.level(), Mth.floor(wx), Mth.floor(wz));
                animal.getNavigation().moveTo(wx, wy, wz, speedModifier);
            } else if (horizDist > STEP_WAYPOINT_DISTANCE) {
                double ratio = STEP_WAYPOINT_DISTANCE / horizDist;
                double wx = animal.getX() + dx * ratio;
                double wz = animal.getZ() + dz * ratio;
                int wy = PrideRockQuestActions.findPlainGroundY(animal.level(), Mth.floor(wx), Mth.floor(wz));
                animal.getNavigation().moveTo(wx, wy, wz, speedModifier);
            } else {
                animal.getNavigation().moveTo(target.x, target.y, target.z, speedModifier);
            }
        }
    }

    private void lookTowardCeremony() {
        BlockPos tip = PrideRockLandmark.PROMONTORY_TIP;
        double lookX = tip.getX() + 0.5D;
        double lookZ = tip.getZ() + 0.5D;
        double lookY;
        if (PrideRockQuestActions.isCongregationBowing()) {
            // Look down toward the ground right in front of the animal for a reverent bow.
            double toTipX = lookX - animal.getX();
            double toTipZ = lookZ - animal.getZ();
            double len = Math.max(1.0D, Math.hypot(toTipX, toTipZ));
            lookX = animal.getX() + (toTipX / len) * 2.5D;
            lookZ = animal.getZ() + (toTipZ / len) * 2.5D;
            lookY = animal.getY() - 0.8D;
        } else {
            lookY = tip.getY() + 2.5D;
        }
        animal.getLookControl().setLookAt(lookX, lookY, lookZ, 20.0F, 35.0F);
        float desiredYaw = (float) (Mth.atan2(tip.getZ() + 0.5D - animal.getZ(), tip.getX() + 0.5D - animal.getX())
                        * Mth.RAD_TO_DEG)
                - 90.0F;
        float bodyYaw = Mth.approachDegrees(animal.yBodyRot, desiredYaw, 8.0F);
        animal.yBodyRot = bodyYaw;
        animal.setYRot(bodyYaw);
    }

    private static double speedModifierFor(ModAnimal animal, double horizDist) {
        if (animal instanceof ElephantEntity || animal instanceof HippoEntity) {
            return horizDist > 48.0D ? 1.15D : 1.0D;
        }
        return horizDist > 48.0D ? 1.2D : 1.0D;
    }
}
