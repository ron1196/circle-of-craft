package io.github.ron1196.circleofcraft.quest.actions;

import io.github.ron1196.circleofcraft.data.ModCriteriaTriggers;
import io.github.ron1196.circleofcraft.data.PlayerData;
import io.github.ron1196.circleofcraft.data.PlayerDataProvider;
import io.github.ron1196.circleofcraft.data.WorldData;
import io.github.ron1196.circleofcraft.entity.MufasaMotion;
import io.github.ron1196.circleofcraft.entity.SarabiMotion;
import io.github.ron1196.circleofcraft.entity.animal.BugEntity;
import io.github.ron1196.circleofcraft.entity.animal.DikDikEntity;
import io.github.ron1196.circleofcraft.entity.animal.ElephantEntity;
import io.github.ron1196.circleofcraft.entity.animal.FlamingoEntity;
import io.github.ron1196.circleofcraft.entity.animal.GemsbokEntity;
import io.github.ron1196.circleofcraft.entity.animal.Gender;
import io.github.ron1196.circleofcraft.entity.animal.HippoEntity;
import io.github.ron1196.circleofcraft.entity.animal.LionEntity;
import io.github.ron1196.circleofcraft.entity.animal.MeerkatEntity;
import io.github.ron1196.circleofcraft.entity.animal.ModAnimal;
import io.github.ron1196.circleofcraft.entity.animal.OstrichEntity;
import io.github.ron1196.circleofcraft.entity.animal.RhinoEntity;
import io.github.ron1196.circleofcraft.entity.animal.ToucanEntity;
import io.github.ron1196.circleofcraft.entity.animal.WarthogEntity;
import io.github.ron1196.circleofcraft.entity.animal.WildebeestEntity;
import io.github.ron1196.circleofcraft.entity.animal.ZazuEntity;
import io.github.ron1196.circleofcraft.entity.animal.ZebraEntity;
import io.github.ron1196.circleofcraft.entity.hostile.HyenaEntity;
import io.github.ron1196.circleofcraft.entity.npc.MufasaEntity;
import io.github.ron1196.circleofcraft.entity.npc.RafikiEntity;
import io.github.ron1196.circleofcraft.entity.npc.SarabiEntity;
import io.github.ron1196.circleofcraft.entity.npc.SimbaEntity;
import io.github.ron1196.circleofcraft.quest.questline.PrideRockQuestline;
import io.github.ron1196.circleofcraft.quest.questline.PrideRockQuestline.Stage;
import io.github.ron1196.circleofcraft.quest.questline.QuestlineManager;
import io.github.ron1196.circleofcraft.quest.stage.QuestTrigger;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModBlocks;
import io.github.ron1196.circleofcraft.registry.ModItems;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import io.github.ron1196.circleofcraft.util.ChatHelper;
import io.github.ron1196.circleofcraft.world.dimension.Dimensions;
import io.github.ron1196.circleofcraft.world.terrain.PrideRockLandmark;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundStopSoundPacket;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Idempotent world-state helper, resident court manager, Royal Den furnisher, foothill scout
 * encounter, two-wave siege controller, repeatable night defense challenge, and movie-faithful
 * choreographed Pride Rock ceremony engine (featuring Rafiki, Mufasa, Sarabi, Zazu, Simba, and a
 * gathered semicircle of savannah herds below the cliff).
 */
public final class PrideRockQuestActions {

    public static final String PRIDE_RESIDENT_TAG = "coc_pride_rock_resident";
    public static final String PRIDE_SARABI_TAG = "coc_pride_rock_sarabi";
    public static final String FOOTHILL_SCOUT_TAG = "coc_pride_rock_scout";
    public static final String RAID_HYENA_TAG = "coc_pride_rock_raid";
    public static final String NIGHT_CHALLENGE_TAG = "coc_pride_rock_night_challenge";
    public static final String CEREMONY_RAFIKI_TAG = "coc_pride_rock_ceremony_rafiki";
    public static final String CEREMONY_SPECTATOR_TAG = "coc_pride_rock_spectator";
    public static final String CEREMONY_RECRUITED_TAG = "coc_pride_rock_recruited";

    public static final int RESIDENT_PRIDE_COUNT = 3;
    public static final int FOOTHILL_SCOUT_COUNT = 4;
    public static final int RAID_WAVE1_COUNT = 5;
    public static final int RAID_WAVE2_COUNT = 6;
    public static final int RAID_HYENA_COUNT = 6;
    public static final int NIGHT_CHALLENGE_COUNT = 6;
    public static final int ROYAL_BOUNTY_BONE_COST = 8;

    private static final int BLESSING_DURATION_TICKS = 12000;
    private static final int RAFIKI_WARD_DURATION_TICKS = 9600;
    private static final int SIMBA_BOOST_DURATION_TICKS = 12000;
    private static final int SIMBA_PRESENTATION_AGE_SECONDS = 300;
    private static final int CEREMONY_FAREWELL_TICK = 165;
    private static final int CUB_FAREWELL_TICK = RafikiEntity.CUB_LANDING_TICK + 57;
    private static final BlockPos RAFIKI_WAITING_POS = PrideRockLandmark.CEREMONY_RAFIKI_STAIRS;
    private static final double RAFIKI_WALK_STEP = 0.1D; // Two blocks per second, matching the walk clip.
    private static final Vec3 RAFIKI_HOME = PrideRockLandmark.rafikiRoute(0);
    private static final double RAID_TRIGGER_RANGE = 115.0D;
    private static final double RAID_BOSSBAR_RANGE = 125.0D;
    private static final double DAWN_ROAR_MIN_RANGE = 50.0D;
    private static final double DAWN_ROAR_MAX_RANGE = 260.0D;

    private static final Set<Stage> PRE_TRIO_STAGES = EnumSet.of(
            Stage.MEET_MUFASA,
            Stage.SUNRISE_LESSON,
            Stage.MORNING_WATCH,
            Stage.CLEAR_FOOTHILL_SCOUTS,
            Stage.REPORT_TO_MUFASA,
            Stage.SEEK_RAFIKIS_BLESSING,
            Stage.ENTER_GRAVEYARD);

    private static final Set<Stage> NO_RAID_STAGES = EnumSet.of(
            Stage.MEET_MUFASA,
            Stage.SUNRISE_LESSON,
            Stage.MORNING_WATCH,
            Stage.CLEAR_FOOTHILL_SCOUTS,
            Stage.REPORT_TO_MUFASA,
            Stage.SEEK_RAFIKIS_BLESSING,
            Stage.ENTER_GRAVEYARD,
            Stage.DEFEAT_HYENA_TRIO,
            Stage.PREPARE_ROYAL_FEAST,
            Stage.DAWN_CEREMONY,
            Stage.COMPLETE);

    private static final ServerBossEvent SCOUT_BOSS_EVENT = new ServerBossEvent(
            Component.literal("Foothill Hyena Scouts"),
            BossEvent.BossBarColor.GREEN,
            BossEvent.BossBarOverlay.NOTCHED_6);

    private static final ServerBossEvent RAID_BOSS_EVENT = new ServerBossEvent(
            Component.literal("Hyena Siege on Pride Rock — Wave 1/2"),
            BossEvent.BossBarColor.YELLOW,
            BossEvent.BossBarOverlay.NOTCHED_6);

    private static final ServerBossEvent NIGHT_CHALLENGE_BOSS_EVENT = new ServerBossEvent(
            Component.literal("Night Assault on Pride Rock"),
            BossEvent.BossBarColor.RED,
            BossEvent.BossBarOverlay.NOTCHED_6);

    private static final class ActiveCeremony {
        final BlockPos tip;
        final boolean simbaPresentation;

        @Nullable
        UUID simbaUuid;

        @Nullable
        final RafikiEntity presenter;

        final Vec3 mark;

        final Map<Mob, CeremonyArrival> arrivals = new LinkedHashMap<>();
        final Map<Mob, Vec3> spectatorTargets = new LinkedHashMap<>();
        final Set<Mob> pendingHops = new HashSet<>();
        boolean bowing;
        int tick = -1; // Wait for the promontory cast; spectators walk in via native AI concurrently.
        int approachTicks;
        boolean scoreStarted;
        final int farewellTick;

        int greetingTick() {
            return farewellTick + 10;
        }

        @Nullable
        SarabiEntity queen;

        @Nullable
        SimbaEntity landedCub;

        boolean walkingToCub;
        int nuzzleStart = -1;

        void stopWatching() {
            if (queen != null) queen.watchCeremonyCub(null);
        }

        void stage(Mob mob, Vec3 target) {
            arrivals.put(mob, new CeremonyArrival(mob, target, -90, 0));
        }

        ActiveCeremony(
                BlockPos tip,
                boolean simbaPresentation,
                @Nullable UUID simbaUuid,
                @Nullable RafikiEntity presenter,
                Vec3 mark) {
            this.presenter = presenter;
            this.mark = mark;
            this.tip = tip;
            this.simbaPresentation = simbaPresentation;
            this.simbaUuid = simbaUuid;
            farewellTick = simbaUuid == null ? CEREMONY_FAREWELL_TICK : CUB_FAREWELL_TICK;
        }
    }

    @Nullable
    private static ActiveCeremony activeCeremony;

    // Departures do not hold the ceremony open. Release each walker as soon as it reaches its own destination.
    private static final Map<Mob, CeremonyArrival> departures = new LinkedHashMap<>();
    private static long departureDeadline;

    private PrideRockQuestActions() {}

    /** Returns true while a Pride Rock dawn or Simba presentation ceremony is actively playing. */
    public static boolean isCeremonyActive() {
        return activeCeremony != null;
    }

    @Nullable
    private static CeremonyArrival routeFor(Mob mob) {
        if (mob.level().isClientSide()) return null;
        return activeCeremony == null ? departures.get(mob) : activeCeremony.arrivals.get(mob);
    }

    /** True only for promontory cast members driven by scripted CeremonyArrival (disables regular AI). */
    public static boolean isPromontoryStaging(Mob mob) {
        return routeFor(mob) != null;
    }

    /** True for any active ceremony participant, including downstairs herds guided by CeremonyGatherGoal. */
    public static boolean isStaging(Mob mob) {
        if (mob.level().isClientSide()) return false;
        if (routeFor(mob) != null) return true;
        return activeCeremony != null && activeCeremony.spectatorTargets.containsKey(mob);
    }

    public static boolean isWalkingToMark(Mob mob) {
        CeremonyArrival route = routeFor(mob);
        return route != null && route.walking();
    }

    /** Target amphitheater spot on the savannah plain for a gathering spectator, or null if not gathering. */
    @Nullable
    public static Vec3 getSpectatorTarget(Mob mob) {
        if (mob.level().isClientSide() || activeCeremony == null) return null;
        return activeCeremony.spectatorTargets.get(mob);
    }

    /** True during the reverent post-roar bow beat of the Pride Rock ceremony. */
    public static boolean isCongregationBowing() {
        return activeCeremony != null && activeCeremony.bowing;
    }

    /** Consumes a queued celebratory hop for a settled spectator. */
    public static boolean consumeSpectatorHop(Mob mob) {
        return activeCeremony != null && activeCeremony.pendingHops.remove(mob);
    }

    /** Finds solid terrain ground at (x, z), scanning beneath acacia logs and canopies. */
    public static int findPlainGroundY(Level level, int x, int z) {
        return CeremonyArrival.findPlainGroundY(level, x, z);
    }

    // ── Public single source of truth ───────────────────────────────────────

    /**
     * Ensures Pride Rock world state matches the given stage. Idempotent and safe to call from
     * transitions, {@code /coc quest} commands, and periodic ticks.
     */
    public static void ensureWorldState(@NotNull ServerLevel anyLevel, @NotNull Stage stage) {
        ServerLevel prideLands = anyLevel.getServer().getLevel(Dimensions.PRIDE_LANDS_LEVEL);
        WorldData worldData = WorldData.get(anyLevel);
        ServerLevel cleanupLevel = prideLands != null ? prideLands : anyLevel;

        if (PRE_TRIO_STAGES.contains(stage)) {
            worldData.resetDefeatedHyenaTrioMask();
        }

        if (stage != Stage.CLEAR_FOOTHILL_SCOUTS) {
            clearFoothillScouts(cleanupLevel, worldData);
        }

        if (NO_RAID_STAGES.contains(stage)) {
            clearRaid(cleanupLevel, worldData);
        }

        if (prideLands != null && isPrideRockLoaded(prideLands)) {
            ensureDenFurnishings(prideLands, worldData);
            ensureCourtResidents(prideLands, stage);
            if (stage == Stage.CLEAR_FOOTHILL_SCOUTS) {
                ensureFoothillScoutsActive(prideLands, worldData, false);
            } else if (stage == Stage.DEFEND_PRIDE_ROCK) {
                ensureRaidWave1Active(prideLands, worldData, false);
            }
        }
    }

    /**
     * Periodic Pride Lands server tick for Pride Rock: maintains the resident court & den
     * furnishings when players are nearby, ticks the movie-faithful ceremony, manages foothill
     * scouts, the 2-wave siege, repeatable night challenges, and Mufasa's distant dawn roar.
     */
    public static void tickPrideLands(@NotNull ServerLevel prideLands) {
        if (prideLands.dimension() != Dimensions.PRIDE_LANDS_LEVEL) {
            return;
        }
        long gameTime = prideLands.getGameTime();
        WorldData worldData = WorldData.get(prideLands);
        Stage stage = worldData.getQuestManager().getStage(PrideRockQuestline.QUEST_ID, Stage.class);

        if (activeCeremony != null) {
            tickActiveCeremony(prideLands);
        } else if (!departures.isEmpty()) {
            tickDepartures(prideLands);
        }

        if (gameTime % 40 == 0) {
            boolean playerNearby = hasPlayerNearPrideRock(prideLands, PrideRockLandmark.COURT_ACTIVATION_RADIUS);
            if (playerNearby && isPrideRockLoaded(prideLands)) {
                ensureDenFurnishings(prideLands, worldData);
                ensureCourtResidents(prideLands, stage);
            } else if (!playerNearby
                    && activeCeremony == null
                    && departures.isEmpty()
                    && isPrideRockLoaded(prideLands)) {
                // Only retire temporary ceremony visitors out of sight so spectators resume regular AI after the show.
                clearSpectators(prideLands);
            }
            tickDistantDawnRoar(prideLands, worldData);
        }

        if (gameTime % 10 == 0) {
            if (stage == Stage.CLEAR_FOOTHILL_SCOUTS) {
                tickFoothillScouts(prideLands, worldData);
            } else if (!SCOUT_BOSS_EVENT.getPlayers().isEmpty() || worldData.areFoothillScoutsSpawned()) {
                clearFoothillScouts(prideLands, worldData);
            }

            if (stage == Stage.DEFEND_PRIDE_ROCK) {
                tickRaid(prideLands, worldData);
            } else if (!RAID_BOSS_EVENT.getPlayers().isEmpty() || worldData.isPrideRockRaidSpawned()) {
                clearRaid(prideLands, worldData);
            }

            if (worldData.isNightChallengeActive()) {
                tickNightChallenge(prideLands, worldData);
            } else if (!NIGHT_CHALLENGE_BOSS_EVENT.getPlayers().isEmpty()) {
                NIGHT_CHALLENGE_BOSS_EVENT.removeAllPlayers();
            }
        }
    }

    /**
     * Periodic player tick in the Pride Lands checking the Promontory Tip rituals:
     * Sunrise Lesson (Stage 2), Dawn Ceremony (quest finale), repeatable daily Sunrise Blessing,
     * and the iconic Circle of Life Simba Presentation.
     */
    public static void tickPromontoryRituals(@NotNull ServerPlayer player) {
        ServerLevel level = player.serverLevel();
        if (level.dimension() != Dimensions.PRIDE_LANDS_LEVEL) {
            return;
        }
        if (!PrideRockLandmark.isOnPromontoryTip(player.getX(), player.getY(), player.getZ())) {
            return;
        }

        long dayTime = level.getDayTime();
        long day = PrideRockLandmark.dayNumber(dayTime);
        WorldData worldData = WorldData.get(level);
        QuestlineManager quests = worldData.getQuestManager();
        Stage stage = quests.getStage(PrideRockQuestline.QUEST_ID, Stage.class);

        if (PrideRockLandmark.isDawnTime(dayTime)) {
            if (stage == Stage.SUNRISE_LESSON) {
                quests.tryAdvance(PrideRockQuestline.QUEST_ID, player, QuestTrigger.PRIDE_ROCK_SUNRISE_LESSON);
            } else if (stage == Stage.DAWN_CEREMONY) {
                quests.tryAdvance(PrideRockQuestline.QUEST_ID, player, QuestTrigger.PRIDE_ROCK_DAWN_CEREMONY);
            } else {
                tryGrantDailySunriseBlessing(player, day);
            }
        }

        trySimbaPresentation(player, day);
    }

    /** Resets transient server-wide boss bars and active ceremony state (called on server start). */
    public static void resetTransientState() {
        SCOUT_BOSS_EVENT.removeAllPlayers();
        RAID_BOSS_EVENT.removeAllPlayers();
        NIGHT_CHALLENGE_BOSS_EVENT.removeAllPlayers();
        departures.clear();
        if (activeCeremony != null) activeCeremony.stopWatching();
        activeCeremony = null;
    }

    // ── Royal Den Furnishings (One-Time Cozy Sanctuary) ─────────────────────

    /**
     * Places a traveler's Pride Bed and Grinding Bowl inside the south alcove of the Royal Den
     * once per world so players can rest through the night to sunrise right beside the pride.
     */
    public static void ensureDenFurnishings(@NotNull ServerLevel prideLands, @NotNull WorldData worldData) {
        if (worldData.isPrideRockDenFurnished()) {
            return;
        }
        if (!prideLands.isPositionEntityTicking(PrideRockLandmark.DEN_BED_FOOT)
                || !prideLands.isPositionEntityTicking(PrideRockLandmark.DEN_GRINDING_BOWL)) {
            return;
        }

        BlockPos footPos = PrideRockLandmark.DEN_BED_FOOT;
        BlockPos headPos = footPos.west();
        if (prideLands.isEmptyBlock(footPos) && prideLands.isEmptyBlock(headPos)) {
            BlockState bedBase =
                    ModBlocks.PRIDE_BED.get().defaultBlockState().setValue(BedBlock.FACING, Direction.WEST);
            prideLands.setBlock(footPos, bedBase.setValue(BedBlock.PART, BedPart.FOOT), 3);
            prideLands.setBlock(headPos, bedBase.setValue(BedBlock.PART, BedPart.HEAD), 3);
        }

        BlockPos bowlPos = PrideRockLandmark.DEN_GRINDING_BOWL;
        if (prideLands.isEmptyBlock(bowlPos)) {
            prideLands.setBlock(bowlPos, ModBlocks.GRINDING_BOWL.get().defaultBlockState(), 3);
        }

        worldData.markPrideRockDenFurnished();
    }

    // ── Resident Court (Mufasa, Royal Zazu, Sarabi & Resident Pride) ────────

    /**
     * Idempotently ensures Mufasa, Royal Zazu, Sarabi, and the resident pride exist on Pride Rock
     * when the landmark chunks are loaded and entity-ticking.
     */
    public static void ensureCourtResidents(@NotNull ServerLevel prideLands, @NotNull Stage stage) {
        if (!isPrideRockLoaded(prideLands)) {
            return;
        }

        AABB courtBox = prideRockBox();
        boolean raidOrChallenge =
                stage == Stage.DEFEND_PRIDE_ROCK || WorldData.get(prideLands).isNightChallengeActive();
        boolean ceremonyReady = stage == Stage.SUNRISE_LESSON || stage == Stage.DAWN_CEREMONY;

        // 1. Mufasa — King of Pride Rock
        List<MufasaEntity> kings =
                prideLands.getEntitiesOfClass(MufasaEntity.class, courtBox, m -> m.isAlive() && m.isPrideRockKing());
        if (kings.isEmpty()) {
            BlockPos post = PrideRockLandmark.mufasaPost(prideLands.getDayTime(), raidOrChallenge, ceremonyReady);
            MufasaEntity mufasa = EntityTypes.MUFASA.get().create(prideLands);
            if (mufasa != null) {
                mufasa.moveTo(post.getX() + 0.5D, post.getY(), post.getZ() + 0.5D, -90.0F, 0.0F);
                mufasa.setYHeadRot(-90.0F);
                mufasa.yBodyRot = -90.0F;
                mufasa.setPrideRockKing(true);
                mufasa.setPersistenceRequired();
                if (post.equals(PrideRockLandmark.PROMONTORY_OVERLOOK) && !raidOrChallenge) {
                    mufasa.playClip(MufasaMotion.Clip.STAND_TO_SIT);
                }
                prideLands.addFreshEntity(mufasa);
            }
        }

        // 2. Royal Zazu — perched right beside Mufasa near the cliff rim
        List<ZazuEntity> royalZazus =
                prideLands.getEntitiesOfClass(ZazuEntity.class, courtBox, z -> z.isAlive() && z.isRoyalMajordomo());
        if (royalZazus.isEmpty()) {
            BlockPos perch = PrideRockLandmark.PROMONTORY_PERCH;
            ZazuEntity zazu = EntityTypes.ZAZU.get().create(prideLands);
            if (zazu != null) {
                zazu.moveTo(perch.getX() + 0.5D, perch.getY(), perch.getZ() + 0.5D, -90.0F, 0.0F);
                zazu.setRoyalMajordomo(true);
                zazu.setPersistenceRequired();
                zazu.setCustomName(Component.literal("Zazu"));
                prideLands.addFreshEntity(zazu);
            }
        }

        // 3. Resident pride (Sarabi + pride huntress + playful cub; skip mid-raid)
        if (raidOrChallenge) {
            return;
        }
        ensureResidentSarabi(prideLands, courtBox);
        List<LionEntity> residents = prideLands.getEntitiesOfClass(
                LionEntity.class,
                courtBox,
                l -> l.isAlive()
                        && l.getTags().contains(PRIDE_RESIDENT_TAG)
                        && !l.getTags().contains(PRIDE_SARABI_TAG));
        int missing = RESIDENT_PRIDE_COUNT - 1 - residents.size();
        boolean needsHuntress = residents.stream().noneMatch(l -> !l.isBaby());
        for (int i = 0; i < missing; i++) {
            int slot = needsHuntress ? 1 : 2;
            BlockPos spot = PrideRockLandmark.PRIDE_LOUNGE_SPOTS.get(slot);
            LionEntity lion = EntityTypes.LION.get().create(prideLands);
            if (lion == null) continue;
            lion.moveTo(
                    spot.getX() + 0.5D, spot.getY(), spot.getZ() + 0.5D, prideLands.random.nextFloat() * 360.0F, 0.0F);
            lion.setGender(Gender.FEMALE);
            if (!needsHuntress) lion.setBaby(true);
            needsHuntress = false;
            lion.addTag(PRIDE_RESIDENT_TAG);
            lion.setPersistenceRequired();
            prideLands.addFreshEntity(lion);
        }
    }

    private static void ensureResidentSarabi(ServerLevel level, AABB courtBox) {
        // Earlier saves used a tagged lioness. Only upgrade the court resident, never a named pet.
        List<LionEntity> legacy = level.getEntitiesOfClass(
                LionEntity.class,
                courtBox,
                l -> l.isAlive()
                        && l.getTags().contains(PRIDE_RESIDENT_TAG)
                        && l.getTags().contains(PRIDE_SARABI_TAG));
        if (level.getEntitiesOfClass(SarabiEntity.class, courtBox, SarabiEntity::isPrideRockQueen)
                .isEmpty()) {
            SarabiEntity queen = EntityTypes.SARABI.get().create(level);
            if (queen == null) return;
            if (legacy.isEmpty()) {
                BlockPos home = PrideRockLandmark.PRIDE_LOUNGE_SPOTS.get(0);
                queen.moveTo(home.getX() + 0.5, home.getY(), home.getZ() + 0.5, -90, 0);
            } else {
                LionEntity old = legacy.get(0);
                queen.copyPosition(old);
                queen.setYHeadRot(old.getYHeadRot());
                queen.yBodyRot = old.yBodyRot;
                queen.setCustomName(old.getCustomName());
                queen.setCustomNameVisible(old.isCustomNameVisible());
                queen.setHealth(queen.getMaxHealth() * old.getHealth() / old.getMaxHealth());
                old.getTags().forEach(queen::addTag);
            }
            queen.addTag(PRIDE_RESIDENT_TAG);
            queen.addTag(PRIDE_SARABI_TAG);
            queen.setPersistenceRequired();
            if (!level.addFreshEntity(queen)) return;
        }
        legacy.forEach(LionEntity::discard);
    }

    // ── Foothill Hyena Scouts Encounter (Stage 4) ───────────────────────────

    private static void tickFoothillScouts(@NotNull ServerLevel prideLands, @NotNull WorldData worldData) {
        if (!worldData.areFoothillScoutsSpawned()) {
            ensureFoothillScoutsActive(prideLands, worldData, true);
            return;
        }

        List<Monster> scouts = getActiveTaggedMonsters(prideLands, FOOTHILL_SCOUT_TAG);
        if (scouts.isEmpty()) {
            clearFoothillScouts(prideLands, worldData);
            ServerPlayer victor = findNearestPlayerTo(prideLands, PrideRockLandmark.FOOTHILLS_CAMP, 160.0D);
            if (victor == null && !prideLands.players().isEmpty()) {
                victor = prideLands.players().get(0);
            }
            if (victor != null) {
                worldData
                        .getQuestManager()
                        .tryAdvance(PrideRockQuestline.QUEST_ID, victor, QuestTrigger.FOOTHILL_SCOUTS_CLEARED);
            }
            return;
        }

        SCOUT_BOSS_EVENT.setProgress(Mth.clamp(scouts.size() / (float) FOOTHILL_SCOUT_COUNT, 0.0F, 1.0F));
        syncBossBarPlayers(prideLands, SCOUT_BOSS_EVENT, PrideRockLandmark.FOOTHILLS_CAMP, 110.0D);
    }

    private static void ensureFoothillScoutsActive(
            @NotNull ServerLevel prideLands, @NotNull WorldData worldData, boolean requirePlayerNearby) {
        if (worldData.areFoothillScoutsSpawned()) {
            return;
        }
        if (!prideLands.isPositionEntityTicking(PrideRockLandmark.FOOTHILLS_CAMP)) {
            return;
        }
        if (requirePlayerNearby && findNearestPlayerTo(prideLands, PrideRockLandmark.FOOTHILLS_CAMP, 110.0D) == null) {
            return;
        }

        spawnFoothillScouts(prideLands, PrideRockLandmark.FOOTHILLS_CAMP);
        worldData.setFoothillScoutsSpawned(true);
        SCOUT_BOSS_EVENT.setProgress(1.0F);
        syncBossBarPlayers(prideLands, SCOUT_BOSS_EVENT, PrideRockLandmark.FOOTHILLS_CAMP, 110.0D);
        prideLands.playSound(
                null, PrideRockLandmark.FOOTHILLS_CAMP, SoundEvents.WOLF_HOWL, SoundSource.HOSTILE, 2.0F, 1.05F);
    }

    /** Spawns the 4 western foothill hyena scouts tagged with {@link #FOOTHILL_SCOUT_TAG}. */
    public static int spawnFoothillScouts(@NotNull ServerLevel level, @NotNull BlockPos campCenter) {
        int spawned = 0;
        int[][] offsets = {{-3, -2}, {3, -2}, {-2, 3}, {2, 3}};
        for (int i = 0; i < FOOTHILL_SCOUT_COUNT; i++) {
            int sx = campCenter.getX() + offsets[i][0];
            int sz = campCenter.getZ() + offsets[i][1];
            int surfaceY = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, sx, sz);
            int sy = Math.abs(surfaceY - campCenter.getY()) <= 10 ? surfaceY : campCenter.getY();
            HyenaEntity scout = EntityTypes.HYENA.get().create(level);
            if (scout == null) continue;
            scout.moveTo(sx + 0.5D, sy, sz + 0.5D, level.random.nextFloat() * 360.0F, 0.0F);
            scout.setVariant(i % 3);
            scout.addTag(FOOTHILL_SCOUT_TAG);
            scout.setPersistenceRequired();
            level.addFreshEntity(scout);
            spawned++;
        }
        return spawned;
    }

    public static void clearFoothillScouts(@NotNull ServerLevel level, @NotNull WorldData worldData) {
        for (Monster scout : getActiveTaggedMonsters(level, FOOTHILL_SCOUT_TAG)) {
            scout.discard();
        }
        worldData.setFoothillScoutsSpawned(false);
        SCOUT_BOSS_EVENT.removeAllPlayers();
    }

    // ── Two-Wave Retaliation Hyena Siege (Stage 9) ──────────────────────────

    private static void tickRaid(@NotNull ServerLevel prideLands, @NotNull WorldData worldData) {
        int wave = worldData.getPrideRockRaidWave();
        if (wave <= 0) {
            ensureRaidWave1Active(prideLands, worldData, true);
            return;
        }

        List<Monster> raidHyenas = getActiveTaggedMonsters(prideLands, RAID_HYENA_TAG);
        if (raidHyenas.isEmpty()) {
            if (wave == 1) {
                launchRaidWave2(prideLands, worldData);
                return;
            }
            // Wave 2 cleared — siege won!
            clearRaid(prideLands, worldData);
            ServerPlayer victor = findNearestPlayerTo(prideLands, PrideRockLandmark.DEN_MOUTH, RAID_BOSSBAR_RANGE * 2);
            if (victor == null && !prideLands.players().isEmpty()) {
                victor = prideLands.players().get(0);
            }
            if (victor != null) {
                worldData
                        .getQuestManager()
                        .tryAdvance(PrideRockQuestline.QUEST_ID, victor, QuestTrigger.PRIDE_ROCK_RAID_CLEARED);
            }
            return;
        }

        int totalInWave = (wave == 1) ? RAID_WAVE1_COUNT : RAID_WAVE2_COUNT;
        RAID_BOSS_EVENT.setName(Component.literal(
                wave == 1 ? "Hyena Siege on Pride Rock — Wave 1/2" : "Hyena Siege on Pride Rock — Wave 2/2 (Alpha)"));
        RAID_BOSS_EVENT.setColor(wave == 1 ? BossEvent.BossBarColor.YELLOW : BossEvent.BossBarColor.RED);
        RAID_BOSS_EVENT.setProgress(Mth.clamp(raidHyenas.size() / (float) totalInWave, 0.0F, 1.0F));
        syncBossBarPlayers(prideLands, RAID_BOSS_EVENT, PrideRockLandmark.DEN_MOUTH, RAID_BOSSBAR_RANGE);

        nudgeRaidersUpTrail(raidHyenas);
    }

    private static void ensureRaidWave1Active(
            @NotNull ServerLevel prideLands, @NotNull WorldData worldData, boolean requirePlayerNearby) {
        if (worldData.getPrideRockRaidWave() > 0) {
            return;
        }
        if (!prideLands.isPositionEntityTicking(PrideRockLandmark.SOUTH_PATH_FOOT)
                || !prideLands.isPositionEntityTicking(PrideRockLandmark.SOUTH_PATH_MID)) {
            return;
        }
        if (requirePlayerNearby && !hasPlayerNearPrideRock(prideLands, RAID_TRIGGER_RANGE)) {
            return;
        }

        spawnRaidWave(
                prideLands,
                PrideRockLandmark.SOUTH_PATH_FOOT,
                PrideRockLandmark.SOUTH_PATH_MID,
                RAID_WAVE1_COUNT,
                3,
                false,
                RAID_HYENA_TAG);
        worldData.setPrideRockRaidWave(1);
        RAID_BOSS_EVENT.setName(Component.literal("Hyena Siege on Pride Rock — Wave 1/2"));
        RAID_BOSS_EVENT.setColor(BossEvent.BossBarColor.YELLOW);
        RAID_BOSS_EVENT.setProgress(1.0F);
        syncBossBarPlayers(prideLands, RAID_BOSS_EVENT, PrideRockLandmark.DEN_MOUTH, RAID_BOSSBAR_RANGE);

        prideLands.playSound(
                null, PrideRockLandmark.SOUTH_PATH_FOOT, SoundEvents.WOLF_HOWL, SoundSource.HOSTILE, 3.0F, 0.85F);
        ChatHelper.broadcastNpcMessage(
                prideLands, "Mufasa", "Hyenas on the south trail! Stand with me — hold Pride Rock!");
    }

    private static void launchRaidWave2(@NotNull ServerLevel prideLands, @NotNull WorldData worldData) {
        spawnRaidWave(
                prideLands,
                PrideRockLandmark.SOUTH_PATH_FOOT,
                PrideRockLandmark.SOUTH_PATH_MID,
                RAID_WAVE2_COUNT,
                3,
                true,
                RAID_HYENA_TAG);
        worldData.setPrideRockRaidWave(2);
        RAID_BOSS_EVENT.setName(Component.literal("Hyena Siege on Pride Rock — Wave 2/2 (Alpha)"));
        RAID_BOSS_EVENT.setColor(BossEvent.BossBarColor.RED);
        RAID_BOSS_EVENT.setProgress(1.0F);
        syncBossBarPlayers(prideLands, RAID_BOSS_EVENT, PrideRockLandmark.DEN_MOUTH, RAID_BOSSBAR_RANGE);

        prideLands.playSound(
                null, PrideRockLandmark.SOUTH_PATH_FOOT, SoundEvents.WOLF_HOWL, SoundSource.HOSTILE, 3.5F, 0.7F);
        playVictoryRoar(prideLands);
        ChatHelper.broadcastNpcMessage(
                prideLands,
                "Mufasa",
                "Hold the ridge! A second wave is climbing from the foothills — and their Graveyard Pack Alpha leads them!");
    }

    /**
     * Spawns a 6-hyena raid pack (4 living + 2 skeletal) tagged with {@link #RAID_HYENA_TAG}.
     * Exposed for game tests as well as Pride Rock raids.
     */
    public static int spawnRaidPack(@NotNull ServerLevel level, @NotNull BlockPos footPos, @NotNull BlockPos midPos) {
        return spawnRaidWave(level, footPos, midPos, RAID_HYENA_COUNT, 4, false, RAID_HYENA_TAG);
    }

    private static int spawnRaidWave(
            @NotNull ServerLevel level,
            @NotNull BlockPos footPos,
            @NotNull BlockPos midPos,
            int totalCount,
            int livingCount,
            boolean includeAlpha,
            @NotNull String tag) {
        int spawned = 0;
        for (int i = 0; i < totalCount; i++) {
            BlockPos base = (i % 2 == 0) ? footPos : midPos;
            int offsetX = ((i / 2) - 1) * 2;
            int offsetZ = (i % 2 == 0) ? 0 : 1;
            int sx = base.getX() + offsetX;
            int sz = base.getZ() + offsetZ;
            int surfaceY = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, sx, sz);
            int sy = surfaceY > 0 ? surfaceY : base.getY();
            boolean isAlpha = includeAlpha && i == totalCount - 1;
            Mob raider = (!isAlpha && i < livingCount)
                    ? EntityTypes.HYENA.get().create(level)
                    : EntityTypes.SKELETAL_HYENA.get().create(level);
            if (raider == null) continue;
            raider.moveTo(sx + 0.5D, sy, sz + 0.5D, -90.0F, 0.0F);
            raider.addTag(tag);
            raider.setPersistenceRequired();
            if (raider instanceof HyenaEntity hyena) {
                hyena.setVariant(i % 3);
            }
            if (isAlpha) {
                raider.setCustomName(Component.literal("Graveyard Pack Alpha"));
                raider.setCustomNameVisible(true);
                AttributeInstance maxHp = raider.getAttribute(Attributes.MAX_HEALTH);
                if (maxHp != null) {
                    maxHp.setBaseValue(48.0D);
                    raider.setHealth(48.0F);
                }
                raider.addEffect(new MobEffectInstance(MobEffects.GLOWING, 6000, 0, true, false, false));
                raider.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 6000, 0, true, false, false));
            }
            level.addFreshEntity(raider);
            spawned++;
        }
        return spawned;
    }

    /** Removes all active siege raid hyenas, clears the wave state, and hides the raid boss bar. */
    public static void clearRaid(@NotNull ServerLevel level, @NotNull WorldData worldData) {
        for (Monster raider : getActiveTaggedMonsters(level, RAID_HYENA_TAG)) {
            raider.discard();
        }
        worldData.setPrideRockRaidWave(0);
        RAID_BOSS_EVENT.removeAllPlayers();
    }

    private static void nudgeRaidersUpTrail(@NotNull List<Monster> raiders) {
        BlockPos assaultTarget = PrideRockLandmark.SOUTH_PATH_TOP;
        for (Monster hyena : raiders) {
            if (hyena.getTarget() == null && hyena.getNavigation().isDone()) {
                hyena.getNavigation()
                        .moveTo(assaultTarget.getX() + 0.5D, assaultTarget.getY(), assaultTarget.getZ() + 0.5D, 1.15D);
            }
        }
    }

    // ── Post-Quest Repeatable Night Defense Challenge (King's Horn on Tip) ──

    /**
     * Triggered when a player blows the King's Horn on Pride Rock's promontory tip:
     * <ul>
     *   <li><b>Daytime:</b> Mufasa and the resident pride answer with a triumphant Royal Chorus Roar.</li>
     *   <li><b>Nighttime (after completing The King's Watch):</b> Summons a repeatable 6-hyena Night
     *       Assault up the south trail for Royal Spoils!</li>
     * </ul>
     */
    public static boolean handleKingsHornOnPromontory(@NotNull ServerLevel level, @NotNull ServerPlayer player) {
        if (level.dimension() != Dimensions.PRIDE_LANDS_LEVEL
                || !PrideRockLandmark.isOnPromontoryTip(player.getX(), player.getY(), player.getZ())) {
            return false;
        }
        WorldData worldData = WorldData.get(level);
        Stage stage = worldData.getQuestManager().getStage(PrideRockQuestline.QUEST_ID, Stage.class);

        if (PrideRockLandmark.isNightTime(level.getDayTime())
                && stage == Stage.COMPLETE
                && !worldData.isNightChallengeActive()) {
            return startNightChallenge(level, worldData, player);
        }

        // Daytime Royal Chorus Roar
        playVictoryRoar(level);
        spawnHorizonRing(
                level,
                PrideRockLandmark.PROMONTORY_TIP.getX() + 0.5D,
                PrideRockLandmark.PROMONTORY_TIP.getY() + 1.2D,
                PrideRockLandmark.PROMONTORY_TIP.getZ() + 0.5D,
                3.2D,
                32);
        for (Mob lion : level.getEntitiesOfClass(
                Mob.class,
                prideRockBox(),
                l -> (l instanceof LionEntity && l.isAlive() && !l.isBaby())
                        || (l instanceof SarabiEntity queen && queen.isPrideRockQueen()))) {
            level.playSound(
                    null, lion.blockPosition(), ModSoundEvents.LION_AMBIENT.get(), SoundSource.NEUTRAL, 1.0F, 1.0F);
        }
        ChatHelper.sendNpcMessage(
                player, "Mufasa", "The Pride answers your call! The savannah hears the voice of Pride Rock.");
        return true;
    }

    public static boolean startNightChallenge(
            @NotNull ServerLevel prideLands, @NotNull WorldData worldData, @NotNull ServerPlayer challenger) {
        if (worldData.isNightChallengeActive()) {
            return false;
        }
        if (!prideLands.isPositionEntityTicking(PrideRockLandmark.SOUTH_PATH_FOOT)
                || !prideLands.isPositionEntityTicking(PrideRockLandmark.SOUTH_PATH_MID)) {
            return false;
        }
        spawnRaidWave(
                prideLands,
                PrideRockLandmark.SOUTH_PATH_FOOT,
                PrideRockLandmark.SOUTH_PATH_MID,
                NIGHT_CHALLENGE_COUNT,
                3,
                true,
                NIGHT_CHALLENGE_TAG);
        worldData.setNightChallengeActive(true);
        NIGHT_CHALLENGE_BOSS_EVENT.setProgress(1.0F);
        syncBossBarPlayers(prideLands, NIGHT_CHALLENGE_BOSS_EVENT, PrideRockLandmark.DEN_MOUTH, RAID_BOSSBAR_RANGE);
        prideLands.playSound(
                null, PrideRockLandmark.SOUTH_PATH_FOOT, SoundEvents.WOLF_HOWL, SoundSource.HOSTILE, 3.0F, 0.75F);
        ChatHelper.broadcastNpcMessage(
                prideLands,
                "Mufasa",
                "Your horn calls the prowlers out of the dark! Stand beside me and claim the spoils of the night!");
        return true;
    }

    private static void tickNightChallenge(@NotNull ServerLevel prideLands, @NotNull WorldData worldData) {
        List<Monster> raiders = getActiveTaggedMonsters(prideLands, NIGHT_CHALLENGE_TAG);
        if (raiders.isEmpty()) {
            worldData.setNightChallengeActive(false);
            NIGHT_CHALLENGE_BOSS_EVENT.removeAllPlayers();
            playVictoryRoar(prideLands);
            ServerPlayer victor = findNearestPlayerTo(prideLands, PrideRockLandmark.DEN_MOUTH, RAID_BOSSBAR_RANGE);
            if (victor != null) {
                victor.addItem(new ItemStack(ModItems.PEACOCK_GEM.get(), 2));
                victor.addItem(new ItemStack(ModItems.SILVER_INGOT.get(), 4));
                victor.addItem(new ItemStack(Items.GOLDEN_APPLE, 1));
                victor.giveExperiencePoints(250);
                ChatHelper.sendNpcMessage(
                        victor,
                        "Mufasa",
                        "The night belongs to the Pride! Take these royal spoils with the gratitude of Pride Rock.");
            }
            return;
        }

        NIGHT_CHALLENGE_BOSS_EVENT.setProgress(Mth.clamp(raiders.size() / (float) NIGHT_CHALLENGE_COUNT, 0.0F, 1.0F));
        syncBossBarPlayers(prideLands, NIGHT_CHALLENGE_BOSS_EVENT, PrideRockLandmark.DEN_MOUTH, RAID_BOSSBAR_RANGE);
        nudgeRaidersUpTrail(raiders);
    }

    // ── Quest Story Beats (Sunrise Lesson, Rafiki Ward, Royal Feast, Bounty) ─

    /** Plays Mufasa's soft sunrise lesson effects when teaching the player at the cliff edge. */
    public static void playSunriseLessonEffects(@NotNull ServerPlayer player) {
        ServerLevel level = player.serverLevel();
        for (MufasaEntity mufasa :
                level.getEntitiesOfClass(MufasaEntity.class, prideRockBox(), MufasaEntity::isAlive)) {
            mufasa.performCeremonialRoar();
        }
        level.playSound(
                null,
                PrideRockLandmark.PROMONTORY_OVERLOOK,
                ModSoundEvents.LION_ROAR.get(),
                SoundSource.NEUTRAL,
                2.0F,
                0.88F);
        spawnVerticalSunbeam(level, PrideRockLandmark.PROMONTORY_TIP, 18);
    }

    /** Grants Rafiki's Ancestral Ward buff when anointing the player for the Elephant Graveyard. */
    public static void applyRafikiAncestralWard(@NotNull ServerPlayer player) {
        player.addEffect(
                new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, RAFIKI_WARD_DURATION_TICKS, 1, true, false, true));
        player.addEffect(
                new MobEffectInstance(MobEffects.NIGHT_VISION, RAFIKI_WARD_DURATION_TICKS, 0, true, false, true));
        player.addEffect(
                new MobEffectInstance(MobEffects.FIRE_RESISTANCE, RAFIKI_WARD_DURATION_TICKS, 0, true, false, true));
        ServerLevel level = player.serverLevel();
        level.sendParticles(
                ParticleTypes.END_ROD, player.getX(), player.getY() + 1.6D, player.getZ(), 18, 0.5D, 0.5D, 0.5D, 0.04D);
        level.playSound(null, player.blockPosition(), SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 0.9F, 1.25F);
    }

    /** Heals Mufasa and the resident pride with joyful heart particles when the player brings the Royal Feast. */
    public static void celebrateRoyalFeast(@NotNull ServerLevel level) {
        AABB box = prideRockBox();
        for (MufasaEntity mufasa : level.getEntitiesOfClass(MufasaEntity.class, box, MufasaEntity::isAlive)) {
            mufasa.setHealth(mufasa.getMaxHealth());
            level.sendParticles(
                    ParticleTypes.HEART,
                    mufasa.getX(),
                    mufasa.getY() + 1.6D,
                    mufasa.getZ(),
                    8,
                    0.6D,
                    0.4D,
                    0.6D,
                    0.02D);
        }
        for (Mob lion : level.getEntitiesOfClass(
                Mob.class, box, l -> l.isAlive() && l.getTags().contains(PRIDE_RESIDENT_TAG))) {
            lion.setHealth(lion.getMaxHealth());
            level.sendParticles(
                    ParticleTypes.HEART, lion.getX(), lion.getY() + 1.1D, lion.getZ(), 6, 0.5D, 0.3D, 0.5D, 0.02D);
        }
        level.playSound(
                null, PrideRockLandmark.DEN_MOUTH, SoundEvents.PLAYER_LEVELUP, SoundSource.NEUTRAL, 0.85F, 1.05F);
    }

    /**
     * Repeatable post-quest bounty: trading 8 Hyena Bones to Mufasa rewards royal gifts, XP, and
     * Pride's Blessing.
     */
    public static boolean tryMufasaBoneBounty(@NotNull ServerPlayer player) {
        int found = 0;
        for (ItemStack stack : player.getInventory().items) {
            if (stack.is(ModItems.HYENA_BONE.get())) {
                found += stack.getCount();
                if (found >= ROYAL_BOUNTY_BONE_COST) break;
            }
        }
        if (found < ROYAL_BOUNTY_BONE_COST) {
            return false;
        }

        int remaining = ROYAL_BOUNTY_BONE_COST;
        for (ItemStack stack : player.getInventory().items) {
            if (remaining <= 0) break;
            if (stack.is(ModItems.HYENA_BONE.get())) {
                int take = Math.min(remaining, stack.getCount());
                stack.shrink(take);
                remaining -= take;
            }
        }

        ServerLevel level = player.serverLevel();
        if (level.random.nextBoolean()) {
            player.addItem(new ItemStack(ModItems.PEACOCK_GEM.get(), 2));
        } else {
            player.addItem(new ItemStack(ModItems.CHOCOLATE_MUFASA.get(), 1));
            player.addItem(new ItemStack(ModItems.ANCESTORS_SIGHT.get(), 1));
        }
        player.giveExperiencePoints(120);
        applySunriseBlessing(player, PrideRockLandmark.dayNumber(level.getDayTime()), false);
        ChatHelper.sendNpcMessage(
                player,
                "Mufasa",
                "Another pack pushed back from our borders! Accept the Pride's gratitude and blessing, protector.");
        return true;
    }

    // ── Movie-Faithful Choreographed Ceremonies (Rafiki + Herds + Mufasa) ───

    /** Starts the full Dawn Crowning Ceremony (Rafiki + Mufasa + Sarabi + Zazu + gathered herds below). */
    public static void playDawnCeremonyEffects(@NotNull ServerPlayer player) {
        ServerLevel level = player.serverLevel();
        long day = PrideRockLandmark.dayNumber(level.getDayTime());
        applySunriseBlessing(player, day, false);
        startChoreographedCeremony(level, PrideRockLandmark.PROMONTORY_TIP, false, null);
    }

    /** Grants the repeatable daily Sunrise Blessing at the tip of Pride Rock. */
    public static boolean tryGrantDailySunriseBlessing(@NotNull ServerPlayer player, long day) {
        PlayerData data = PlayerDataProvider.get(player);
        if (data.getLastPrideBlessingDay() == day) {
            return false;
        }
        applySunriseBlessing(player, day, true);
        return true;
    }

    private static void applySunriseBlessing(@NotNull ServerPlayer player, long day, boolean announce) {
        PlayerData data = PlayerDataProvider.get(player);
        data.setLastPrideBlessingDay(day);

        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, BLESSING_DURATION_TICKS, 0, true, false, true));
        player.addEffect(
                new MobEffectInstance(MobEffects.MOVEMENT_SPEED, BLESSING_DURATION_TICKS, 0, true, false, true));
        player.addEffect(
                new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, BLESSING_DURATION_TICKS, 0, true, false, true));
        player.addEffect(new MobEffectInstance(MobEffects.SATURATION, 40, 0, true, false, false));

        ServerLevel level = player.serverLevel();
        spawnVerticalSunbeam(level, PrideRockLandmark.PROMONTORY_TIP, 16);
        level.playSound(
                null,
                PrideRockLandmark.PROMONTORY_TIP,
                ModSoundEvents.LION_ROAR.get(),
                SoundSource.NEUTRAL,
                1.5F,
                0.9F);
        if (announce) {
            ChatHelper.sendNpcMessage(
                    player,
                    "Mufasa",
                    "Let the morning sun strengthen you, friend. Carry the Pride's blessing wherever the light touches.");
        }
    }

    /**
     * Triggers the iconic Circle of Life presentation when the player brings their tamed Simba
     * to the tip of Pride Rock (repeatable once per day; awards advancement on first time).
     */
    public static boolean trySimbaPresentation(@NotNull ServerPlayer player, long day) {
        PlayerData data = PlayerDataProvider.get(player);
        if (data.getLastSimbaPresentationDay() == day) {
            return false;
        }
        ServerLevel level = player.serverLevel();
        AABB tipBox = new AABB(PrideRockLandmark.PROMONTORY_TIP).inflate(10.0D);
        List<SimbaEntity> simbas = level.getEntitiesOfClass(
                SimbaEntity.class, tipBox, s -> s.isAlive() && player.getUUID().equals(s.getOwnerUUID()));
        if (simbas.isEmpty()) {
            return false;
        }
        performSimbaPresentation(player, simbas.get(0), day);
        return true;
    }

    /**
     * Executes the iconic Circle of Life Simba Presentation: Rafiki walks to the tip with his
     * staff, savannah herds assemble below the overhang, Circle of Life plays, Rafiki lifts &
     * reveals Simba, elephants trumpet, Mufasa roars, and Simba receives his royal blessing.
     */
    public static void performSimbaPresentation(@NotNull ServerPlayer player, @NotNull SimbaEntity simba, long day) {
        PlayerData data = PlayerDataProvider.get(player);
        data.setLastSimbaPresentationDay(day);

        ServerLevel level = player.serverLevel();
        simba.setHealth(simba.getMaxHealth());
        simba.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, SIMBA_BOOST_DURATION_TICKS, 1, true, false, true));
        simba.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 400, 1, true, false, true));
        simba.addEffect(
                new MobEffectInstance(MobEffects.DAMAGE_BOOST, SIMBA_BOOST_DURATION_TICKS, 0, true, false, true));
        if (simba.isBaby()) {
            simba.ageUp(SIMBA_PRESENTATION_AGE_SECONDS, true);
        }

        ModCriteriaTriggers.PRESENT_SIMBA.trigger(player);
        startChoreographedCeremony(level, PrideRockLandmark.PROMONTORY_TIP, true, simba);
    }

    /**
     * Stages the full ceremonial cast on Pride Rock (Rafiki, Mufasa, Sarabi, Zazu, optional Simba)
     * plus the gathered savannah herd semicircle on the sunlit plain directly below the overhang.
     */
    public static void startChoreographedCeremony(
            @NotNull ServerLevel level, @NotNull BlockPos tip, boolean simbaPresentation, @Nullable SimbaEntity simba) {
        if (level.dimension() != Dimensions.PRIDE_LANDS_LEVEL) return;
        releaseCeremonySimba(level);
        departures.clear();
        if (activeCeremony != null) activeCeremony.stopWatching();
        clearSpectators(level);
        Stage stage = WorldData.get(level).getQuestManager().getStage(PrideRockQuestline.QUEST_ID, Stage.class);
        ensureCourtResidents(level, stage);
        RafikiEntity host = ensureCeremonyHost(level);
        if (host != null) host.cancelCubPresentation();
        UUID cubId = host != null && simbaPresentation && simba != null && simba.isAlive() && simba.isBaby()
                ? simba.getUUID()
                : null;
        activeCeremony = new ActiveCeremony(
                tip.immutable(),
                simbaPresentation,
                cubId,
                host,
                rafikiMark(level, PrideRockLandmark.CEREMONY_RAFIKI_POS));

        // Clear any entrance playback now. The cub's score starts on the final approach.
        cueCeremonyMusic(level, tip, false);
        if (cubId == null) {
            level.playSound(null, tip, ModSoundEvents.MUSIC_CIRCLE_OF_LIFE.get(), SoundSource.RECORDS, 1.6F, 1.0F);
        }
        level.playSound(null, tip, SoundEvents.BEACON_ACTIVATE, SoundSource.NEUTRAL, 0.85F, 1.15F);

        AABB courtBox = prideRockBox();
        for (MufasaEntity mufasa :
                level.getEntitiesOfClass(MufasaEntity.class, courtBox, m -> m.isAlive() && m.isPrideRockKing())) {
            mufasa.standForCeremony();
            activeCeremony.stage(mufasa, Vec3.atBottomCenterOf(PrideRockLandmark.CEREMONY_MUFASA_POS));
        }
        for (SarabiEntity sarabi :
                level.getEntitiesOfClass(SarabiEntity.class, courtBox, SarabiEntity::isPrideRockQueen)) {
            sarabi.prepareForCeremony();
            if (cubId != null) activeCeremony.queen = sarabi;
            activeCeremony.stage(sarabi, Vec3.atBottomCenterOf(PrideRockLandmark.CEREMONY_SARABI_POS));
        }
        for (ZazuEntity zazu :
                level.getEntitiesOfClass(ZazuEntity.class, courtBox, z -> z.isAlive() && z.isRoyalMajordomo())) {
            activeCeremony.stage(zazu, Vec3.atBottomCenterOf(PrideRockLandmark.PROMONTORY_PERCH));
        }
        if (simba != null && simba.isAlive()) {
            simba.setOrderedToSit(false);
            simba.setInSittingPose(false);
            simba.setWatchingWater(false);
            Vec3 target = cubId != null
                    ? activeCeremony.mark.add(RafikiEntity.cubOffset(0, simba.cubRenderScale()))
                    : Vec3.atBottomCenterOf(PrideRockLandmark.CEREMONY_SIMBA_POS);
            activeCeremony.stage(simba, target);
        }

        // Gather the savannah congregation + recruit wild animals already out on the plain
        spawnCeremonySpectators(level, activeCeremony);
        recruitFarSavannahAnimals(level, activeCeremony);

        if (simbaPresentation) {
            ChatHelper.broadcastNpcMessage(
                    level,
                    "Rafiki",
                    "Ah... it is time! Look out, creatures of de Pride Lands — behold de future king!");
        } else {
            ChatHelper.broadcastNpcMessage(
                    level,
                    "Rafiki",
                    "Gather round, creatures of de Pride Lands! Today we honor a true protector of de realm!");
        }
    }

    private record SpectatorSpec(EntityType<?> type, boolean baby) {}

    /**
     * Spawns a grand 3-tier amphitheater of savannah herds marching in from far across the plain
     * (smaller species up front, towering elephants and giraffes framing the outer arc).
     */
    private static void spawnCeremonySpectators(@NotNull ServerLevel level, ActiveCeremony ceremony) {
        List<BlockPos> spots = PrideRockLandmark.CEREMONY_SPECTATOR_SPOTS;
        SpectatorSpec[] cast = {
            // Row 1 — Inner foreground arc (12 spots)
            new SpectatorSpec(EntityTypes.FLAMINGO.get(), false),
            new SpectatorSpec(EntityTypes.DIKDIK.get(), false),
            new SpectatorSpec(EntityTypes.MEERKAT.get(), false),
            new SpectatorSpec(EntityTypes.MEERKAT.get(), false),
            new SpectatorSpec(EntityTypes.DIKDIK.get(), false),
            new SpectatorSpec(EntityTypes.FLAMINGO.get(), false),
            new SpectatorSpec(EntityTypes.WARTHOG.get(), false),
            new SpectatorSpec(EntityTypes.ZEBRA.get(), false),
            new SpectatorSpec(EntityTypes.ZEBRA.get(), true),
            new SpectatorSpec(EntityTypes.OSTRICH.get(), false),
            new SpectatorSpec(EntityTypes.ZEBRA.get(), false),
            new SpectatorSpec(EntityTypes.WARTHOG.get(), false),
            // Row 2 — Mid grand herd arc (14 spots)
            new SpectatorSpec(EntityTypes.WILDEBEEST.get(), false),
            new SpectatorSpec(EntityTypes.GEMSBOK.get(), false),
            new SpectatorSpec(EntityTypes.RHINO.get(), false),
            new SpectatorSpec(EntityTypes.ZEBRA.get(), false),
            new SpectatorSpec(EntityTypes.GEMSBOK.get(), false),
            new SpectatorSpec(EntityTypes.RHINO.get(), false),
            new SpectatorSpec(EntityTypes.WILDEBEEST.get(), false),
            new SpectatorSpec(EntityTypes.OSTRICH.get(), false),
            new SpectatorSpec(EntityTypes.FLAMINGO.get(), false),
            new SpectatorSpec(EntityTypes.HIPPO.get(), false),
            new SpectatorSpec(EntityTypes.WILDEBEEST.get(), false),
            new SpectatorSpec(EntityTypes.RHINO.get(), true),
            new SpectatorSpec(EntityTypes.OSTRICH.get(), false),
            new SpectatorSpec(EntityTypes.HIPPO.get(), false),
            // Row 3 — Outer monumental skyline arc (12 spots: elephants, giraffes, flanking herds)
            new SpectatorSpec(EntityTypes.WILDEBEEST.get(), false),
            new SpectatorSpec(EntityTypes.ELEPHANT.get(), false),
            new SpectatorSpec(EntityTypes.GIRAFFE.get(), false),
            new SpectatorSpec(EntityTypes.ELEPHANT.get(), false),
            new SpectatorSpec(EntityTypes.ELEPHANT.get(), true),
            new SpectatorSpec(EntityTypes.GIRAFFE.get(), false),
            new SpectatorSpec(EntityTypes.GEMSBOK.get(), false),
            new SpectatorSpec(EntityTypes.GIRAFFE.get(), false),
            new SpectatorSpec(EntityTypes.ELEPHANT.get(), false),
            new SpectatorSpec(EntityTypes.GIRAFFE.get(), true),
            new SpectatorSpec(EntityTypes.ELEPHANT.get(), false),
            new SpectatorSpec(EntityTypes.GIRAFFE.get(), false)
        };

        for (int i = 0; i < Math.min(spots.size(), cast.length); i++) {
            BlockPos rawSpot = spots.get(i);
            if (!level.isPositionEntityTicking(rawSpot)) {
                continue;
            }
            BlockPos finalSpot = resolveOpenPlainSpot(level, rawSpot);
            SpectatorSpec spec = cast[i];
            Entity created = spec.type().create(level);
            if (!(created instanceof Mob mob)) continue;
            if (spec.baby() && mob instanceof AgeableMob ageable) {
                ageable.setBaby(true);
            }
            BlockPos startPos = chooseFarStartPos(level, finalSpot, i);
            float startYaw = yawToward(
                    startPos.getX() + 0.5D, startPos.getZ() + 0.5D, finalSpot.getX() + 0.5D, finalSpot.getZ() + 0.5D);
            mob.moveTo(startPos.getX() + 0.5D, startPos.getY(), startPos.getZ() + 0.5D, startYaw, 0.0F);
            mob.setYHeadRot(startYaw);
            mob.yBodyRot = startYaw;
            mob.addTag(CEREMONY_SPECTATOR_TAG);
            mob.setPersistenceRequired();
            if (!level.addFreshEntity(mob)) continue;
            ceremony.spectatorTargets.put(
                    mob, new Vec3(finalSpot.getX() + 0.5D, finalSpot.getY(), finalSpot.getZ() + 0.5D));
        }
    }

    /**
     * Summons wild savannah animals already roaming far out on the plain east of Pride Rock so they
     * visibly turn and trot/walk in to join the outer amphitheater, then return to wild AI afterward.
     */
    private static void recruitFarSavannahAnimals(@NotNull ServerLevel level, ActiveCeremony ceremony) {
        AABB savannahBox =
                new AABB(PrideRockLandmark.CENTER_X + 56, 56, -90, PrideRockLandmark.CENTER_X + 175, 110, 90);
        List<ModAnimal> candidates = level.getEntitiesOfClass(ModAnimal.class, savannahBox, animal -> {
            if (!animal.isAlive()
                    || animal instanceof LionEntity
                    || animal instanceof ZazuEntity
                    || animal instanceof BugEntity
                    || animal instanceof ToucanEntity) {
                return false;
            }
            if (animal.getTags().contains(CEREMONY_SPECTATOR_TAG)
                    || animal.getTags().contains(CEREMONY_RECRUITED_TAG)
                    || animal.getTags().contains(PRIDE_RESIDENT_TAG)) {
                return false;
            }
            return !animal.isLeashed() && !animal.isPassenger() && animal.getTarget() == null && !animal.isInWater();
        });
        if (candidates.isEmpty()) return;

        BlockPos tip = PrideRockLandmark.PROMONTORY_TIP;
        candidates.sort(Comparator.comparingDouble(a -> a.distanceToSqr(tip.getX(), a.getY(), tip.getZ())));

        int recruited = 0;
        int maxRecruited = 20;
        for (ModAnimal animal : candidates) {
            if (recruited >= maxRecruited) break;
            // Place recruited wild herds along an outer gathering arc behind Row 3 matching their bearing.
            double angle = Mth.clamp(
                    Math.atan2(animal.getZ() - tip.getZ(), Math.max(8.0D, animal.getX() - tip.getX())), -0.88D, 0.88D);
            double radius = 44.0D + (recruited % 3) * 5.0D;
            int tx = tip.getX() + (int) Math.round(Math.cos(angle) * radius);
            int tz = tip.getZ() + (int) Math.round(Math.sin(angle) * radius) + ((recruited % 2 == 0) ? 2 : -2);
            BlockPos rawTarget = new BlockPos(Math.max(PrideRockLandmark.CENTER_X + 74, tx), 68, tz);
            if (!level.isPositionEntityTicking(rawTarget)) continue;
            BlockPos finalSpot = resolveOpenPlainSpot(level, rawTarget);
            animal.addTag(CEREMONY_RECRUITED_TAG);
            ceremony.spectatorTargets.put(
                    animal, new Vec3(finalSpot.getX() + 0.5D, finalSpot.getY(), finalSpot.getZ() + 0.5D));
            recruited++;
        }
    }

    /** Finds open grass ground near target, dodging tree trunks, canopies, water, and cliff boulders. */
    private static BlockPos resolveOpenPlainSpot(@NotNull ServerLevel level, @NotNull BlockPos target) {
        return resolveOpenPlainSpot(level, target, PrideRockLandmark.CENTER_X + 66);
    }

    private static BlockPos resolveOpenPlainSpot(@NotNull ServerLevel level, @NotNull BlockPos target, int minX) {
        int baseX = target.getX();
        int baseZ = target.getZ();
        int maxY = baseX < PrideRockLandmark.CENTER_X + 74 ? 71 : 86;
        int gy = CeremonyArrival.findPlainGroundY(level, baseX, baseZ);
        if (gy <= maxY && CeremonyArrival.hasClearHeadroom(level, baseX, gy, baseZ)) {
            return new BlockPos(baseX, gy, baseZ);
        }
        for (int r = 1; r <= 5; r++) {
            for (int dx = -r; dx <= r; dx++) {
                for (int dz = -r; dz <= r; dz++) {
                    if (Math.abs(dx) != r && Math.abs(dz) != r) continue;
                    int nx = baseX + dx;
                    int nz = baseZ + dz;
                    if (nx < minX) continue;
                    if (!level.isPositionEntityTicking(new BlockPos(nx, 68, nz))) continue;
                    int ny = CeremonyArrival.findPlainGroundY(level, nx, nz);
                    if (ny <= maxY && CeremonyArrival.hasClearHeadroom(level, nx, ny, nz)) {
                        return new BlockPos(nx, ny, nz);
                    }
                }
            }
        }
        return new BlockPos(baseX, gy, baseZ);
    }

    /**
     * Picks a far savannah starting point along the outward radial vector from Pride Rock so herds
     * visibly march in from across the plain, stepping inward only if outer chunks are not ticking.
     */
    private static BlockPos chooseFarStartPos(@NotNull ServerLevel level, @NotNull BlockPos finalSpot, int index) {
        int minStartX = PrideRockLandmark.CENTER_X + 77;
        double dx = Math.max(10.0D, finalSpot.getX() - (PrideRockLandmark.CENTER_X + 51));
        double dz = finalSpot.getZ();
        double len = Math.hypot(dx, dz);
        double dirX = dx / len;
        double dirZ = dz / len;
        // Stagger approach distance (28..56 blocks outward) so herds arrive in natural waves.
        int desiredOutward = 28 + (index % 5) * 7;
        for (int outward = desiredOutward; outward >= 0; outward -= 4) {
            int sx = Math.max(minStartX, finalSpot.getX() + (int) Math.round(dirX * outward));
            int sz = finalSpot.getZ() + (int) Math.round(dirZ * outward);
            BlockPos candidate = new BlockPos(sx, 68, sz);
            if (level.isPositionEntityTicking(candidate)) {
                return resolveOpenPlainSpot(level, candidate, minStartX);
            }
        }
        BlockPos clamped = new BlockPos(Math.max(minStartX, finalSpot.getX()), 68, finalSpot.getZ());
        if (level.isPositionEntityTicking(clamped)) {
            return resolveOpenPlainSpot(level, clamped, minStartX);
        }
        return finalSpot;
    }

    private static void tickActiveCeremony(@NotNull ServerLevel level) {
        ActiveCeremony c = activeCeremony;
        if (c == null) return;

        boolean ready = true;
        for (CeremonyArrival arrival : c.arrivals.values()) ready &= arrival.tick();
        if (c.tick < 0) {
            if (c.approachTicks > 0 && c.approachTicks % 26 == 0) {
                playMigrationChorus(level, c);
            }
            if (c.presenter != null && c.presenter.isAlive()) {
                ready &= walkRoute(c.presenter, true, c.mark);
                // Only the final straight is timed. Turns and pauses on the stairs can vary.
                if (c.simbaUuid != null && !c.scoreStarted) {
                    double remaining = PrideRockLandmark.RAFIKI_ROUTE_LENGTH
                            - PrideRockLandmark.rafikiProgress(c.presenter.position());
                    int lead = RafikiEntity.SCORE_LEAD_TICKS - RafikiEntity.CUB_OVERHEAD_TICK;
                    if (remaining <= lead * RAFIKI_WALK_STEP + 1.0E-6) {
                        c.scoreStarted = true;
                        cueCeremonyMusic(level, c.tip, true);
                    }
                }
            }
            if (!ready) {
                // If terrain or another mod prevents arrival, release everyone in place.
                if (++c.approachTicks > 1800) {
                    if (c.scoreStarted) cueCeremonyMusic(level, c.tip, false);
                    releaseCeremonySimba(level);
                    clearSpectators(level);
                    activeCeremony = null;
                }
                return;
            }
            c.tick = 0;
        }
        int t = c.tick;
        BlockPos tip = c.tip;

        // During Simba Presentation, smoothly lift Simba above Rafiki's raised hands at the cliff edge
        if (c.simbaUuid != null) {
            tickCeremonySimbaLift(level, c, t);
        }

        // Delicate vertical shaft of morning sunlight descending from above onto Rafiki & Simba
        if (t >= 10 && t <= (c.simbaUuid == null ? 145 : RafikiEntity.CUB_LANDING_TICK - 3) && t % 4 == 0) {
            spawnVerticalSunbeam(level, tip, 2);
        }

        // Keep the staff gestures for ceremonies without a cub.
        if (t == 15) {
            if (c.simbaUuid == null && c.presenter != null) c.presenter.playCeremonyGesture("ceremony_lift");
            level.playSound(null, tip, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.NEUTRAL, 1.1F, 1.2F);
        }

        if (t == 25) {
            for (MufasaEntity mufasa : level.getEntitiesOfClass(
                    MufasaEntity.class, prideRockBox(), m -> m.isAlive() && m.isPrideRockKing())) {
                mufasa.playClip(MufasaMotion.Clip.NUZZLE);
            }
        }

        // First swell as Rafiki lifts Simba overhead.
        if (t == 35 && c.simbaUuid != null) {
            playCongregationCheers(level, c, false);
        }

        // Beat 2 (2.25s): The herd answers the presentation or crowning.
        if (t == 45) {
            if (c.simbaUuid == null && c.presenter != null) c.presenter.playCeremonyGesture("ceremony_reveal");
            playCongregationCheers(level, c, true);
        }

        // Mid-presentation celebration swell before Mufasa roars.
        if (t == 95 && c.simbaUuid != null) {
            playCongregationCheers(level, c, false);
        }

        // Give the elephants time to answer before the king roars.
        int roarTick = c.simbaUuid == null ? 70 : 130;
        if (t == roarTick) {
            playVictoryRoar(level);
            if (c.simbaPresentation) {
                ChatHelper.broadcastNpcMessage(
                        level,
                        "Mufasa",
                        "Look out over the kingdom, Simba. Everything the light touches will one day be yours.");
            } else {
                ChatHelper.broadcastNpcMessage(
                        level,
                        "Mufasa",
                        "The sun rises on a safer kingdom because of you. Take the King's Horn — sound it whenever hyenas threaten the light, and the Pride will answer.");
            }
        }

        // Reverent ceremonial bow right after Mufasa's roar, then lift heads to cheer again.
        if (t == roarTick + 10) {
            c.bowing = true;
        } else if (t == roarTick + (c.simbaUuid == null ? 40 : 65)) {
            c.bowing = false;
            playCongregationCheers(level, c, false);
        }

        // A grand second cheer near the end of the hold.
        if (t == (c.simbaUuid == null ? 115 : RafikiEntity.CUB_LOWER_TICK - 40)) {
            playCongregationCheers(level, c, true);
            level.playSound(null, tip, SoundEvents.UI_TOAST_CHALLENGE_COMPLETE, SoundSource.PLAYERS, 0.9F, 1.0F);
        }

        // The cub is safely down before the presenter steps aside. Keep the crowd until departure!
        if (t == c.farewellTick) {
            releaseCeremonySimba(level);
            ChatHelper.broadcastNpcMessage(level, "Rafiki", "Asante sana! De Circle of Life turns on! Hahaha!");
            playCongregationCheers(level, c, false);
        }

        c.tick++;
        if (c.tick >= c.greetingTick() && !continueGreeting(c, ready)) {
            c.stopWatching();
            releaseCeremonySimba(level);
            activeCeremony = null;
            beginDepartures(level, c);
        }
    }

    private static void beginDepartures(ServerLevel level, ActiveCeremony ceremony) {
        departureDeadline = level.getGameTime() + 20 * 45;
        for (Mob actor : ceremony.arrivals.keySet()) {
            if (!actor.isAlive()) continue;
            BlockPos destination;
            if (actor instanceof MufasaEntity king) {
                king.returnToTerrace();
                destination = PrideRockLandmark.NORTH_TERRACE;
            } else if (actor instanceof SarabiEntity) {
                destination = PrideRockLandmark.SOUTH_TERRACE;
            } else if (actor instanceof SimbaEntity cub && ceremony.queen != null) {
                cub.followMotherAfterCeremony(ceremony.queen);
                continue;
            } else continue;
            departures.put(actor, new CeremonyArrival(actor, Vec3.atBottomCenterOf(destination), 90, 0));
        }

        // Release all downstairs animals (recruited wild herds and ceremony visitors) back to their regular AI!
        for (Mob spectator : ceremony.spectatorTargets.keySet()) {
            if (!spectator.isAlive()) continue;
            releaseSpectatorToRegularAi(level, spectator);
        }
    }

    private static void releaseSpectatorToRegularAi(@NotNull ServerLevel level, @NotNull Mob spectator) {
        spectator.setSprinting(false);
        spectator.setXRot(0.0F);
        spectator.getNavigation().stop();
        if (spectator instanceof FlamingoEntity flamingo) {
            flamingo.setStanding(false);
        }
        spectator.removeTag(CEREMONY_RECRUITED_TAG);
        // Let the animal's own regular AI stroll naturally back into the savannah.
        double angle = (level.random.nextDouble() - 0.5D) * Math.PI * 0.9D;
        double dist = 12.0D + level.random.nextDouble() * 18.0D;
        int wx = Mth.floor(spectator.getX() + Math.cos(angle) * dist);
        int wz = Mth.floor(spectator.getZ() + Math.sin(angle) * dist);
        int wy = CeremonyArrival.findPlainGroundY(level, wx, wz);
        spectator.getNavigation().moveTo(wx + 0.5D, wy, wz + 0.5D, 1.0D);
    }

    private static void tickDepartures(ServerLevel level) {
        if (level.getGameTime() >= departureDeadline) {
            departures.clear();
            return;
        }
        departures.entrySet().removeIf(entry -> {
            Mob actor = entry.getKey();
            if (!actor.isAlive()
                    || actor.level() != level
                    || actor.getTarget() != null
                    || actor.hurtTime > 0
                    || actor.isPassenger()
                    || actor.isLeashed()) {
                return true;
            }
            if (actor instanceof SimbaEntity cub && cub.isOrderedToSit()) return true;
            return entry.getValue().tick();
        });
    }

    /** Wait for the actual presenter to vacate the path before turning the cub toward Sarabi. */
    private static boolean continueGreeting(ActiveCeremony c, boolean ready) {
        SarabiEntity queen = c.queen;
        SimbaEntity cub = c.landedCub;
        if (queen == null
                || cub == null
                || !queen.isAlive()
                || queen.ceremonyCub() != cub
                || c.tick > c.greetingTick() + 160
                || cub.distanceToSqr(c.mark) > 4) return false;

        if (!c.walkingToCub) {
            if (c.presenter != null && c.presenter.isAlive() && c.presenter.getX() > c.mark.x - 2.6) return true;
            Vec3 towardMother =
                    queen.position().subtract(cub.position()).multiply(1, 0, 1).normalize();
            // Leave room for the cub's forehead and the forward lean in the nuzzle clip.
            Vec3 contact = cub.position().add(towardMother.scale(1.67 + 0.30 * cub.cubRenderScale()));
            float yaw = yawToward(contact.x, contact.z, cub.getX(), cub.getZ());
            c.arrivals.put(queen, new CeremonyArrival(queen, contact, yaw - 9, 0));
            c.arrivals.put(cub, new CeremonyArrival(cub, cub.position(), yaw + 180, 0));
            c.walkingToCub = true;
            return true;
        }
        if (c.nuzzleStart < 0) {
            if (!ready) return true;
            c.nuzzleStart = c.tick;
            queen.playClip(SarabiMotion.Clip.NUZZLE);
        }
        return c.tick - c.nuzzleStart < SarabiMotion.Clip.NUZZLE.ticks;
    }

    private static void tickCeremonySimbaLift(@NotNull ServerLevel level, @NotNull ActiveCeremony c, int t) {
        RafikiEntity rafiki = c.presenter;
        if (rafiki == null || c.simbaUuid == null) return;
        // Let the final movement packet settle while the hands withdraw, so the cub
        // never interpolates back up through the forearms after touching down.
        if (!rafiki.isAlive()) {
            releaseCeremonySimba(level);
            return;
        }
        if (!(level.getEntity(c.simbaUuid) instanceof SimbaEntity simba) || !simba.isAlive() || !simba.isBaby()) {
            releaseCeremonySimba(level);
            return;
        }

        if (t == RafikiEntity.CUB_LANDING_TICK + 7) {
            // Keep both feet on the landing and pause follow-owner AI until the greeting ends.
            if (c.queen != null && c.queen.isAlive()) {
                c.landedCub = simba;
                c.stage(simba, simba.position());
            }
            releaseCeremonySimba(level);
            return;
        }
        if (t == 0) {
            c.arrivals.remove(simba);
            if (c.queen != null) c.queen.watchCeremonyCub(simba);
            simba.setPresenter(rafiki, false);
            rafiki.beginCubPresentation();
        } else if (t == RafikiEntity.CUB_LIFT_START_TICK) {
            simba.setPresenter(rafiki, true);
        } else if (t == RafikiEntity.CUB_LANDING_TICK + 1) {
            simba.setPresenter(rafiki, false);
        }
        simba.setDeltaMovement(Vec3.ZERO);
        simba.getNavigation().stop();
        Vec3 target = rafiki.cubPosition(t, simba.cubRenderScale());
        simba.setPos(target);
        simba.setYRot(-90.0F);
        simba.setYHeadRot(-90.0F);
        simba.yBodyRot = -90.0F;
        simba.fallDistance = 0;
    }

    private static void cueCeremonyMusic(ServerLevel level, BlockPos tip, boolean play) {
        // Stop only this track, including a dimension entrance or an earlier presentation.
        var music = ModSoundEvents.MUSIC_CIRCLE_OF_LIFE.get();
        var stop = new ClientboundStopSoundPacket(music.getLocation(), SoundSource.MUSIC);
        for (ServerPlayer viewer : level.players()) {
            if (!tip.closerToCenterThan(viewer.position(), PrideRockLandmark.COURT_ACTIVATION_RADIUS)) continue;
            viewer.connection.send(stop);
            if (play) viewer.playNotifySound(music, SoundSource.MUSIC, 1.0F, 1.0F);
        }
    }

    private static void releaseCeremonySimba(@NotNull ServerLevel level) {
        ActiveCeremony c = activeCeremony;
        if (c == null || c.simbaUuid == null || c.presenter == null) return;
        if (c.tick <= RafikiEntity.CUB_LANDING_TICK) c.presenter.cancelCubPresentation();
        UUID cubId = c.simbaUuid;
        c.simbaUuid = null;
        if (level.getEntity(cubId) instanceof SimbaEntity simba && simba.isAlive()) {
            simba.setPresenter(null, false);
            simba.setDeltaMovement(Vec3.ZERO);
            simba.fallDistance = 0.0F;
        }
    }

    private static Vec3 rafikiMark(ServerLevel level, BlockPos pos) {
        return new Vec3(pos.getX() + 0.35D, safePromontoryY(level, pos), pos.getZ() + 0.5D);
    }

    @Nullable
    public static RafikiEntity ensureCeremonyHost(@NotNull ServerLevel level) {
        if (!level.isPositionEntityTicking(RAFIKI_WAITING_POS)) return null;
        for (RafikiEntity host : level.getEntitiesOfClass(
                RafikiEntity.class, prideRockBox(), r -> r.isAlive() && r.isCeremonyVisitor())) {
            return host;
        }
        RafikiEntity host = EntityTypes.RAFIKI.get().create(level);
        if (host == null) return null;
        host.moveTo(RAFIKI_HOME.x, RAFIKI_HOME.y, RAFIKI_HOME.z, -90.0F, 0.0F);
        host.setYHeadRot(-90.0F);
        host.yBodyRot = -90.0F;
        host.addTag(CEREMONY_RAFIKI_TAG);
        host.setNoAi(true);
        host.setNoGravity(true);
        host.setPersistenceRequired();
        return level.addFreshEntity(host) ? host : null;
    }

    /** Also bring a saved host home after an interrupted ceremony or a server restart. */
    public static void returnCeremonyHost(@NotNull ServerLevel level, @NotNull RafikiEntity host) {
        ActiveCeremony c = activeCeremony;
        if (c != null && c.presenter == host && c.tick < c.farewellTick) {
            // After withdrawing his hands, look down at Simba before stepping away.
            if (c.landedCub != null && c.tick >= RafikiEntity.CUB_LANDING_TICK + 12) {
                if (host.presentationTick(0) >= 0) host.cancelCubPresentation();
                float progress = (c.tick - RafikiEntity.CUB_LANDING_TICK - 12) / 45.0F;
                host.setXRot(24.0F * Mth.sin(progress * Mth.PI));
            }
            return;
        }
        if (host.presentationTick(0) >= 0) host.cancelCubPresentation();
        host.setXRot(0);
        if (c != null
                && c.presenter == host
                && c.landedCub != null
                && c.queen != null
                && c.queen.isAlive()
                && host.getX() <= c.mark.x - 3.15) {
            // Make room for Sarabi, then watch the nuzzle until she releases the cub.
            host.setCeremonyWalking(false);
            host.faceCeremonyDirection(yawToward(host.getX(), host.getZ(), c.landedCub.getX(), c.landedCub.getZ()));
            return;
        }
        // Retire only the temporary visitor. A player following him down the stairs must not
        // keep him alive or trigger a replacement until the next ceremony.
        if (host.position().distanceToSqr(RAFIKI_HOME) < 1.0E-6D || walkRoute(host, false, RAFIKI_HOME)) {
            level.sendParticles(
                    ParticleTypes.POOF, host.getX(), host.getY() + 0.8, host.getZ(), 16, 0.25, 0.45, 0.25, 0.02);
            host.discard();
        }
    }

    /** Follow the same route in either direction, turning in place at the terrace and den. */
    private static boolean walkRoute(RafikiEntity host, boolean ascending, Vec3 target) {
        double progress = PrideRockLandmark.rafikiProgress(host.position());
        double goal = ascending ? PrideRockLandmark.RAFIKI_ROUTE_LENGTH : 0;
        boolean arriving = Math.abs(goal - progress) <= RAFIKI_WALK_STEP + 1.0E-6D;
        Vec3 next = arriving
                ? target
                : PrideRockLandmark.rafikiRoute(progress + (ascending ? RAFIKI_WALK_STEP : -RAFIKI_WALK_STEP));
        double dx = next.x - host.getX();
        double dz = next.z - host.getZ();
        float yaw = Math.abs(dz) > Math.abs(dx) ? (ascending ? 180.0F : 0.0F) : (ascending ? -90.0F : 90.0F);
        boolean facing = host.faceCeremonyDirection(yaw);
        host.setCeremonyWalking(facing && !arriving);
        if (!facing) return false;
        host.setPos(next);
        return arriving;
    }

    /** Emits staggered savannah calls as herds march in from across the plain. */
    private static void playMigrationChorus(@NotNull ServerLevel level, @NotNull ActiveCeremony ceremony) {
        List<Mob> callers = new ArrayList<>();
        for (Mob mob : ceremony.spectatorTargets.keySet()) {
            if (mob.isAlive()) callers.add(mob);
        }
        if (callers.isEmpty()) return;
        int voices = Math.min(2, callers.size());
        for (int i = 0; i < voices; i++) {
            Mob caller = callers.get(level.random.nextInt(callers.size()));
            if (caller instanceof ElephantEntity elephant) {
                if (level.random.nextInt(3) == 0) {
                    elephant.raiseTrunk();
                    playPlainSound(level, elephant, ModSoundEvents.ELEPHANT_TRUMPET.get(), 4.0F, 0.9F, 0.22F);
                } else {
                    playPlainSound(level, elephant, ModSoundEvents.ELEPHANT_AMBIENT.get(), 3.8F, 0.9F, 0.2F);
                }
            } else {
                playSpectatorVoice(level, caller, false);
            }
        }
    }

    private static void playCongregationCheers(
            @NotNull ServerLevel level, @NotNull ActiveCeremony ceremony, boolean fullChorus) {
        int elephantsVoiced = 0;
        int zebrasVoiced = 0;
        int rhinosVoiced = 0;
        int flamingosVoiced = 0;
        int birdsVoiced = 0;

        for (Map.Entry<Mob, Vec3> entry : ceremony.spectatorTargets.entrySet()) {
            Mob mob = entry.getKey();
            if (!mob.isAlive()) continue;
            Vec3 mark = entry.getValue();
            double dx = mark.x - mob.getX();
            double dz = mark.z - mob.getZ();
            boolean settled = dx * dx + dz * dz <= 4.5D * 4.5D;
            boolean animateThis = fullChorus || level.random.nextInt(3) != 0;

            if (mob instanceof ElephantEntity elephant) {
                if (animateThis) elephant.raiseTrunk();
                if (elephantsVoiced < (fullChorus ? 3 : 2)) {
                    playPlainSound(level, elephant, ModSoundEvents.ELEPHANT_TRUMPET.get(), 4.5F, 0.88F, 0.26F);
                    elephantsVoiced++;
                }
            } else if (mob instanceof OstrichEntity ostrich) {
                if (animateThis) {
                    ostrich.flapWings();
                    if (settled) ceremony.pendingHops.add(ostrich);
                }
                if (birdsVoiced < (fullChorus ? 2 : 1)) {
                    playPlainSound(level, ostrich, ModSoundEvents.RAFIKI_BIRD_AMBIENT.get(), 3.6F, 0.85F, 0.2F);
                    birdsVoiced++;
                }
            } else if (mob instanceof RhinoEntity rhino) {
                if (animateThis) rhino.playCeremonyCheer();
                if (rhinosVoiced < (fullChorus ? 2 : 1)) {
                    playPlainSound(level, rhino, ModSoundEvents.RHINO_AMBIENT.get(), 4.0F, 0.92F, 0.18F);
                    rhinosVoiced++;
                }
            } else if (mob instanceof HippoEntity hippo) {
                if (animateThis) hippo.playCeremonyCheer();
                if (rhinosVoiced < 2) {
                    playPlainSound(level, hippo, ModSoundEvents.ELEPHANT_AMBIENT.get(), 3.8F, 0.72F, 0.12F);
                    rhinosVoiced++;
                }
            } else if (mob instanceof FlamingoEntity flamingo) {
                if (animateThis && settled) flamingo.setStanding(true);
                if (flamingosVoiced < (fullChorus ? 2 : 1)) {
                    playPlainSound(level, flamingo, ModSoundEvents.FLAMINGO_AMBIENT.get(), 3.8F, 0.95F, 0.2F);
                    flamingosVoiced++;
                }
            } else if (mob instanceof ZebraEntity zebra) {
                if (animateThis && settled) ceremony.pendingHops.add(zebra);
                if (zebrasVoiced < (fullChorus ? 2 : 1)) {
                    playPlainSound(level, zebra, ModSoundEvents.ZEBRA_AMBIENT.get(), 4.0F, 0.92F, 0.22F);
                    zebrasVoiced++;
                }
            } else if (mob instanceof DikDikEntity dikDik) {
                if (animateThis) {
                    dikDik.playCeremonyCheer();
                    if (settled) ceremony.pendingHops.add(dikDik);
                }
            } else if (mob instanceof WarthogEntity
                    || mob instanceof GemsbokEntity
                    || mob instanceof WildebeestEntity
                    || mob instanceof MeerkatEntity) {
                if (animateThis && settled && level.random.nextBoolean()) {
                    ceremony.pendingHops.add(mob);
                }
            }
        }

        // Ensure elephants and Zazu always ring clearly even if spectators are still mid-approach.
        if (elephantsVoiced == 0) {
            BlockPos plain = PrideRockLandmark.CEREMONY_SPECTATOR_SPOTS.get(0);
            level.playSound(null, plain, ModSoundEvents.ELEPHANT_TRUMPET.get(), SoundSource.NEUTRAL, 4.2F, 0.96F);
        }
        level.playSound(
                null,
                PrideRockLandmark.PROMONTORY_PERCH,
                ModSoundEvents.ZAZU_TALK.get(),
                SoundSource.NEUTRAL,
                1.6F,
                1.0F);
    }

    private static void playSpectatorVoice(@NotNull ServerLevel level, @NotNull Mob mob, boolean loud) {
        float vol = loud ? 4.2F : 3.6F;
        if (mob instanceof ZebraEntity) {
            playPlainSound(level, mob, ModSoundEvents.ZEBRA_AMBIENT.get(), vol, 0.92F, 0.22F);
        } else if (mob instanceof RhinoEntity) {
            playPlainSound(level, mob, ModSoundEvents.RHINO_AMBIENT.get(), vol, 0.9F, 0.18F);
        } else if (mob instanceof FlamingoEntity) {
            playPlainSound(level, mob, ModSoundEvents.FLAMINGO_AMBIENT.get(), vol, 0.95F, 0.2F);
        } else if (mob instanceof OstrichEntity) {
            playPlainSound(level, mob, ModSoundEvents.RAFIKI_BIRD_AMBIENT.get(), vol, 0.85F, 0.2F);
        } else if (mob instanceof HippoEntity) {
            playPlainSound(level, mob, ModSoundEvents.ELEPHANT_AMBIENT.get(), vol, 0.72F, 0.12F);
        } else if (mob instanceof ElephantEntity) {
            playPlainSound(level, mob, ModSoundEvents.ELEPHANT_AMBIENT.get(), vol, 0.9F, 0.2F);
        } else {
            playPlainSound(level, mob, ModSoundEvents.ZEBRA_AMBIENT.get(), vol, 0.95F, 0.2F);
        }
    }

    private static void playPlainSound(
            @NotNull ServerLevel level,
            @NotNull Mob source,
            @NotNull SoundEvent sound,
            float volume,
            float basePitch,
            float pitchSpread) {
        float pitch = basePitch + level.random.nextFloat() * pitchSpread;
        if (source.isBaby()) pitch = Math.min(1.8F, pitch * 1.35F);
        level.playSound(null, source.blockPosition(), sound, SoundSource.NEUTRAL, volume, pitch);
    }

    private static void clearSpectators(ServerLevel level) {
        AABB search = prideRockBox().inflate(90.0D);
        for (Mob mob :
                level.getEntitiesOfClass(Mob.class, search, m -> m.getTags().contains(CEREMONY_SPECTATOR_TAG))) {
            mob.discard();
        }
        for (Mob mob :
                level.getEntitiesOfClass(Mob.class, search, m -> m.getTags().contains(CEREMONY_RECRUITED_TAG))) {
            mob.setSprinting(false);
            mob.removeTag(CEREMONY_RECRUITED_TAG);
        }
    }

    /** Explicit teardown only. Normal ceremonies walk the visitor back to the stairs. */
    public static void discardOrphanCeremonyEntities(@NotNull ServerLevel level) {
        if (activeCeremony != null && activeCeremony.scoreStarted) cueCeremonyMusic(level, activeCeremony.tip, false);
        releaseCeremonySimba(level);
        departures.clear();
        if (activeCeremony != null) activeCeremony.stopWatching();
        activeCeremony = null;
        clearSpectators(level);
        level.getEntitiesOfClass(RafikiEntity.class, prideRockBox(), RafikiEntity::isCeremonyVisitor)
                .forEach(Entity::discard);
    }

    /** Plays Mufasa's triumphant roar animation and sound at Pride Rock. */
    public static void playVictoryRoar(@NotNull ServerLevel level) {
        level.playSound(
                null,
                PrideRockLandmark.PROMONTORY_OVERLOOK,
                ModSoundEvents.LION_ROAR.get(),
                SoundSource.NEUTRAL,
                3.5F,
                0.85F);
        for (MufasaEntity mufasa :
                level.getEntitiesOfClass(MufasaEntity.class, prideRockBox(), MufasaEntity::isAlive)) {
            mufasa.performCeremonialRoar();
        }
    }

    /** Once each morning, emits a distant roar from Pride Rock so nearby explorers feel drawn to the kopje. */
    private static void tickDistantDawnRoar(@NotNull ServerLevel prideLands, @NotNull WorldData worldData) {
        long dayTime = prideLands.getDayTime();
        long timeOfDay = Math.floorMod(dayTime, 24000L);
        if (timeOfDay > 400L) {
            return;
        }
        long day = PrideRockLandmark.dayNumber(dayTime);
        if (worldData.getLastDawnRoarDay() == day) {
            return;
        }

        boolean anyExplorer = false;
        for (ServerPlayer player : prideLands.players()) {
            double distSq = player.blockPosition().distSqr(PrideRockLandmark.PROMONTORY_OVERLOOK);
            if (distSq >= DAWN_ROAR_MIN_RANGE * DAWN_ROAR_MIN_RANGE
                    && distSq <= DAWN_ROAR_MAX_RANGE * DAWN_ROAR_MAX_RANGE) {
                anyExplorer = true;
                break;
            }
        }
        if (!anyExplorer) {
            return;
        }

        worldData.setLastDawnRoarDay(day);
        prideLands.playSound(
                null,
                PrideRockLandmark.PROMONTORY_OVERLOOK,
                ModSoundEvents.LION_ROAR.get(),
                SoundSource.NEUTRAL,
                16.0F,
                0.82F);
        if (isPrideRockLoaded(prideLands)) {
            for (MufasaEntity mufasa :
                    prideLands.getEntitiesOfClass(MufasaEntity.class, prideRockBox(), MufasaEntity::isAlive)) {
                mufasa.performCeremonialRoar();
            }
        }
    }

    /** Emits a delicate vertical shaft of sunlight descending from above onto the promontory tip. */
    private static void spawnVerticalSunbeam(@NotNull ServerLevel level, @NotNull BlockPos center, int count) {
        double cx = center.getX() + 0.8D;
        double cz = center.getZ() + 0.5D;
        for (int i = 0; i < count; i++) {
            double angle = level.random.nextDouble() * Math.PI * 2.0D;
            double r = level.random.nextDouble() * 0.65D;
            double y = center.getY() + 2.6D + level.random.nextDouble() * 11.5D;
            level.sendParticles(
                    ParticleTypes.END_ROD,
                    cx + Math.cos(angle) * r,
                    y,
                    cz + Math.sin(angle) * r,
                    1,
                    0.0D,
                    -0.015D,
                    0.0D,
                    0.004D);
        }
    }

    private static double safePromontoryY(@NotNull ServerLevel level, @NotNull BlockPos pos) {
        int maxY = pos.getY();
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                int h = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, pos.getX() + dx, pos.getZ() + dz);
                if (h > maxY && h <= pos.getY() + 2) {
                    maxY = h;
                }
            }
        }
        return maxY;
    }

    private static void spawnHorizonRing(
            @NotNull ServerLevel level, double cx, double cy, double cz, double radius, int points) {
        for (int i = 0; i < points; i++) {
            double angle = (Math.PI * 2.0D * i) / points;
            double dx = Math.cos(angle);
            double dz = Math.sin(angle);
            level.sendParticles(
                    ParticleTypes.END_ROD,
                    cx + dx * radius,
                    cy,
                    cz + dz * radius,
                    1,
                    dx * 0.16D,
                    0.03D,
                    dz * 0.16D,
                    0.06D);
        }
    }

    // ── Geometry & query helpers ────────────────────────────────────────────

    private static float yawToward(double fromX, double fromZ, double toX, double toZ) {
        return (float) (Mth.atan2(toZ - fromZ, toX - fromX) * Mth.RAD_TO_DEG) - 90.0F;
    }

    private static List<Monster> getActiveTaggedMonsters(@NotNull ServerLevel level, @NotNull String tag) {
        return level.getEntitiesOfClass(
                Monster.class, prideRockBox(), m -> m.isAlive() && m.getTags().contains(tag));
    }

    private static void syncBossBarPlayers(
            @NotNull ServerLevel prideLands, @NotNull ServerBossEvent bar, @NotNull BlockPos anchor, double range) {
        Set<ServerPlayer> current = Set.copyOf(bar.getPlayers());
        double rangeSq = range * range;
        for (ServerPlayer player : prideLands.players()) {
            boolean inRange = player.blockPosition().distSqr(anchor) <= rangeSq;
            if (inRange && !current.contains(player)) {
                bar.addPlayer(player);
            } else if (!inRange && current.contains(player)) {
                bar.removePlayer(player);
            }
        }
        for (ServerPlayer tracked : current) {
            if (tracked.serverLevel() != prideLands || !tracked.isAlive()) {
                bar.removePlayer(tracked);
            }
        }
    }

    private static boolean isPrideRockLoaded(@NotNull ServerLevel prideLands) {
        return prideLands.isPositionEntityTicking(PrideRockLandmark.ROYAL_SHELF)
                && prideLands.isPositionEntityTicking(PrideRockLandmark.DEN_HEART)
                && prideLands.isPositionEntityTicking(PrideRockLandmark.DEN_MOUTH)
                && prideLands.isPositionEntityTicking(PrideRockLandmark.PROMONTORY_PERCH)
                && prideLands.isPositionEntityTicking(PrideRockLandmark.PROMONTORY_OVERLOOK);
    }

    private static AABB prideRockBox() {
        return new AABB(PrideRockLandmark.DEN_HEART).inflate(PrideRockLandmark.COURT_ACTIVATION_RADIUS);
    }

    private static boolean hasPlayerNearPrideRock(@NotNull ServerLevel level, double radius) {
        return findNearestPlayerTo(level, PrideRockLandmark.DEN_MOUTH, radius) != null;
    }

    @Nullable
    private static ServerPlayer findNearestPlayerTo(
            @NotNull ServerLevel level, @NotNull BlockPos anchor, double radius) {
        double bestDistSq = radius * radius;
        ServerPlayer nearest = null;
        for (ServerPlayer player : level.players()) {
            double distSq = player.blockPosition().distSqr(anchor);
            if (distSq <= bestDistSq) {
                bestDistSq = distSq;
                nearest = player;
            }
        }
        return nearest;
    }
}
