package io.github.ron1196.circleofcraft.client.sound;

import io.github.ron1196.circleofcraft.entity.hostile.TermiteQueenEntity;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundSource;

/**
 * Positional, entity-bound sound instance for the Termite Queen's Enraged performance.
 * Tracks the queen's position each client tick and stops immediately if she dies or is removed.
 */
public final class TermiteQueenEnragedSoundInstance extends AbstractTickableSoundInstance {

    private final TermiteQueenEntity queen;

    public TermiteQueenEnragedSoundInstance(TermiteQueenEntity queen) {
        super(ModSoundEvents.TERMITE_QUEEN_ENRAGED.get(), SoundSource.HOSTILE, SoundInstance.createUnseededRandom());
        this.queen = queen;
        this.looping = false;
        this.delay = 0;
        this.volume = 1.0F;
        this.pitch = 1.0F;
        this.attenuation = Attenuation.LINEAR;
        this.x = queen.getX();
        this.y = queen.getY();
        this.z = queen.getZ();
    }

    @Override
    public boolean canPlaySound() {
        return !this.queen.isSilent() && !this.queen.isRemoved() && !this.queen.isDeadOrDying();
    }

    @Override
    public void tick() {
        if (this.queen.isRemoved() || this.queen.isDeadOrDying() || this.queen.isSilent()) {
            this.stop();
            return;
        }
        this.x = this.queen.getX();
        this.y = this.queen.getY();
        this.z = this.queen.getZ();
    }
}
