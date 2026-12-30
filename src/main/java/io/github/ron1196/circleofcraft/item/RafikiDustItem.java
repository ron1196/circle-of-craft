package io.github.ron1196.circleofcraft.item;

import io.github.ron1196.circleofcraft.data.PlayerData;
import io.github.ron1196.circleofcraft.data.PlayerDataProvider;
import io.github.ron1196.circleofcraft.data.WorldData;
import io.github.ron1196.circleofcraft.entity.npc.SimbaEntity;
import io.github.ron1196.circleofcraft.entity.projectile.LightningBoltEntity;
import io.github.ron1196.circleofcraft.quest.actions.PrideRockQuestActions;
import io.github.ron1196.circleofcraft.quest.questline.RafikiQuestline;
import io.github.ron1196.circleofcraft.quest.stage.QuestTrigger;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModBlocks;
import io.github.ron1196.circleofcraft.util.ChatHelper;
import io.github.ron1196.circleofcraft.world.dimension.Dimensions;
import io.github.ron1196.circleofcraft.world.terrain.PrideRockLandmark;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class RafikiDustItem extends Item {

    public RafikiDustItem(Properties properties) {
        super(properties.rarity(Rarity.UNCOMMON));
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();

        if (level.isClientSide || player == null) {
            return InteractionResult.PASS;
        }

        // Block if player already has a living Simba. The persisted flag can desync (missed death,
        // pre-fix save), so verify against the world and self-heal a stale flag instead of trusting it.
        PlayerData playerData = PlayerDataProvider.get(player);
        if (playerData.hasSimba() && player instanceof ServerPlayer sp) {
            if (SimbaEntity.playerHasLivingSimba(sp)) {
                return InteractionResult.PASS;
            }
            playerData.setHasSimba(false);
            io.github.ron1196.circleofcraft.network.Networking.CHANNEL.send(
                    net.minecraftforge.network.PacketDistributor.PLAYER.with(() -> sp),
                    new io.github.ron1196.circleofcraft.network.PlayerDataSyncPacket(playerData));
        }

        // Must be used on a Star Altar
        if (!level.getBlockState(context.getClickedPos()).is(ModBlocks.STAR_ALTAR.get())) {
            return InteractionResult.PASS;
        }

        double x = context.getClickedPos().getX();
        double y = context.getClickedPos().getY();
        double z = context.getClickedPos().getZ();

        // Consume one dust
        context.getItemInHand().shrink(1);

        // Visual lightning bolt (power 0 = no damage)
        level.addFreshEntity(new LightningBoltEntity(level, x, y, z, 0, player));

        // Harmless explosion for particles/sound
        level.explode(player, x, y + 1, z, 0F, Level.ExplosionInteraction.NONE);

        // Spawn baby Simba
        SimbaEntity simba = EntityTypes.SIMBA.get().create(level);
        if (simba != null) {
            simba.moveTo(x + 0.5, y + 1, z + 0.5, 0F, 0F);
            simba.setBaby(true);
            simba.setHealth(15.0F);
            simba.tame(player);
            level.addFreshEntity(simba);
            playerData.setHasSimba(true);
            if (player instanceof ServerPlayer sp) {
                io.github.ron1196.circleofcraft.network.Networking.CHANNEL.send(
                        net.minecraftforge.network.PacketDistributor.PLAYER.with(() -> sp),
                        new io.github.ron1196.circleofcraft.network.PlayerDataSyncPacket(playerData));
            }
        }

        // Progress Rafiki quest via star altar usage
        if (player instanceof ServerPlayer serverPlayer && level instanceof ServerLevel serverLevel) {
            WorldData data = WorldData.get(serverLevel);
            if (data.getQuestManager()
                    .tryAdvance(RafikiQuestline.QUEST_ID, serverPlayer, QuestTrigger.STAR_ALTAR_USED)) {
                ChatHelper.broadcastNpcMessage(level, "Rafiki", "You see? He lives in you! Ohohoho!");
            }
            // Pride Rock Star Altar synergy: summoning Simba atop Pride Rock triggers the Circle of Life ceremony!
            if (simba != null
                    && serverLevel.dimension() == Dimensions.PRIDE_LANDS_LEVEL
                    && PrideRockLandmark.isInZone((int) x, (int) z)) {
                PrideRockQuestActions.performSimbaPresentation(
                        serverPlayer, simba, PrideRockLandmark.dayNumber(serverLevel.getDayTime()));
            }
        }

        return InteractionResult.SUCCESS;
    }
}
