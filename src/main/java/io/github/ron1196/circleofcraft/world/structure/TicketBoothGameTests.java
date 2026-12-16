package io.github.ron1196.circleofcraft.world.structure;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class TicketBoothGameTests {

    @GameTest(template = "empty", timeoutTicks = 40)
    public void preservesNewAndLegacyBoothOrigins(GameTestHelper helper) {
        BlockPos origin = new BlockPos(-120, 69, 40);
        var id = CircleOfCraftMod.id(ModStructurePiece.TICKET_BOOTH_ID);
        var piece = new ModStructurePiece(origin, id);
        BoundingBox box = piece.getBoundingBox();
        if (box.getXSpan() != 21 || box.getZSpan() != 15 || box.minY() != origin.getY() + 1) {
            helper.fail("The terrain adaptation box should fit the booth's walls and roof");
        }
        var context = StructurePieceSerializationContext.fromLevel(helper.getLevel());
        CompoundTag tag = piece.createTag(context);
        if (!new ModStructurePiece(context, tag).featureOrigin().equals(origin)) {
            helper.fail("A saved compact booth must use the same origin in later chunks");
        }

        tag.remove("CompactTicketBooth");
        tag.putIntArray("BB", new int[] {-136, 69, 24, -104, 101, 56});
        if (!new ModStructurePiece(context, tag).featureOrigin().equals(origin)) {
            helper.fail("An older booth must keep its original center and floor height");
        }
        helper.succeed();
    }
}
