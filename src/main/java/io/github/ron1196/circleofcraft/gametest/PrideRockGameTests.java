package io.github.ron1196.circleofcraft.gametest;

import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.data.WorldData;
import io.github.ron1196.circleofcraft.entity.animal.LionEntity;
import io.github.ron1196.circleofcraft.entity.animal.ZazuEntity;
import io.github.ron1196.circleofcraft.entity.animal.ZebraEntity;
import io.github.ron1196.circleofcraft.entity.hostile.HyenaEntity;
import io.github.ron1196.circleofcraft.entity.npc.MufasaEntity;
import io.github.ron1196.circleofcraft.entity.npc.RafikiEntity;
import io.github.ron1196.circleofcraft.entity.npc.SarabiEntity;
import io.github.ron1196.circleofcraft.entity.npc.SimbaEntity;
import io.github.ron1196.circleofcraft.event.CommonEvents;
import io.github.ron1196.circleofcraft.item.KingsHornItem;
import io.github.ron1196.circleofcraft.quest.actions.PrideRockQuestActions;
import io.github.ron1196.circleofcraft.quest.questline.PrideRockQuestline;
import io.github.ron1196.circleofcraft.quest.questline.PrideRockQuestline.Stage;
import io.github.ron1196.circleofcraft.quest.questline.Questline;
import io.github.ron1196.circleofcraft.quest.questline.QuestlineManager;
import io.github.ron1196.circleofcraft.quest.questline.QuestlineRegistry;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModItems;
import io.github.ron1196.circleofcraft.world.dimension.Dimensions;
import io.github.ron1196.circleofcraft.world.terrain.PrideRockLandmark;
import io.netty.channel.embedded.EmbeddedChannel;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.BeforeBatch;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import net.neoforged.neoforge.network.registration.NetworkRegistry;

/**
 * In-world Game Tests for Pride Rock's living hub (Mufasa, Royal Zazu, resident pride, sanctuary
 * spawn protection), The King's Watch questline, Promontory rituals, and the King's Horn reward.
 */
@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class PrideRockGameTests {

    private static final String EMPTY = "empty";
    private static final String BATCH = "pride_rock";

    @BeforeBatch(batch = BATCH)
    public static void isolateBatch(ServerLevel level) {
        for (Entity entity : Lists.newArrayList(level.getAllEntities())) {
            if (!(entity instanceof Player)) {
                entity.discard();
            }
        }
        PrideRockQuestActions.resetTransientState();
    }

    @GameTest(batch = BATCH, template = EMPTY, timeoutTicks = 40)
    public void longerPresentationPreservesLiftAndLanding(GameTestHelper helper) {
        int high = RafikiEntity.CUB_OVERHEAD_TICK;
        int down = RafikiEntity.CUB_LOWER_TICK;
        helper.assertTrue(high == 34 && RafikiEntity.SCORE_LEAD_TICKS == 480, "Keep the music and lift aligned");
        helper.assertTrue(down - high == 260, "Hold the cub overhead for thirteen seconds");
        helper.assertTrue(
                RafikiEntity.presentationClipTick(high) == 34
                        && RafikiEntity.presentationClipTick(down) == 134
                        && RafikiEntity.presentationClipTick(RafikiEntity.CUB_LANDING_TICK) == 148,
                "The hands must match the original takeoff, lowering and landing poses");
        for (float size : new float[] {0.55f, 0.77f}) {
            var peak = RafikiEntity.cubOffset(high, size);
            for (int tick = high; tick <= down; tick++) {
                helper.assertTrue(peak.equals(RafikiEntity.cubOffset(tick, size)), "Cub drifted during the hold");
            }
            helper.assertTrue(
                    RafikiEntity.cubOffset(RafikiEntity.CUB_LANDING_TICK, size).y == 0,
                    "The cub must finish back on the ground");
        }
        helper.succeed();
    }

    @GameTest(batch = BATCH, template = EMPTY, timeoutTicks = 40)
    public void prideRockQuestlineIsRegisteredWithRewardAndTransitions(GameTestHelper helper) {
        Questline quest = QuestlineRegistry.PRIDE_ROCK;
        helper.assertTrue(
                QuestlineRegistry.get(PrideRockQuestline.QUEST_ID) == quest,
                "Pride Rock questline should be registered by ID");
        helper.assertTrue(
                quest.getNumStages() == Stage.values().length,
                "Stage count should match PrideRockQuestline.Stage enum");
        helper.assertTrue(
                quest.getClaimableRewards(Stage.SEEK_RAFIKIS_BLESSING).size() == 1
                        && quest.getClaimableRewards(Stage.SEEK_RAFIKIS_BLESSING)
                                        .get(0)
                                        .item()
                                        .get()
                                == ModItems.ANCESTORS_SIGHT.get(),
                "SEEK_RAFIKIS_BLESSING should grant ANCESTORS_SIGHT");
        helper.assertTrue(
                quest.getClaimableRewards(Stage.DAWN_CEREMONY).size() == 1,
                "DAWN_CEREMONY should grant the King's Horn claimable reward");
        helper.assertTrue(
                quest.getClaimableRewards(Stage.DAWN_CEREMONY).get(0).item().get() == ModItems.KINGS_HORN.get(),
                "DAWN_CEREMONY reward should be KINGS_HORN");
        helper.assertTrue(
                quest.getCustomTransition(Stage.SUNRISE_LESSON) != null
                        && quest.getCustomTransition(Stage.MORNING_WATCH) != null
                        && quest.getCustomTransition(Stage.CLEAR_FOOTHILL_SCOUTS) != null
                        && quest.getCustomTransition(Stage.SEEK_RAFIKIS_BLESSING) != null
                        && quest.getCustomTransition(Stage.ENTER_GRAVEYARD) != null
                        && quest.getCustomTransition(Stage.DEFEAT_HYENA_TRIO) != null
                        && quest.getCustomTransition(Stage.DEFEND_PRIDE_ROCK) != null
                        && quest.getCustomTransition(Stage.PREPARE_ROYAL_FEAST) != null
                        && quest.getCustomTransition(Stage.DAWN_CEREMONY) != null,
                "Expected custom transitions for all story beats");
        helper.succeed();
    }

    @GameTest(batch = BATCH, template = EMPTY, timeoutTicks = 60)
    public void mufasaInteractionAdvancesMeetStageAndGivesQuestBook(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        ServerPlayer player = makeNetworkedMockPlayer(level);
        try {
            resetPrideRockQuest(level, Stage.MEET_MUFASA);
            BlockPos origin = helper.absolutePos(new BlockPos(2, 2, 2));
            player.moveTo(origin.getX() + 0.5D, origin.getY(), origin.getZ() + 0.5D);

            MufasaEntity mufasa = helper.spawn(EntityTypes.MUFASA.get(), new BlockPos(2, 2, 2));
            mufasa.mobInteract(player, InteractionHand.MAIN_HAND);

            Stage stage = WorldData.get(level).getQuestManager().getStage(PrideRockQuestline.QUEST_ID, Stage.class);
            helper.assertTrue(
                    stage == Stage.SUNRISE_LESSON, "Talking to Mufasa should advance to SUNRISE_LESSON, got " + stage);
            helper.assertTrue(
                    player.getInventory().countItem(ModItems.QUEST_BOOK.get()) >= 1,
                    "Mufasa should grant the player's first Quest Book");
            mufasa.discard();
        } finally {
            removeMockPlayer(level, player);
        }
        helper.succeed();
    }

    @GameTest(batch = BATCH, template = EMPTY, timeoutTicks = 60)
    public void zazuAdvancesMorningWatchOnlyAtSunrise(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        ServerPlayer player = makeNetworkedMockPlayer(level);
        long savedTime = level.getDayTime();
        try {
            resetPrideRockQuest(level, Stage.MORNING_WATCH);
            BlockPos origin = helper.absolutePos(new BlockPos(2, 2, 2));
            player.moveTo(origin.getX() + 0.5D, origin.getY(), origin.getZ() + 0.5D);
            ZazuEntity zazu = helper.spawn(EntityTypes.ZAZU.get(), new BlockPos(2, 2, 2));

            // Night: must not advance MORNING_WATCH
            level.setDayTime(18000L);
            zazu.mobInteract(player, InteractionHand.MAIN_HAND);
            Stage nightStage =
                    WorldData.get(level).getQuestManager().getStage(PrideRockQuestline.QUEST_ID, Stage.class);
            helper.assertTrue(
                    nightStage == Stage.MORNING_WATCH,
                    "Zazu should stay at MORNING_WATCH during night, got " + nightStage);

            // Dawn: advances immediately even right after talking at night
            level.setDayTime(1000L);
            zazu.mobInteract(player, InteractionHand.MAIN_HAND);
            Stage dawnStage = WorldData.get(level).getQuestManager().getStage(PrideRockQuestline.QUEST_ID, Stage.class);
            helper.assertTrue(
                    dawnStage == Stage.CLEAR_FOOTHILL_SCOUTS,
                    "Zazu should advance MORNING_WATCH to CLEAR_FOOTHILL_SCOUTS at sunrise, got " + dawnStage);
            zazu.discard();
        } finally {
            level.setDayTime(savedTime);
            removeMockPlayer(level, player);
        }
        helper.succeed();
    }

    @GameTest(batch = BATCH, template = EMPTY, timeoutTicks = 60)
    public void rafikiGrantsAncestralBlessingAndAdvancesStage(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        ServerPlayer player = makeNetworkedMockPlayer(level);
        try {
            resetPrideRockQuest(level, Stage.SEEK_RAFIKIS_BLESSING);
            BlockPos origin = helper.absolutePos(new BlockPos(2, 2, 2));
            player.moveTo(origin.getX() + 0.5D, origin.getY(), origin.getZ() + 0.5D);
            RafikiEntity rafiki = helper.spawn(EntityTypes.RAFIKI.get(), new BlockPos(2, 2, 2));

            rafiki.interact(player, InteractionHand.MAIN_HAND);

            Stage stage = WorldData.get(level).getQuestManager().getStage(PrideRockQuestline.QUEST_ID, Stage.class);
            helper.assertTrue(
                    stage == Stage.ENTER_GRAVEYARD, "Rafiki blessing should advance to ENTER_GRAVEYARD, got " + stage);
            helper.assertTrue(
                    player.getInventory().countItem(ModItems.ANCESTORS_SIGHT.get()) >= 1,
                    "Rafiki blessing should grant Ancestors' Sight");
            helper.assertTrue(
                    player.hasEffect(MobEffects.DAMAGE_RESISTANCE)
                            && player.hasEffect(MobEffects.NIGHT_VISION)
                            && player.hasEffect(MobEffects.FIRE_RESISTANCE),
                    "Rafiki blessing should apply Ancestral Ward buffs");
            rafiki.discard();
        } finally {
            removeMockPlayer(level, player);
        }
        helper.succeed();
    }

    @GameTest(batch = BATCH, template = EMPTY, timeoutTicks = 60)
    public void royalFeastRequiresFourCookedZebraAndAdvancesToDawnCeremony(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        ServerPlayer player = makeNetworkedMockPlayer(level);
        try {
            resetPrideRockQuest(level, Stage.PREPARE_ROYAL_FEAST);
            BlockPos origin = helper.absolutePos(new BlockPos(2, 2, 2));
            player.moveTo(origin.getX() + 0.5D, origin.getY(), origin.getZ() + 0.5D);
            MufasaEntity mufasa = helper.spawn(EntityTypes.MUFASA.get(), new BlockPos(2, 2, 2));

            // Without chops: must stay on PREPARE_ROYAL_FEAST
            mufasa.mobInteract(player, InteractionHand.MAIN_HAND);
            helper.assertTrue(
                    WorldData.get(level).getQuestManager().getStage(PrideRockQuestline.QUEST_ID, Stage.class)
                            == Stage.PREPARE_ROYAL_FEAST,
                    "Mufasa should not advance PREPARE_ROYAL_FEAST without 4 Cooked Zebra Chops");

            // Give 4 Cooked Zebra Chops and use a fresh Mufasa (no talk cooldown)
            mufasa.discard();
            MufasaEntity mufasa2 = helper.spawn(EntityTypes.MUFASA.get(), new BlockPos(2, 2, 2));
            player.getInventory().add(new ItemStack(ModItems.ZEBRA_COOKED.get(), 4));
            mufasa2.mobInteract(player, InteractionHand.MAIN_HAND);

            Stage stage = WorldData.get(level).getQuestManager().getStage(PrideRockQuestline.QUEST_ID, Stage.class);
            helper.assertTrue(
                    stage == Stage.DAWN_CEREMONY,
                    "Delivering 4 Cooked Zebra Chops should advance to DAWN_CEREMONY, got " + stage);
            helper.assertTrue(
                    player.getInventory().countItem(ModItems.ZEBRA_COOKED.get()) == 0,
                    "Cooked Zebra Chops should be consumed by the Royal Feast");
            mufasa2.discard();
        } finally {
            removeMockPlayer(level, player);
        }
        helper.succeed();
    }

    @GameTest(batch = BATCH, template = EMPTY, timeoutTicks = 60)
    public void mufasaBoneBountyConsumesEightBonesAndGrantsReward(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        ServerPlayer player = makeNetworkedMockPlayer(level);
        try {
            BlockPos origin = helper.absolutePos(new BlockPos(2, 2, 2));
            player.moveTo(origin.getX() + 0.5D, origin.getY(), origin.getZ() + 0.5D);

            // Fewer than 8 bones must decline cleanly
            player.getInventory().add(new ItemStack(ModItems.HYENA_BONE.get(), 5));
            helper.assertTrue(
                    !PrideRockQuestActions.tryMufasaBoneBounty(player), "Bone bounty should require 8 Hyena Bones");

            // Add 5 more (10 total) -> consumes 8, leaves 2, grants blessing + XP + gift
            player.getInventory().add(new ItemStack(ModItems.HYENA_BONE.get(), 5));
            helper.assertTrue(
                    PrideRockQuestActions.tryMufasaBoneBounty(player),
                    "Bone bounty should succeed with >= 8 Hyena Bones");
            helper.assertTrue(
                    player.getInventory().countItem(ModItems.HYENA_BONE.get()) == 2,
                    "Bone bounty should consume exactly 8 Hyena Bones");
            helper.assertTrue(player.hasEffect(MobEffects.DAMAGE_BOOST), "Bone bounty should grant Pride's Blessing");
            boolean gotRoyalGift = player.getInventory().countItem(ModItems.PEACOCK_GEM.get()) >= 2
                    || player.getInventory().countItem(ModItems.CHOCOLATE_MUFASA.get()) >= 1;
            helper.assertTrue(gotRoyalGift, "Bone bounty should reward Peacock Gems or Chocolate Mufasa");
        } finally {
            removeMockPlayer(level, player);
        }
        helper.succeed();
    }

    @GameTest(batch = BATCH, template = EMPTY, timeoutTicks = 60)
    public void foothillScoutsSpawnFourTaggedHyenas(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        BlockPos origin = helper.absolutePos(new BlockPos(2, 2, 2));
        int spawned = PrideRockQuestActions.spawnFoothillScouts(level, origin);
        helper.assertTrue(
                spawned == PrideRockQuestActions.FOOTHILL_SCOUT_COUNT,
                "Expected " + PrideRockQuestActions.FOOTHILL_SCOUT_COUNT + " scouts, got " + spawned);

        List<Monster> tagged = level.getEntitiesOfClass(Monster.class, new AABB(origin).inflate(12.0D), m -> m.getTags()
                .contains(PrideRockQuestActions.FOOTHILL_SCOUT_TAG));
        helper.assertTrue(
                tagged.size() == PrideRockQuestActions.FOOTHILL_SCOUT_COUNT,
                "Expected all spawned scouts to carry FOOTHILL_SCOUT_TAG");
        tagged.forEach(Monster::discard);
        helper.succeed();
    }

    @GameTest(batch = BATCH, template = EMPTY, timeoutTicks = 80)
    public void defeatingAllThreeHyenaTrioLeadersAdvancesQuest(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        ServerPlayer player = makeNetworkedMockPlayer(level);
        try {
            resetPrideRockQuest(level, Stage.DEFEAT_HYENA_TRIO);
            BlockPos origin = helper.absolutePos(new BlockPos(2, 2, 2));
            player.moveTo(origin.getX() + 0.5D, origin.getY(), origin.getZ() + 0.5D);

            HyenaEntity shenzi = helper.spawn(EntityTypes.SHENZI.get(), new BlockPos(2, 2, 2));
            HyenaEntity banzai = helper.spawn(EntityTypes.BANZAI.get(), new BlockPos(2, 2, 2));
            HyenaEntity ed = helper.spawn(EntityTypes.ED.get(), new BlockPos(2, 2, 2));

            shenzi.hurt(level.damageSources().playerAttack(player), 1000.0F);
            helper.assertTrue(
                    WorldData.get(level).getQuestManager().getStage(PrideRockQuestline.QUEST_ID, Stage.class)
                            == Stage.DEFEAT_HYENA_TRIO,
                    "Quest should remain on DEFEAT_HYENA_TRIO after 1/3");

            banzai.hurt(level.damageSources().playerAttack(player), 1000.0F);
            helper.assertTrue(
                    WorldData.get(level).getQuestManager().getStage(PrideRockQuestline.QUEST_ID, Stage.class)
                            == Stage.DEFEAT_HYENA_TRIO,
                    "Quest should remain on DEFEAT_HYENA_TRIO after 2/3");

            ed.hurt(level.damageSources().playerAttack(player), 1000.0F);
            Stage finalStage =
                    WorldData.get(level).getQuestManager().getStage(PrideRockQuestline.QUEST_ID, Stage.class);
            helper.assertTrue(
                    finalStage == Stage.DEFEND_PRIDE_ROCK,
                    "Defeating Shenzi, Banzai, and Ed should advance to DEFEND_PRIDE_ROCK, got " + finalStage);
        } finally {
            removeMockPlayer(level, player);
        }
        helper.succeed();
    }

    @GameTest(batch = BATCH, template = EMPTY, timeoutTicks = 60)
    public void kingsHornRepelsHyenasAndRalliesLionsAndSimba(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        ServerPlayer player = makeNetworkedMockPlayer(level);
        try {
            BlockPos origin = helper.absolutePos(new BlockPos(2, 2, 2));
            player.moveTo(origin.getX() + 0.5D, origin.getY(), origin.getZ() + 0.5D);

            HyenaEntity hyena = helper.spawn(EntityTypes.HYENA.get(), new BlockPos(4, 2, 2));
            LionEntity lion = helper.spawn(EntityTypes.LION.get(), new BlockPos(1, 2, 2));
            SimbaEntity simba = helper.spawn(EntityTypes.SIMBA.get(), new BlockPos(2, 2, 3));

            KingsHornItem.soundRoyalRoar(level, player);

            helper.assertTrue(hyena.hasEffect(MobEffects.WEAKNESS), "King's Horn should weaken nearby hyenas");
            helper.assertTrue(hyena.hasEffect(MobEffects.MOVEMENT_SLOWDOWN), "King's Horn should slow nearby hyenas");
            helper.assertTrue(lion.hasEffect(MobEffects.DAMAGE_BOOST), "King's Horn should rally nearby lions");
            helper.assertTrue(simba.hasEffect(MobEffects.DAMAGE_BOOST), "King's Horn should rally nearby Simba");
            helper.assertTrue(player.hasEffect(MobEffects.MOVEMENT_SPEED), "King's Horn should rally the caller");

            hyena.discard();
            lion.discard();
            simba.discard();
        } finally {
            removeMockPlayer(level, player);
        }
        helper.succeed();
    }

    @GameTest(batch = BATCH, template = EMPTY, timeoutTicks = 60)
    public void sunriseBlessingAndSimbaPresentationRespectDailyLimit(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        ServerPlayer player = makeNetworkedMockPlayer(level);
        try {
            BlockPos origin = helper.absolutePos(new BlockPos(2, 2, 2));
            player.moveTo(origin.getX() + 0.5D, origin.getY(), origin.getZ() + 0.5D);

            helper.assertTrue(
                    PrideRockQuestActions.tryGrantDailySunriseBlessing(player, 0L),
                    "First sunrise blessing on day 0 should succeed");
            helper.assertTrue(
                    !PrideRockQuestActions.tryGrantDailySunriseBlessing(player, 0L),
                    "Second sunrise blessing on the same day should be skipped");
            helper.assertTrue(
                    PrideRockQuestActions.tryGrantDailySunriseBlessing(player, 1L),
                    "Sunrise blessing on the next day should succeed");
            helper.assertTrue(
                    player.hasEffect(MobEffects.DAMAGE_RESISTANCE), "Sunrise blessing should grant Resistance");

            SimbaEntity simba = helper.spawn(EntityTypes.SIMBA.get(), new BlockPos(2, 2, 2));
            simba.tame(player);
            simba.setHealth(10.0F);
            PrideRockQuestActions.performSimbaPresentation(player, simba, 1L);
            helper.assertTrue(
                    simba.getHealth() == simba.getMaxHealth(), "Simba Presentation should restore Simba to full HP");
            helper.assertTrue(
                    simba.hasEffect(MobEffects.ABSORPTION), "Simba Presentation should grant Simba Absorption");
            simba.discard();
        } finally {
            removeMockPlayer(level, player);
        }
        helper.succeed();
    }

    @GameTest(batch = BATCH, template = EMPTY, timeoutTicks = 110)
    public void presentedCubFollowsMotherUntilOwnerApproaches(GameTestHelper helper) {
        for (int x = 0; x < 5; x++) {
            for (int z = 0; z < 5; z++) helper.setBlock(x, 1, z, Blocks.STONE);
        }
        ServerLevel level = helper.getLevel();
        ServerPlayer owner = makeNetworkedMockPlayer(level);
        SarabiEntity mother = helper.spawn(EntityTypes.SARABI.get(), new BlockPos(4, 2, 2));
        mother.setNoAi(true);
        SimbaEntity cub = helper.spawn(EntityTypes.SIMBA.get(), new BlockPos(0, 2, 2));
        cub.tame(owner);
        var start = cub.position();
        owner.moveTo(start.x - 16, start.y, start.z);
        cub.followMotherAfterCeremony(mother);
        helper.runAfterDelay(45, () -> {
            double gap = cub.distanceTo(mother);
            owner.moveTo(start.x, start.y, start.z - 1);
            helper.runAfterDelay(45, () -> {
                try {
                    helper.assertTrue(gap < 2.4, "Simba should follow Sarabi, even with his owner far away");
                    helper.assertTrue(
                            cub.distanceTo(owner) < 1.9 && cub.distanceTo(mother) > gap,
                            "Simba must walk back when his owner approaches");
                } finally {
                    cub.discard();
                    mother.discard();
                    removeMockPlayer(level, owner);
                }
                helper.succeed();
            });
        });
    }

    @GameTest(batch = BATCH, template = EMPTY, timeoutTicks = 60)
    public void raidPackSpawnsSixTaggedHyenas(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        BlockPos origin = helper.absolutePos(new BlockPos(2, 2, 2));
        int spawned = PrideRockQuestActions.spawnRaidPack(level, origin, origin.offset(1, 0, 0));
        helper.assertTrue(
                spawned == PrideRockQuestActions.RAID_HYENA_COUNT,
                "Expected " + PrideRockQuestActions.RAID_HYENA_COUNT + " raid hyenas, got " + spawned);

        List<Monster> tagged = level.getEntitiesOfClass(Monster.class, new AABB(origin).inflate(12.0D), m -> m.getTags()
                .contains(PrideRockQuestActions.RAID_HYENA_TAG));
        helper.assertTrue(
                tagged.size() == PrideRockQuestActions.RAID_HYENA_COUNT,
                "Expected all spawned raiders to carry RAID_HYENA_TAG");
        tagged.forEach(Monster::discard);
        helper.succeed();
    }

    @GameTest(batch = BATCH, template = EMPTY, timeoutTicks = 200)
    public void prideRockSanctuaryBlocksNaturalHyenasAndCourtIsIdempotent(GameTestHelper helper) {
        ServerLevel prideLands = helper.getLevel().getServer().getLevel(Dimensions.PRIDE_LANDS_LEVEL);
        helper.assertTrue(prideLands != null, "Pride Lands dimension should be loaded");

        // Include chunk 29, where the herd starts its walk from the savannah.
        for (int cx = 21; cx <= 29; cx++) {
            for (int cz = -2; cz <= 2; cz++) {
                prideLands.setChunkForced(cx, cz, true);
                prideLands.getChunk(cx, cz);
            }
        }

        try {
            long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(15);
            while (!arePrideRockChunksTicking(prideLands)) {
                if (System.nanoTime() > deadline) {
                    helper.fail("Pride Rock chunks did not reach entity-ticking status in time");
                    return;
                }
                prideLands.getChunkSource().tick(() -> true, false);
                if (!prideLands.getChunkSource().pollTask()) {
                    LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(1));
                }
            }

            // Sanctuary check: natural hyena spawns inside the Royal Den must be denied
            helper.assertTrue(
                    !CommonEvents.checkHyenaSpawnRules(
                            EntityTypes.HYENA.get(),
                            prideLands,
                            MobSpawnType.NATURAL,
                            PrideRockLandmark.DEN_HEART,
                            prideLands.getRandom()),
                    "Natural hyena spawns must be blocked inside Pride Rock's sanctuary den");

            // Court spawning: idempotent across repeated ensureCourtResidents calls
            PrideRockQuestActions.ensureCourtResidents(prideLands, Stage.MEET_MUFASA);
            PrideRockQuestActions.ensureCourtResidents(prideLands, Stage.MEET_MUFASA);

            AABB courtBox = new AABB(PrideRockLandmark.DEN_HEART).inflate(PrideRockLandmark.COURT_ACTIVATION_RADIUS);
            List<MufasaEntity> kings = prideLands.getEntitiesOfClass(
                    MufasaEntity.class, courtBox, m -> m.isAlive() && m.isPrideRockKing());
            List<ZazuEntity> zazus =
                    prideLands.getEntitiesOfClass(ZazuEntity.class, courtBox, z -> z.isAlive() && z.isRoyalMajordomo());
            List<Mob> pride = prideLands.getEntitiesOfClass(
                    Mob.class,
                    courtBox,
                    l -> l.isAlive() && l.getTags().contains(PrideRockQuestActions.PRIDE_RESIDENT_TAG));
            var queens = pride.stream()
                    .filter(SarabiEntity.class::isInstance)
                    .map(SarabiEntity.class::cast)
                    .filter(SarabiEntity::isPrideRockQueen)
                    .toList();
            long lionesses = pride.stream()
                    .filter(LionEntity.class::isInstance)
                    .map(LionEntity.class::cast)
                    .filter(l -> !l.isBaby())
                    .count();
            long cubs = pride.stream()
                    .filter(LionEntity.class::isInstance)
                    .map(LionEntity.class::cast)
                    .filter(LionEntity::isBaby)
                    .count();

            helper.assertTrue(kings.size() == 1, "Expected 1 Pride Rock Mufasa, found " + kings.size());
            helper.assertTrue(zazus.size() == 1, "Expected 1 Royal Zazu, found " + zazus.size());
            helper.assertTrue(
                    pride.size() == PrideRockQuestActions.RESIDENT_PRIDE_COUNT,
                    "Expected "
                            + PrideRockQuestActions.RESIDENT_PRIDE_COUNT
                            + " resident pride lions, found "
                            + pride.size());
            helper.assertTrue(
                    queens.size() == 1, "Expected exactly one resident Sarabi entity, found " + queens.size());
            helper.assertTrue(
                    lionesses == PrideRockQuestActions.RESIDENT_LIONESS_COUNT,
                    "Expected " + PrideRockQuestActions.RESIDENT_LIONESS_COUNT + " resident lionesses, found "
                            + lionesses);
            helper.assertTrue(
                    cubs == PrideRockQuestActions.RESIDENT_CUB_COUNT,
                    "Expected " + PrideRockQuestActions.RESIDENT_CUB_COUNT + " resident cubs, found " + cubs);

            RafikiEntity waiting = PrideRockQuestActions.ensureCeremonyHost(prideLands);
            helper.assertTrue(
                    waiting != null && waiting.blockPosition().equals(PrideRockLandmark.CEREMONY_RAFIKI_STAIRS),
                    "Rafiki should wait midway up the south stairs");
            SarabiEntity sarabi = queens.get(0);
            helper.assertTrue(KingsHornItem.isPrideAlly(sarabi), "The horn should rally Sarabi");
            helper.assertTrue(
                    pride.stream()
                            .noneMatch(m -> m instanceof LionEntity
                                    && m.getTags().contains(PrideRockQuestActions.PRIDE_SARABI_TAG)),
                    "No generic lion should stand in for Sarabi");
            SimbaEntity cub = EntityTypes.SIMBA.get().create(prideLands);
            helper.assertTrue(cub != null, "Expected a cub");
            cub.setBaby(true);
            cub.moveTo(427.5, 97, 1.5, -90, 0);
            cub.setOrderedToSit(true);
            prideLands.addFreshEntity(cub);
            // Spawn a wild zebra out on the plain to verify far wild animals get recruited and preserved.
            ZebraEntity farWildZebra = EntityTypes.ZEBRA.get().create(prideLands);
            helper.assertTrue(farWildZebra != null, "Expected a wild zebra");
            farWildZebra.moveTo(PrideRockLandmark.CENTER_X + 94.5, 68, 14.5, 0, 0);
            prideLands.addFreshEntity(farWildZebra);
            List<Mob> participants = List.of(kings.get(0), sarabi, zazus.get(0), cub);
            var startPositions = participants.stream().map(Mob::position).toList();
            PrideRockQuestActions.startChoreographedCeremony(prideLands, PrideRockLandmark.PROMONTORY_TIP, true, cub);
            helper.assertTrue(
                    participants.stream().map(Mob::position).toList().equals(startPositions),
                    "Starting the ceremony must leave all residents and Simba at their actual positions");
            helper.assertTrue(
                    participants.stream().allMatch(PrideRockQuestActions::isStaging),
                    "All four participants must be walking or waiting for the presentation");
            helper.assertTrue(!cub.isOrderedToSit() && !cub.isPresented(), "Simba must stand before he walks");
            helper.assertTrue(
                    farWildZebra.getTags().contains(PrideRockQuestActions.CEREMONY_RECRUITED_TAG)
                            && PrideRockQuestActions.isStaging(farWildZebra),
                    "Far wild savannah animals should be recruited to walk to the ceremony");
            List<RafikiEntity> ceremonyRafikis = prideLands.getEntitiesOfClass(
                    RafikiEntity.class,
                    courtBox,
                    r -> r.isAlive() && r.getTags().contains(PrideRockQuestActions.CEREMONY_RAFIKI_TAG));
            List<Mob> spectators = prideLands.getEntitiesOfClass(
                    Mob.class,
                    courtBox.inflate(80.0D),
                    m -> m.isAlive() && m.getTags().contains(PrideRockQuestActions.CEREMONY_SPECTATOR_TAG));
            helper.assertTrue(
                    ceremonyRafikis.size() == 1,
                    "Expected 1 ceremonial Rafiki on Pride Rock, found " + ceremonyRafikis.size());
            helper.assertTrue(ceremonyRafikis.get(0) == waiting, "Ceremony must reuse the waiting host");
            helper.assertTrue(
                    spectators.size() == PrideRockLandmark.CEREMONY_SPECTATOR_SPOTS.size(),
                    "Expected gathered savannah spectators below Pride Rock, found " + spectators.size());

            helper.assertTrue(
                    spectators.stream()
                            .allMatch(m ->
                                    m.getX() > PrideRockLandmark.CENTER_X + 75.5 && PrideRockQuestActions.isStaging(m)),
                    "Visitors should approach from beyond the semicircle");
            PrideRockQuestActions.discardOrphanCeremonyEntities(prideLands);
            helper.assertTrue(
                    participants.stream().noneMatch(PrideRockQuestActions::isStaging),
                    "Interrupting the approach must restore control");
            helper.assertTrue(
                    farWildZebra.isAlive()
                            && !PrideRockQuestActions.isStaging(farWildZebra)
                            && !farWildZebra.getTags().contains(PrideRockQuestActions.CEREMONY_RECRUITED_TAG)
                            && farWildZebra.isEffectiveAi(),
                    "Recruited wild animals must stay alive and return to their regular AI after the ceremony");
            farWildZebra.discard();
            helper.assertTrue(
                    cub.position().equals(startPositions.get(3)), "An interrupted walk must not move Simba to the tip");
            cub.discard();
            PrideRockQuestActions.resetTransientState();
            List<Mob> leftovers = prideLands.getEntitiesOfClass(
                    Mob.class,
                    courtBox.inflate(40.0D),
                    m -> m.isAlive()
                            && (m.getTags().contains(PrideRockQuestActions.CEREMONY_RAFIKI_TAG)
                                    || m.getTags().contains(PrideRockQuestActions.CEREMONY_SPECTATOR_TAG)));
            helper.assertTrue(leftovers.isEmpty(), "Ceremony cleanup should remove Rafiki and spectators");

            RafikiEntity returning = PrideRockQuestActions.ensureCeremonyHost(prideLands);
            helper.assertTrue(returning != null, "Expected a returning host");
            returning.setPos(PrideRockLandmark.rafikiRoute(0.05));
            for (int tick = 0; tick < 20 && !returning.isRemoved(); tick++) {
                PrideRockQuestActions.returnCeremonyHost(prideLands, returning);
            }
            helper.assertTrue(returning.isRemoved(), "The visitor must despawn as he completes the final stair");

            kings.forEach(MufasaEntity::discard);
            zazus.forEach(ZazuEntity::discard);
            pride.forEach(Mob::discard);
        } finally {
            for (int cx = 21; cx <= 29; cx++) {
                for (int cz = -2; cz <= 2; cz++) {
                    prideLands.setChunkForced(cx, cz, false);
                }
            }
        }
        helper.succeed();
    }

    private static boolean arePrideRockChunksTicking(ServerLevel prideLands) {
        // Wait for the full spectator approach as well as the final semicircle.
        for (int cx = 28; cx <= 29; cx++) {
            for (int cz = -2; cz <= 1; cz++) {
                if (!prideLands.isPositionEntityTicking(new BlockPos(cx * 16, 68, cz * 16))) return false;
            }
        }
        return prideLands.isPositionEntityTicking(PrideRockLandmark.CEREMONY_RAFIKI_STAIRS)
                && prideLands.isPositionEntityTicking(PrideRockLandmark.ROYAL_SHELF)
                && prideLands.isPositionEntityTicking(PrideRockLandmark.DEN_HEART)
                && prideLands.isPositionEntityTicking(PrideRockLandmark.DEN_MOUTH)
                && prideLands.isPositionEntityTicking(PrideRockLandmark.PROMONTORY_PERCH)
                && prideLands.isPositionEntityTicking(PrideRockLandmark.PROMONTORY_OVERLOOK);
    }

    private static void resetPrideRockQuest(ServerLevel level, Stage stage) {
        WorldData data = WorldData.get(level);
        QuestlineManager manager = data.getQuestManager();
        manager.getState(PrideRockQuestline.QUEST_ID).setCurrentStageId(stage.name());
        data.resetDefeatedHyenaTrioMask();
        data.setPrideRockRaidWave(0);
        data.setFoothillScoutsSpawned(false);
        data.setNightChallengeActive(false);
        data.setDirty();
    }

    private static ServerPlayer makeNetworkedMockPlayer(ServerLevel level) {
        MinecraftServer server = level.getServer();
        GameProfile profile = new GameProfile(UUID.randomUUID(), "pride-rock-tester");
        CommonListenerCookie cookie = CommonListenerCookie.createInitial(profile, false);
        ServerPlayer player = new ServerPlayer(server, level, profile, cookie.clientInformation());
        Connection connection = new Connection(PacketFlow.SERVERBOUND);
        new EmbeddedChannel(connection);
        NetworkRegistry.configureMockConnection(connection);
        server.getPlayerList().placeNewPlayer(connection, player, cookie);
        return player;
    }

    private static void removeMockPlayer(ServerLevel level, ServerPlayer player) {
        level.getServer().getPlayerList().remove(player);
    }
}
