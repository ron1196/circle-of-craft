package io.github.ron1196.circleofcraft.entity.ai;

import io.github.ron1196.circleofcraft.entity.animal.LionEntity;
import java.util.EnumSet;
import net.minecraft.world.entity.ai.goal.Goal;

/** Midday rest so the lying-down animation has a reason to play. */
public class LionRestGoal extends Goal {

    private final LionEntity lion;

    public LionRestGoal(LionEntity lion) {
        this.lion = lion;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP));
    }

    @Override
    public boolean canUse() {
        if (this.lion.xxa != 0.0F || this.lion.yya != 0.0F || this.lion.zza != 0.0F) {
            return false;
        }
        return this.lion.canLionRest();
    }

    @Override
    public boolean canContinueToUse() {
        return this.lion.canLionRest();
    }

    @Override
    public void start() {
        this.lion.setJumping(false);
        this.lion.setLionResting(true);
        this.lion.getNavigation().stop();
        this.lion.getMoveControl().setWantedPosition(this.lion.getX(), this.lion.getY(), this.lion.getZ(), 0.0D);
    }

    @Override
    public void stop() {
        this.lion.setLionResting(false);
    }
}
