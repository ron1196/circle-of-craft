package io.github.ron1196.circleofcraft.registry;

import com.mojang.serialization.Codec;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.world.feature.BananaTreeFeature;
import io.github.ron1196.circleofcraft.world.feature.BonePileFeature;
import io.github.ron1196.circleofcraft.world.feature.DeadTreeFeature;
import io.github.ron1196.circleofcraft.world.feature.DungeonFeature;
import io.github.ron1196.circleofcraft.world.feature.ElephantSkeletonFeature;
import io.github.ron1196.circleofcraft.world.feature.FallenLogFeature;
import io.github.ron1196.circleofcraft.world.feature.GiantElephantSkullFeature;
import io.github.ron1196.circleofcraft.world.feature.GiantRibcageFeature;
import io.github.ron1196.circleofcraft.world.feature.LilyPadFeature;
import io.github.ron1196.circleofcraft.world.feature.MangoTreeFeature;
import io.github.ron1196.circleofcraft.world.feature.PassionTreeFeature;
import io.github.ron1196.circleofcraft.world.feature.RafikiTreeFeature;
import io.github.ron1196.circleofcraft.world.feature.RainforestTreeFeature;
import io.github.ron1196.circleofcraft.world.feature.TermiteMoundFeature;
import io.github.ron1196.circleofcraft.world.feature.TicketBoothFeature;
import io.github.ron1196.circleofcraft.world.feature.TimonPumbaaLodgeFeature;
import io.github.ron1196.circleofcraft.world.feature.TreasureMoundFeature;
import io.github.ron1196.circleofcraft.world.feature.ZiraMoundFeature;
import java.util.function.Function;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Features {

    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(Registries.FEATURE, CircleOfCraftMod.MOD_ID);

    // ── Helper ─────────────────────────────────────────────────────────────

    private static DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> register(
            String name, Function<Codec<NoneFeatureConfiguration>, Feature<NoneFeatureConfiguration>> factory) {
        return FEATURES.register(name, () -> factory.apply(NoneFeatureConfiguration.CODEC));
    }

    private static ResourceKey<ConfiguredFeature<?, ?>> configuredKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, CircleOfCraftMod.id(name));
    }

    // ── Trees ──────────────────────────────────────────────────────────────

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> BANANA_TREE =
            register("banana_tree", BananaTreeFeature::new);
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> DEAD_TREE =
            register("dead_tree", DeadTreeFeature::new);
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> RAINFOREST_TREE =
            register("rainforest_tree", RainforestTreeFeature::new);
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> MANGO_TREE =
            register("mango_tree", MangoTreeFeature::new);
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> PASSION_TREE =
            register("passion_tree", PassionTreeFeature::new);

    // ── Structures ─────────────────────────────────────────────────────────

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> TERMITE_MOUND =
            register("termite_mound", TermiteMoundFeature::new);
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> RAFIKI_TREE =
            register("rafiki_tree", RafikiTreeFeature::new);
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> ZIRA_MOUND =
            register("zira_mound", ZiraMoundFeature::new);
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> TICKET_BOOTH =
            register("ticket_booth", TicketBoothFeature::new);
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> TIMON_PUMBAA_LODGE =
            register("timon_pumbaa_lodge", TimonPumbaaLodgeFeature::new);
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> TREASURE_MOUND =
            register("treasure_mound", TreasureMoundFeature::new);
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> LILY_PAD =
            register("lily_pad", LilyPadFeature::new);
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> DUNGEON =
            register("dungeon", DungeonFeature::new);
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> GIANT_RIBCAGE =
            register("giant_ribcage", GiantRibcageFeature::new);
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> GIANT_ELEPHANT_SKULL =
            register("giant_elephant_skull", GiantElephantSkullFeature::new);
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> ELEPHANT_SKELETON =
            register("elephant_skeleton", ElephantSkeletonFeature::new);
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> BONE_PILE =
            register("bone_pile", BonePileFeature::new);

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> FALLEN_PRIDE_ACACIA_LOG =
            register("fallen_pride_acacia_log", c -> new FallenLogFeature(c, ModBlocks.FALLEN_PRIDE_ACACIA_LOG));
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> FALLEN_RAINFOREST_LOG =
            register("fallen_rainforest_log", c -> new FallenLogFeature(c, ModBlocks.FALLEN_RAINFOREST_LOG));
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> FALLEN_MANGO_LOG =
            register("fallen_mango_log", c -> new FallenLogFeature(c, ModBlocks.FALLEN_MANGO_LOG));
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> FALLEN_BANANA_LOG =
            register("fallen_banana_log", c -> new FallenLogFeature(c, ModBlocks.FALLEN_BANANA_LOG));

    // ── Configured Feature Keys (referenced by tree growers and placed features) ──

    public static final ResourceKey<ConfiguredFeature<?, ?>> PRIDE_ACACIA_TREE_KEY = configuredKey("pride_acacia_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RAINFOREST_TREE_KEY = configuredKey("rainforest_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MEGA_RAINFOREST_TREE_KEY =
            configuredKey("mega_rainforest_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MANGO_TREE_KEY = configuredKey("mango_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PASSION_TREE_KEY = configuredKey("passion_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BANANA_TREE_KEY = configuredKey("banana_tree");
}
