package io.github.ron1196.circleofcraft.network;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import org.junit.jupiter.api.Test;

class TermiteQueenEnragedSoundPacketRoundTripTest {

    @Test
    void packetRoundTripsEntityIdAndCueId() {
        TermiteQueenEnragedSoundPacket original = new TermiteQueenEnragedSoundPacket(42, 1337);

        FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
        original.encode(buf);

        TermiteQueenEnragedSoundPacket decoded = new TermiteQueenEnragedSoundPacket(buf);
        assertEquals(42, decoded.getEntityId());
        assertEquals(1337, decoded.getCueId());
        assertEquals(0, buf.readableBytes());
    }
}
