package io.github.ron1196.circleofcraft.config;

import net.minecraftforge.common.ForgeConfigSpec;

/**
 * Common config, loaded on the client and the dedicated server from {@code
 * config/circleofcraft-common.toml}.
 */
public final class CircleOfCraftConfig {

    public static final ForgeConfigSpec SPEC;
    public static final Common COMMON;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        COMMON = new Common(builder);
        SPEC = builder.build();
    }

    private CircleOfCraftConfig() {}

    /** True when Rafiki's tree is locked to block 0, 64, 0. */
    public static boolean rafikiTreeAtOrigin() {
        return COMMON.rafikiTreeSpawn.get() == RafikiTreeSpawn.ORIGIN;
    }

    public enum RafikiTreeSpawn {
        /** Scattered Pride Lands landmarks. */
        RANDOM,
        /** Always at block 0, 64, 0, as in the original Lion King mod. */
        ORIGIN
    }

    public static final class Common {
        public final ForgeConfigSpec.EnumValue<RafikiTreeSpawn> rafikiTreeSpawn;

        public Common(ForgeConfigSpec.Builder builder) {
            builder.comment("World generation").push("worldgen");
            rafikiTreeSpawn = builder.comment(
                            "Where Rafiki's tree generates in the Pride Lands.",
                            "RANDOM — scattered landmarks. One attempt every 48 chunks, at least 16 chunks apart.",
                            "ORIGIN — always at block 0, 64, 0, as in the original Lion King mod.",
                            "Applies to chunks generated after the change. A tree already placed in a world stays where it is.")
                    .defineEnum("rafikiTreeSpawn", RafikiTreeSpawn.RANDOM);
            builder.pop();
        }
    }
}
