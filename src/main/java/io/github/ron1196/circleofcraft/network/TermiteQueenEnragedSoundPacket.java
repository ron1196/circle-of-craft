package io.github.ron1196.circleofcraft.network;

import io.github.ron1196.circleofcraft.client.sound.TermiteQueenSoundPlayer;
import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

/**
 * Sent server→client to start the Termite Queen's positional, entity-bound Enraged sound cue
 * exactly when the authored Enraged clip begins after its 2-tick entry blend.
 */
public class TermiteQueenEnragedSoundPacket {

    private final int entityId;
    private final int cueId;

    public TermiteQueenEnragedSoundPacket(int entityId, int cueId) {
        this.entityId = entityId;
        this.cueId = cueId;
    }

    public TermiteQueenEnragedSoundPacket(FriendlyByteBuf buf) {
        this.entityId = buf.readVarInt();
        this.cueId = buf.readVarInt();
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeVarInt(this.entityId);
        buf.writeVarInt(this.cueId);
    }

    public int getEntityId() {
        return this.entityId;
    }

    public int getCueId() {
        return this.cueId;
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(
                () -> DistExecutor.unsafeRunWhenOn(
                        Dist.CLIENT, () -> () -> TermiteQueenSoundPlayer.playEnraged(this.entityId, this.cueId)));
        ctx.get().setPacketHandled(true);
    }
}
