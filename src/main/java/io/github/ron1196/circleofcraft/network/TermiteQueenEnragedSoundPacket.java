package io.github.ron1196.circleofcraft.network;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/**
 * Sent server→client to start the Termite Queen's positional, entity-bound Enraged sound cue
 * exactly when the authored Enraged clip begins after its 2-tick entry blend.
 */
public record TermiteQueenEnragedSoundPacket(int entityId, int cueId) implements CustomPacketPayload {

    public static final Type<TermiteQueenEnragedSoundPacket> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(CircleOfCraftMod.MOD_ID, "termite_queen_enraged_sound"));

    public static final StreamCodec<RegistryFriendlyByteBuf, TermiteQueenEnragedSoundPacket> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT,
                    TermiteQueenEnragedSoundPacket::entityId,
                    ByteBufCodecs.VAR_INT,
                    TermiteQueenEnragedSoundPacket::cueId,
                    TermiteQueenEnragedSoundPacket::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
