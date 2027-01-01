package io.github.ron1196.circleofcraft.world.terrain;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/**
 * Semantic landmark coordinates, spatial predicates, and time-of-day helpers for Pride Rock.
 *
 * <p>Every coordinate is derived directly from {@link PrideRock} and {@link PrideRockDen} so NPC
 * posts, den lounging spots, den furnishings, foothill camps, raid paths, ceremonial staging, and
 * savannah spectator arcs always align with the carved stone geometry.
 */
public final class PrideRockLandmark {

    public static final int CENTER_X = PrideRock.CENTER_X;
    public static final int CENTER_Z = 0;
    public static final int DEN_FLOOR_Y = PrideRock.FLOOR;
    public static final int PROMONTORY_TIP_LOCAL_X = PrideRock.TIP;

    /** Horizontal radius around the den considered part of the Pride Rock biome activity zone. */
    public static final int ZONE_RADIUS = 124;

    /** Horizontal radius within which court NPCs and raid events stay anchored to Pride Rock. */
    public static final int COURT_ACTIVATION_RADIUS = 140;

    /** Max distance a court Mufasa may roam from Pride Rock center before returning home. */
    public static final int KING_LEASH_RADIUS = 68;

    /** Max distance a resident pride lion may roam from Pride Rock center before returning home. */
    public static final int RESIDENT_LEASH_RADIUS = 56;

    /** Max distance the Royal Majordomo Zazu may roam from his promontory cliff perch. */
    public static final int ZAZU_PERCH_RADIUS = 8;

    /** Time-of-day window for dawn / Morning Report / Sunrise Ceremony (matches Zazu's morning). */
    public static final long DAWN_START = 23000L;

    public static final long DAWN_END = 4500L;

    /** Time-of-day window for night rest inside the Royal Den (matches Mufasa's sleep window). */
    public static final long NIGHT_START = 13000L;

    public static final long NIGHT_END = 23000L;

    /** Central open floor inside the Royal Den. */
    public static final BlockPos DEN_HEART = denPos(-12, 0);

    /** Raised rear shelf inside the Royal Den where Mufasa sleeps at night. */
    public static final BlockPos ROYAL_SHELF = denPos(-23, 0);

    /** Broad sunlit landing just outside the den mouth. */
    public static final BlockPos DEN_MOUTH = ledgePos(6, 0);

    /** Zazu's cliff-rim lookout perch right beside Mufasa near the promontory tip. */
    public static final BlockPos PROMONTORY_PERCH = ledgePos(47, -3);

    /** Mufasa's daytime cliff-edge overlook right near the sheer eastern drop. */
    public static final BlockPos PROMONTORY_OVERLOOK = ledgePos(50, 0);

    /** Eastern tip of the promontory where Sunrise Blessing and Ceremonies occur. */
    public static final BlockPos PROMONTORY_TIP = ledgePos(51, 0);

    /** Ceremonial staging positions on the promontory tip for Rafiki, Simba, Mufasa, and Sarabi. */
    public static final BlockPos CEREMONY_RAFIKI_POS = ledgePos(51, 0);

    public static final BlockPos CEREMONY_SIMBA_POS = ledgePos(51, 1);
    public static final BlockPos CEREMONY_MUFASA_POS = ledgePos(50, -2);
    public static final BlockPos CEREMONY_SARABI_POS = ledgePos(49, 2);

    // Separate lanes for the walk back to the den.
    public static final BlockPos NORTH_TERRACE = ledgePos(7, -5);
    public static final BlockPos SOUTH_TERRACE = ledgePos(7, 6);

    /** Western grassy foothills camp where hyena scouts prowl during CLEAR_FOOTHILL_SCOUTS. */
    public static final BlockPos FOOTHILLS_CAMP = new BlockPos(CENTER_X - 66, 74, -12);

    /** Base of the south approach trail where retaliation hyena raids begin climbing. */
    public static final BlockPos SOUTH_PATH_FOOT = new BlockPos(CENTER_X - 40, southPathTop(-40) + 1, 22);

    /** Midpoint of the south approach trail. */
    public static final BlockPos SOUTH_PATH_MID = new BlockPos(CENTER_X - 18, southPathTop(-18) + 1, 22);

    /** Top of the south approach trail entering the den terrace. */
    public static final BlockPos SOUTH_PATH_TOP = new BlockPos(CENTER_X + 2, DEN_FLOOR_Y + 1, 16);

    /** The south stairs turn north at local X=3, the clear passage beside the den. */
    public static final BlockPos CEREMONY_RAFIKI_STAIRS = SOUTH_PATH_MID;

    private static final int TERRACE_X = CENTER_X + 3;
    private static final int SOUTH_RUN = TERRACE_X - SOUTH_PATH_MID.getX();
    private static final int DEN_TURN = SOUTH_RUN + SOUTH_PATH_MID.getZ();
    public static final int RAFIKI_ROUTE_LENGTH = DEN_TURN + CEREMONY_RAFIKI_POS.getX() - TERRACE_X;

    // All three legs head east or north. This also recovers progress after saving or changing direction.
    public static double rafikiProgress(Vec3 feet) {
        return feet.x - (SOUTH_PATH_MID.getX() + 0.35D) + (SOUTH_PATH_MID.getZ() + 0.5D - feet.z);
    }

    /** Distance along the south staircase, north across the terrace, then east onto the promontory. */
    public static Vec3 rafikiRoute(double distance) {
        double d = Mth.clamp(distance, 0.0D, (double) RAFIKI_ROUTE_LENGTH);
        if (d >= SOUTH_RUN && d <= DEN_TURN) {
            return new Vec3(TERRACE_X + 0.35D, DEN_FLOOR_Y + 1, DEN_TURN - d + 0.5D);
        }
        boolean south = d < SOUTH_RUN;
        double x = south ? SOUTH_PATH_MID.getX() + d : TERRACE_X + d - DEN_TURN;
        int localX = Mth.floor(x) - CENTER_X;
        // The heightmap includes the overhang. Sample the same walkway that generated the floor.
        int lower = south ? southPathTop(localX) : PrideRock.ledgeTop(localX, 0);
        int upper = south ? southPathTop(localX + 1) : PrideRock.ledgeTop(localX + 1, 0);
        double u = Mth.clamp((x - Math.floor(x)) / 0.6D, 0.0D, 1.0D);
        double feetY = 1 + Mth.lerp(u * u * (3 - 2 * u), lower, upper);
        return new Vec3(x + 0.35D, feetY, south ? SOUTH_PATH_MID.getZ() + 0.5D : 0.5D);
    }

    /** Curated resting and basking spots for the resident pride lions and cubs. */
    public static final List<BlockPos> PRIDE_LOUNGE_SPOTS = List.of(
            denPos(-18, -8), // Raised north shelf inside the den (Sarabi)
            denPos(-10, 5), // South den floor near warm lantern light
            denPos(-14, -2), // Central Royal Den floor
            denPos(-21, 3), // Rear raised shelf inside the Royal Den
            NORTH_TERRACE, // Sun-warmed north terrace outside the den
            SOUTH_TERRACE, // Sun-warmed south terrace outside the den
            denPos(-15, 5), // Cozy south den nook
            denPos(-8, -5), // North den alcove near the entrance
            ledgePos(14, -4) // Sunlit promontory basking ledge
            );

    /**
     * Three-tier amphitheater semicircle of horizontal offsets (world X, world Z) on the open
     * savannah plain east of Pride Rock's boulders where ceremonial herds assemble looking up at
     * the promontory tip. Front rows hold smaller animals; outer rows frame elephants and giraffes.
     */
    public static final List<BlockPos> CEREMONY_SPECTATOR_SPOTS = List.of(
            // Row 1 — Inner foreground arc (meerkats, dik-diks, flamingos, warthogs, zebras & foals)
            new BlockPos(CENTER_X + 68, 68, -14),
            new BlockPos(CENTER_X + 68, 68, -7),
            new BlockPos(CENTER_X + 67, 68, -2),
            new BlockPos(CENTER_X + 67, 68, 3),
            new BlockPos(CENTER_X + 68, 68, 8),
            new BlockPos(CENTER_X + 68, 68, 15),
            new BlockPos(CENTER_X + 71, 68, -19),
            new BlockPos(CENTER_X + 71, 68, -11),
            new BlockPos(CENTER_X + 71, 68, -4),
            new BlockPos(CENTER_X + 71, 68, 4),
            new BlockPos(CENTER_X + 71, 68, 11),
            new BlockPos(CENTER_X + 71, 68, 19),
            // Row 2 — Mid grand herd arc (zebras, gemsboks, wildebeests, rhinos, ostriches, flamingos, hippos)
            new BlockPos(CENTER_X + 75, 68, -24),
            new BlockPos(CENTER_X + 76, 68, -16),
            new BlockPos(CENTER_X + 76, 68, -9),
            new BlockPos(CENTER_X + 76, 68, -2),
            new BlockPos(CENTER_X + 76, 68, 5),
            new BlockPos(CENTER_X + 76, 68, 12),
            new BlockPos(CENTER_X + 76, 68, 19),
            new BlockPos(CENTER_X + 75, 68, 25),
            new BlockPos(CENTER_X + 81, 68, -22),
            new BlockPos(CENTER_X + 81, 68, -13),
            new BlockPos(CENTER_X + 81, 68, -5),
            new BlockPos(CENTER_X + 81, 68, 3),
            new BlockPos(CENTER_X + 81, 68, 11),
            new BlockPos(CENTER_X + 81, 68, 20),
            // Row 3 — Outer monumental skyline arc (elephants + calf, giraffes + calf, flanking herds)
            new BlockPos(CENTER_X + 87, 68, -27),
            new BlockPos(CENTER_X + 87, 68, -18),
            new BlockPos(CENTER_X + 87, 68, -10),
            new BlockPos(CENTER_X + 87, 68, -2),
            new BlockPos(CENTER_X + 87, 68, 6),
            new BlockPos(CENTER_X + 87, 68, 15),
            new BlockPos(CENTER_X + 87, 68, 24),
            new BlockPos(CENTER_X + 92, 68, -22),
            new BlockPos(CENTER_X + 92, 68, -12),
            new BlockPos(CENTER_X + 92, 68, 0),
            new BlockPos(CENTER_X + 92, 68, 12),
            new BlockPos(CENTER_X + 92, 68, 22));

    private PrideRockLandmark() {}

    private static BlockPos denPos(int localX, int z) {
        return new BlockPos(CENTER_X + localX, DEN_FLOOR_Y + PrideRockDen.shelf(localX, z) + 1, z);
    }

    private static BlockPos ledgePos(int localX, int z) {
        return new BlockPos(CENTER_X + localX, PrideRock.ledgeTop(localX, z) + 1, z);
    }

    private static int southPathTop(int localX) {
        return Math.min(DEN_FLOOR_Y, 68 + (localX + 44) / 2);
    }

    /** Returns true if the given horizontal coordinates lie within the Pride Rock landmark zone. */
    public static boolean isInZone(int worldX, int worldZ) {
        int dx = worldX - CENTER_X;
        int dz = worldZ - CENTER_Z;
        return dx * dx + dz * dz <= ZONE_RADIUS * ZONE_RADIUS;
    }

    /**
     * Returns true if the position lies inside Pride Rock's royal sanctuary (the carved den,
     * landing terrace, and promontory ledge) where natural monster spawns are suppressed.
     */
    public static boolean isInsideSanctuary(int worldX, int worldY, int worldZ) {
        int localX = worldX - CENTER_X;
        boolean inDenOrTerrace = localX >= -34
                && localX <= 14
                && Math.abs(worldZ) <= 18
                && worldY >= DEN_FLOOR_Y - 2
                && worldY <= DEN_FLOOR_Y + 26;
        boolean inPromontory = localX >= 10
                && localX <= PROMONTORY_TIP_LOCAL_X + 2
                && Math.abs(worldZ) <= 13
                && worldY >= DEN_FLOOR_Y - 2
                && worldY <= DEN_FLOOR_Y + 24;
        return inDenOrTerrace || inPromontory;
    }

    /** Returns true if the position is on the eastern tip overlook used for sunrise and presentation rituals. */
    public static boolean isOnPromontoryTip(double worldX, double worldY, double worldZ) {
        double localX = worldX - CENTER_X;
        return localX >= 40.0D
                && localX <= PROMONTORY_TIP_LOCAL_X + 2.5D
                && Math.abs(worldZ) <= 6.5D
                && worldY >= DEN_FLOOR_Y + 8.0D
                && worldY <= DEN_FLOOR_Y + 20.0D;
    }

    /** Returns true during the sunrise / morning watch window (23000..24000 or 0..4500). */
    public static boolean isDawnTime(long dayTime) {
        long timeOfDay = Math.floorMod(dayTime, 24000L);
        return timeOfDay >= DAWN_START || timeOfDay < DAWN_END;
    }

    /** Returns true during the night rest window (13000..23000). */
    public static boolean isNightTime(long dayTime) {
        long timeOfDay = Math.floorMod(dayTime, 24000L);
        return timeOfDay >= NIGHT_START && timeOfDay < NIGHT_END;
    }

    /** Returns the zero-based in-game day number for per-day cooldown tracking. */
    public static long dayNumber(long dayTime) {
        return Math.floorDiv(dayTime, 24000L);
    }

    /**
     * Returns Mufasa's desired Pride Rock post based on time of day and active quest context.
     *
     * @param dayTime       current world dayTime
     * @param raidActive    true while the retaliation hyena raid or night challenge is underway
     * @param ceremonyReady true while Mufasa awaits the player on the promontory for sunrise lesson or dawn ceremony
     */
    public static BlockPos mufasaPost(long dayTime, boolean raidActive, boolean ceremonyReady) {
        if (raidActive) {
            return SOUTH_PATH_TOP;
        }
        if (ceremonyReady) {
            return PROMONTORY_OVERLOOK;
        }
        return isNightTime(dayTime) ? ROYAL_SHELF : PROMONTORY_OVERLOOK;
    }
}
