package io.github.ron1196.circleofcraft.network;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.netty.buffer.Unpooled;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.RegistryFriendlyByteBuf;
import org.junit.jupiter.api.Test;

class TermiteQueenEnragedSoundPacketRoundTripTest {

    @Test
    void packetRoundTripsEntityIdAndCueId() {
        TermiteQueenEnragedSoundPacket original = new TermiteQueenEnragedSoundPacket(42, 1337);

        RegistryFriendlyByteBuf buf = new RegistryFriendlyByteBuf(Unpooled.buffer(), RegistryAccess.EMPTY);
        TermiteQueenEnragedSoundPacket.STREAM_CODEC.encode(buf, original);
        TermiteQueenEnragedSoundPacket decoded = TermiteQueenEnragedSoundPacket.STREAM_CODEC.decode(buf);

        assertEquals(original, decoded);
        assertEquals(0, buf.readableBytes());
    }
}
