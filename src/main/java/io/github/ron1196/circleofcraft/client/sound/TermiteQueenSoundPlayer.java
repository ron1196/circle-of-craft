package io.github.ron1196.circleofcraft.client.sound;

import io.github.ron1196.circleofcraft.entity.hostile.TermiteQueenEntity;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;

/**
 * Client-only manager for Termite Queen entity-bound Enraged cues.
 * Deduplicates triggers per queen and cue ID, and isolates each queen's audio instance.
 */
public final class TermiteQueenSoundPlayer {

    private record ActiveCue(int cueId, TermiteQueenEnragedSoundInstance instance) {}

    private static final WeakHashMap<TermiteQueenEntity, ActiveCue> ACTIVE_ENRAGED = new WeakHashMap<>();

    private TermiteQueenSoundPlayer() {}

    public static void playEnraged(int entityId, int cueId) {
        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;
        if (level == null) return;
        Entity entity = level.getEntity(entityId);
        if (!(entity instanceof TermiteQueenEntity queen)) return;
        if (queen.isDeadOrDying() || queen.isRemoved() || queen.isSilent()) return;

        ActiveCue previous = ACTIVE_ENRAGED.get(queen);
        if (previous != null) {
            if (previous.cueId() == cueId) {
                return;
            }
            if (!previous.instance().isStopped()) {
                mc.getSoundManager().stop(previous.instance());
            }
        }

        TermiteQueenEnragedSoundInstance instance = new TermiteQueenEnragedSoundInstance(queen);
        ACTIVE_ENRAGED.put(queen, new ActiveCue(cueId, instance));
        mc.getSoundManager().play(instance);
    }
}
