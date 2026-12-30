package io.github.ron1196.circleofcraft.quest;

import io.github.ron1196.circleofcraft.data.WorldData;
import io.github.ron1196.circleofcraft.event.CommonEvents;
import io.github.ron1196.circleofcraft.quest.questline.PrideRockQuestline;
import io.github.ron1196.circleofcraft.quest.questline.QuestlineManager;
import io.github.ron1196.circleofcraft.util.DirectionHelper;
import io.github.ron1196.circleofcraft.world.dimension.Dimensions;
import io.github.ron1196.circleofcraft.world.structure.ModStructurePiece;
import io.github.ron1196.circleofcraft.world.structure.StructureSearch;
import io.github.ron1196.circleofcraft.world.terrain.PrideRockLandmark;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Live scouting reports for Zazu's Morning Report and pure-Java formatting helpers for Pride Rock
 * quest progress (such as remaining hyena trio names).
 */
public final class ZazuScouting {

    private static final int GRAVEYARD_BIOME_SEARCH_RADIUS = 4800;
    private static final int GRAVEYARD_HORIZONTAL_STEP = 32;
    private static final int GRAVEYARD_VERTICAL_STEP = 64;

    private ZazuScouting() {}

    /**
     * Builds a live directional scouting line for Zazu's Morning Report in the Pride Lands.
     * Returns {@code null} outside the Pride Lands or if no landmarks can be located.
     */
    @Nullable
    public static String buildScoutingLine(
            @NotNull ServerLevel level, @NotNull ServerPlayer player, @NotNull QuestlineManager quests) {
        if (level.dimension() != Dimensions.PRIDE_LANDS_LEVEL) {
            return null;
        }

        BlockPos from = player.blockPosition();
        PrideRockQuestline.Stage stage = quests.getStage(PrideRockQuestline.QUEST_ID, PrideRockQuestline.Stage.class);

        if (stage == PrideRockQuestline.Stage.SUNRISE_LESSON) {
            return "Mufasa is waiting right out at the tip of Pride Rock to show you the kingdom this morning!";
        }

        if (stage == PrideRockQuestline.Stage.MORNING_WATCH
                || stage == PrideRockQuestline.Stage.CLEAR_FOOTHILL_SCOUTS) {
            return formatBearing(
                    "Trouble right beneath our noses! Hyena scouts have crept into Pride Rock's western foothills",
                    from,
                    PrideRockLandmark.FOOTHILLS_CAMP,
                    true);
        }

        if (stage == PrideRockQuestline.Stage.REPORT_TO_MUFASA) {
            return "Mufasa is waiting atop Pride Rock — report what you found in the foothills at once!";
        }

        if (stage == PrideRockQuestline.Stage.SEEK_RAFIKIS_BLESSING) {
            BlockPos tree = StructureSearch.findNearest(level, ModStructurePiece.RAFIKI_TREE_ID, from);
            if (tree != null) {
                return formatBearing(
                        "Before you brave the shadows, seek Rafiki's ancestral blessing at his great tree",
                        from,
                        tree,
                        false);
            }
            return "Old Rafiki is waiting at his great tree to bless you before you enter the Elephant Graveyard!";
        }

        if (stage == PrideRockQuestline.Stage.ENTER_GRAVEYARD || stage == PrideRockQuestline.Stage.DEFEAT_HYENA_TRIO) {
            BlockPos graveyard = findNearestGraveyard(level, from);
            if (graveyard != null) {
                return formatGraveyardWarning(from, graveyard, stage == PrideRockQuestline.Stage.DEFEAT_HYENA_TRIO);
            }
            return "My scouts report hyenas gathering in the shadowy Elephant Graveyard far beyond our dry borders — keep searching!";
        }

        if (stage == PrideRockQuestline.Stage.DEFEND_PRIDE_ROCK) {
            return formatBearing(
                    "Red alert! Hyenas are storming Pride Rock", from, PrideRockLandmark.SOUTH_PATH_TOP, true);
        }

        if (stage == PrideRockQuestline.Stage.PREPARE_ROYAL_FEAST) {
            return "The pride fought bravely! Bring 4 Cooked Zebra Chops to Mufasa so everyone can feast before dawn.";
        }

        if (stage == PrideRockQuestline.Stage.DAWN_CEREMONY) {
            return "Mufasa and Rafiki await you right at the tip of Pride Rock this very morning!";
        }

        // Evergreen scouting report: rotate among Elephant Graveyard, Rafiki's Tree, Lodge, and Pride Rock
        int pick = level.random.nextInt(4);
        if (pick == 0) {
            BlockPos graveyard = findNearestGraveyard(level, from);
            if (graveyard != null) {
                return formatBearing("Scouts spot hyenas in the Elephant Graveyard", from, graveyard, false);
            }
        } else if (pick == 1) {
            BlockPos tree = StructureSearch.findNearest(level, ModStructurePiece.RAFIKI_TREE_ID, from);
            if (tree != null) {
                return formatBearing("Old Rafiki's great tree rises", from, tree, false);
            }
        } else if (pick == 2) {
            BlockPos lodge = StructureSearch.findNearest(level, ModStructurePiece.TIMON_PUMBAA_LODGE_ID, from);
            if (lodge != null) {
                return formatBearing("Timon and Pumbaa's lodge is", from, lodge, false);
            }
        }
        if (!PrideRockLandmark.isInZone(from.getX(), from.getZ())) {
            return formatBearing("Pride Rock stands proud", from, PrideRockLandmark.PROMONTORY_TIP, false);
        }
        BlockPos graveyard = findNearestGraveyard(level, from);
        return graveyard != null
                ? formatBearing(
                        "All is calm on the kopje, though hyenas lurk in the Elephant Graveyard",
                        from,
                        graveyard,
                        false)
                : "All is calm across the savannah this morning, Your Highness!";
    }

    /**
     * Locates the nearest Elephant Graveyard landmark (preferring the Giant Ribcage raid site,
     * falling back to the biome itself).
     */
    @Nullable
    public static BlockPos findNearestGraveyard(@NotNull ServerLevel level, @NotNull BlockPos from) {
        BlockPos ribcage = StructureSearch.findNearest(level, ModStructurePiece.GIANT_RIBCAGE_ID, from);
        if (ribcage != null) {
            return ribcage;
        }
        var biomeFound = level.findClosestBiome3d(
                biome -> biome.is(CommonEvents.ELEPHANT_GRAVEYARD),
                from,
                GRAVEYARD_BIOME_SEARCH_RADIUS,
                GRAVEYARD_HORIZONTAL_STEP,
                GRAVEYARD_VERTICAL_STEP);
        return biomeFound != null ? biomeFound.getFirst() : null;
    }

    /** Formats a live warning pointing the player toward the Elephant Graveyard and its hyena trio. */
    public static String formatGraveyardWarning(
            @NotNull BlockPos from, @NotNull BlockPos target, boolean alreadyInHunt) {
        String dir = DirectionHelper.getCompassDirection(from, target);
        int dist = horizontalDistance(from, target);
        if (dist <= 48) {
            return "You're practically on top of the Elephant Graveyard — Shenzi, Banzai, and Ed are close!";
        }
        if (alreadyInHunt) {
            return "My scouts still sight the hyena trio's ribcage " + dir + ", roughly " + dist + " blocks away!";
        }
        return "Trouble beyond the borders! Shenzi, Banzai, and Ed are rallying hyenas in the Elephant Graveyard "
                + dir
                + ", roughly "
                + dist
                + " blocks away!";
    }

    /** Formats a general directional scouting report line. */
    public static String formatBearing(
            @NotNull String prefix, @NotNull BlockPos from, @NotNull BlockPos target, boolean urgent) {
        String dir = DirectionHelper.getCompassDirection(from, target);
        int dist = horizontalDistance(from, target);
        if (dist <= 32) {
            return prefix + " right here!";
        }
        return prefix + " " + dir + ", about " + dist + " blocks away" + (urgent ? "!" : ".");
    }

    /** Formats the remaining undefeated members of the hyena trio from the WorldData bitmask. */
    public static String formatRemainingTrio(int defeatedMask) {
        List<String> remaining = new ArrayList<>(3);
        if ((defeatedMask & WorldData.TRIO_SHENZI_BIT) == 0) remaining.add("Shenzi");
        if ((defeatedMask & WorldData.TRIO_BANZAI_BIT) == 0) remaining.add("Banzai");
        if ((defeatedMask & WorldData.TRIO_ED_BIT) == 0) remaining.add("Ed");
        return joinNames(remaining);
    }

    /** Counts how many of the three trio members have been defeated in the given bitmask. */
    public static int countDefeatedTrio(int defeatedMask) {
        return Integer.bitCount(defeatedMask & WorldData.TRIO_ALL_BITS);
    }

    private static String joinNames(List<String> names) {
        if (names.isEmpty()) return "none";
        if (names.size() == 1) return names.get(0);
        if (names.size() == 2) return names.get(0) + " and " + names.get(1);
        return names.get(0) + ", " + names.get(1) + ", and " + names.get(2);
    }

    private static int horizontalDistance(BlockPos from, BlockPos to) {
        long dx = (long) to.getX() - from.getX();
        long dz = (long) to.getZ() - from.getZ();
        return (int) Math.round(Math.sqrt(dx * dx + dz * dz));
    }
}
