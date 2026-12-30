package io.github.ron1196.circleofcraft.quest.questline;

import static io.github.ron1196.circleofcraft.quest.questline.PrideRockQuestline.Stage.*;
import static io.github.ron1196.circleofcraft.quest.stage.QuestObjective.ItemRequirement;
import static io.github.ron1196.circleofcraft.quest.stage.QuestObjective.Source;
import static io.github.ron1196.circleofcraft.quest.stage.QuestTrigger.*;

import io.github.ron1196.circleofcraft.data.WorldData;
import io.github.ron1196.circleofcraft.quest.actions.PrideRockQuestActions;
import io.github.ron1196.circleofcraft.quest.stage.ClaimableReward;
import io.github.ron1196.circleofcraft.quest.stage.QuestObjective;
import io.github.ron1196.circleofcraft.quest.stage.StageId;
import io.github.ron1196.circleofcraft.registry.ModItems;
import io.github.ron1196.circleofcraft.util.ChatHelper;
import java.util.List;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;

/**
 * The Pride Rock questline ("The King's Watch") — an 11-chapter Pride Lands epic linking Pride
 * Rock, its western foothills, Rafiki's ancestral blessing, the shadowy Elephant Graveyard, a
 * two-wave retaliation siege, a royal pride feast, and the grand dawn ceremony with Rafiki,
 * Mufasa, Zazu, and the gathered herds of the Pride Lands.
 */
public final class PrideRockQuestline {

    public static final String QUEST_ID = "pride_rock";

    public enum Stage implements StageId {
        MEET_MUFASA,
        SUNRISE_LESSON,
        MORNING_WATCH,
        CLEAR_FOOTHILL_SCOUTS,
        REPORT_TO_MUFASA,
        SEEK_RAFIKIS_BLESSING,
        ENTER_GRAVEYARD,
        DEFEAT_HYENA_TRIO,
        DEFEND_PRIDE_ROCK,
        PREPARE_ROYAL_FEAST,
        DAWN_CEREMONY,
        COMPLETE
    }

    private PrideRockQuestline() {}

    public static Questline build() {
        return Questline.builder(QUEST_ID)
                .displayName("The King's Watch")
                .icon(() -> new ItemStack(ModItems.KINGS_HORN.get()))
                .stage(MEET_MUFASA, new QuestObjective("Climb Pride Rock and speak with Mufasa"))
                .stage(SUNRISE_LESSON, new QuestObjective("Stand at the cliff tip with Mufasa at sunrise"))
                .stage(MORNING_WATCH, new QuestObjective("Take Zazu's Morning Report at sunrise"))
                .stage(CLEAR_FOOTHILL_SCOUTS, new QuestObjective("Drive hyena scouts from Pride Rock's foothills"))
                .stage(REPORT_TO_MUFASA, new QuestObjective("Report back to Mufasa atop Pride Rock"))
                .stage(SEEK_RAFIKIS_BLESSING, new QuestObjective("Receive Rafiki's ancestral blessing at his tree"))
                .stage(ENTER_GRAVEYARD, new QuestObjective("Cross into the shadowy Elephant Graveyard"))
                .stage(DEFEAT_HYENA_TRIO, new QuestObjective("Defeat Shenzi, Banzai, and Ed in the Graveyard"))
                .stage(DEFEND_PRIDE_ROCK, new QuestObjective("Repel the two-wave hyena siege on Pride Rock"))
                .stage(
                        PREPARE_ROYAL_FEAST,
                        new QuestObjective(
                                "Bring Mufasa 4 Cooked Zebra Chops for the Pride",
                                List.of(new ItemRequirement(ModItems.ZEBRA_COOKED, 4, Source.INVENTORY))))
                .stage(DAWN_CEREMONY, new QuestObjective("Join Mufasa and Rafiki at the tip at sunrise"))
                .stage(COMPLETE, new QuestObjective("Quest complete"))
                .claimableReward(SEEK_RAFIKIS_BLESSING, new ClaimableReward(ModItems.ANCESTORS_SIGHT, 1))
                .claimableReward(DAWN_CEREMONY, new ClaimableReward(ModItems.KINGS_HORN, 1))
                .trigger(MEET_MUFASA, MUFASA_TALK)
                .trigger(SUNRISE_LESSON, PRIDE_ROCK_SUNRISE_LESSON)
                .trigger(MORNING_WATCH, PRIDE_ROCK_MORNING_REPORT)
                .trigger(CLEAR_FOOTHILL_SCOUTS, FOOTHILL_SCOUTS_CLEARED)
                .trigger(REPORT_TO_MUFASA, MUFASA_TALK)
                .trigger(SEEK_RAFIKIS_BLESSING, RAFIKI_BLESSING_RECEIVED)
                .trigger(ENTER_GRAVEYARD, ENTER_ELEPHANT_GRAVEYARD)
                .trigger(DEFEAT_HYENA_TRIO, HYENA_TRIO_DEFEATED)
                .trigger(DEFEND_PRIDE_ROCK, PRIDE_ROCK_RAID_CLEARED)
                .trigger(PREPARE_ROYAL_FEAST, MUFASA_TALK)
                .trigger(DAWN_CEREMONY, PRIDE_ROCK_DAWN_CEREMONY)
                .customTransition(SUNRISE_LESSON, PrideRockQuestline::onSunriseLesson)
                .customTransition(MORNING_WATCH, PrideRockQuestline::onMorningWatchDone)
                .customTransition(CLEAR_FOOTHILL_SCOUTS, PrideRockQuestline::onFoothillScoutsCleared)
                .customTransition(SEEK_RAFIKIS_BLESSING, PrideRockQuestline::onRafikiBlessing)
                .customTransition(ENTER_GRAVEYARD, PrideRockQuestline::onEnterGraveyard)
                .customTransition(DEFEAT_HYENA_TRIO, PrideRockQuestline::onTrioDefeated)
                .customTransition(DEFEND_PRIDE_ROCK, PrideRockQuestline::onRaidCleared)
                .customTransition(PREPARE_ROYAL_FEAST, PrideRockQuestline::onRoyalFeast)
                .customTransition(DAWN_CEREMONY, PrideRockQuestline::onDawnCeremony)
                .build();
    }

    private static void onSunriseLesson(ServerPlayer player, QuestlineManager manager) {
        ServerLevel level = player.serverLevel();
        PrideRockQuestActions.playSunriseLessonEffects(player);
        ChatHelper.sendNpcMessage(
                player,
                "Mufasa",
                "Look out across the plains, friend. Everything the light touches is our kingdom — yet beyond our borders lies a shadowy place, the Elephant Graveyard. Speak with Zazu here at sunrise for the Morning Report.");
    }

    private static void onMorningWatchDone(ServerPlayer player, QuestlineManager manager) {
        ServerLevel level = player.serverLevel();
        PrideRockQuestActions.ensureWorldState(level, Stage.CLEAR_FOOTHILL_SCOUTS);
    }

    private static void onFoothillScoutsCleared(ServerPlayer player, QuestlineManager manager) {
        ServerLevel level = player.serverLevel();
        PrideRockQuestActions.ensureWorldState(level, Stage.REPORT_TO_MUFASA);
        level.playSound(
                null, player.blockPosition(), SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 1.0F, 1.1F);
        ChatHelper.sendNpcMessage(
                player,
                "Zazu",
                "Splendid work! Those scouts retreated straight toward the Elephant Graveyard. Hurry back up to Mufasa — he needs to hear this at once!");
    }

    private static void onRafikiBlessing(ServerPlayer player, QuestlineManager manager) {
        PrideRockQuestActions.applyRafikiAncestralWard(player);
    }

    private static void onEnterGraveyard(ServerPlayer player, QuestlineManager manager) {
        ServerLevel level = player.serverLevel();
        WorldData.get(level).resetDefeatedHyenaTrioMask();
        level.playSound(
                null, player.blockPosition(), SoundEvents.AMBIENT_CAVE.value(), SoundSource.AMBIENT, 1.2F, 0.8F);
        ChatHelper.sendNpcMessage(
                player,
                "Zazu",
                "Good heavens, you actually crossed the border! Watch yourself — Shenzi, Banzai, and Ed guard the Giant Ribcage here!");
    }

    private static void onTrioDefeated(ServerPlayer player, QuestlineManager manager) {
        ServerLevel level = player.serverLevel();
        level.playSound(null, player.blockPosition(), SoundEvents.WOLF_HOWL, SoundSource.HOSTILE, 1.5F, 0.85F);
        ChatHelper.broadcastNpcMessage(
                level,
                "Zazu",
                "Sire! Shenzi, Banzai, and Ed are routed — but their entire pack is marching on Pride Rock in retaliation! Hurry back!");
    }

    private static void onRaidCleared(ServerPlayer player, QuestlineManager manager) {
        ServerLevel level = player.serverLevel();
        PrideRockQuestActions.ensureWorldState(level, Stage.PREPARE_ROYAL_FEAST);
        PrideRockQuestActions.playVictoryRoar(level);
        ChatHelper.broadcastNpcMessage(
                level,
                "Mufasa",
                "Both waves are broken! Well fought, protector of the Pride Lands. The pride is weary from battle — bring 4 Cooked Zebra Chops to me so we may feast together before dawn.");
    }

    private static void onRoyalFeast(ServerPlayer player, QuestlineManager manager) {
        PrideRockQuestActions.celebrateRoyalFeast(player.serverLevel());
        ChatHelper.sendNpcMessage(
                player,
                "Mufasa",
                "The pride feasts well tonight because of you! Rest inside our Royal Den if you wish, then meet Rafiki and me at the tip of Pride Rock at sunrise.");
    }

    private static void onDawnCeremony(ServerPlayer player, QuestlineManager manager) {
        PrideRockQuestActions.playDawnCeremonyEffects(player);
    }
}
