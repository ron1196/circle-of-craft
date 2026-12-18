package io.github.ron1196.circleofcraft.event;

import com.mojang.blaze3d.platform.InputConstants;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.client.CompassWobble;
import io.github.ron1196.circleofcraft.client.gui.BongoDrumScreen;
import io.github.ron1196.circleofcraft.client.gui.BugTrapScreen;
import io.github.ron1196.circleofcraft.client.gui.GrindingBowlScreen;
import io.github.ron1196.circleofcraft.client.gui.QuestBookScreen;
import io.github.ron1196.circleofcraft.client.gui.QuiverScreen;
import io.github.ron1196.circleofcraft.client.gui.SimbaInventoryScreen;
import io.github.ron1196.circleofcraft.client.gui.TimonMerchantScreen;
import io.github.ron1196.circleofcraft.client.model.*;
import io.github.ron1196.circleofcraft.client.particle.ColoredPortalParticle;
import io.github.ron1196.circleofcraft.client.renderer.*;
import io.github.ron1196.circleofcraft.entity.PumbaaExplosionEntity;
import io.github.ron1196.circleofcraft.entity.animal.*;
import io.github.ron1196.circleofcraft.entity.npc.PumbaaEntity;
import io.github.ron1196.circleofcraft.entity.npc.RafikiEntity;
import io.github.ron1196.circleofcraft.entity.npc.ScarEntity;
import io.github.ron1196.circleofcraft.entity.npc.SimbaEntity;
import io.github.ron1196.circleofcraft.entity.npc.TimonEntity;
import io.github.ron1196.circleofcraft.entity.npc.ZiraEntity;
import io.github.ron1196.circleofcraft.entity.projectile.DartEntity;
import io.github.ron1196.circleofcraft.entity.projectile.SpearEntity;
import io.github.ron1196.circleofcraft.item.AstralCharmItem;
import io.github.ron1196.circleofcraft.network.ClientWorldState;
import io.github.ron1196.circleofcraft.registry.BlockEntityTypes;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.MenuTypes;
import io.github.ron1196.circleofcraft.registry.ModItems;
import io.github.ron1196.circleofcraft.registry.ParticleTypes;
import io.github.ron1196.circleofcraft.world.dimension.Dimensions;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LightningBoltRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = CircleOfCraftMod.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {

    private static final CompassWobble PRIDE_COMPASS_WOBBLE = new CompassWobble();

    // Passive animal layers
    public static final ModelLayerLocation LION_LAYER = layer("lion");
    public static final ModelLayerLocation LION_BABY_LAYER = layer("lion_baby");
    public static final ModelLayerLocation ZEBRA_LAYER = layer("zebra");
    public static final ModelLayerLocation ZEBRA_BABY_LAYER = layer("zebra_baby");
    public static final ModelLayerLocation GIRAFFE_LAYER = layer("giraffe");
    public static final ModelLayerLocation GIRAFFE_BABY_LAYER = layer("giraffe_baby");
    public static final ModelLayerLocation RHINO_LAYER = layer("rhino");
    public static final ModelLayerLocation GEMSBOK_LAYER = layer("gemsbok");
    public static final ModelLayerLocation WILDEBEEST_LAYER = layer("wildebeest");
    public static final ModelLayerLocation HIPPO_LAYER = layer("hippo");
    public static final ModelLayerLocation OSTRICH_LAYER = layer("ostrich");
    public static final ModelLayerLocation ELEPHANT_LAYER = layer("elephant");
    public static final ModelLayerLocation DIKDIK_LAYER = layer("dikdik");
    public static final ModelLayerLocation FLAMINGO_LAYER = layer("flamingo");
    public static final ModelLayerLocation ZAZU_LAYER = layer("zazu");
    public static final ModelLayerLocation MEERKAT_LAYER = layer("meerkat");
    public static final ModelLayerLocation TOUCAN_LAYER = layer("toucan");
    public static final ModelLayerLocation WARTHOG_LAYER = layer("warthog");
    public static final ModelLayerLocation BUG_LAYER = layer("bug");

    // Hostile entity layers
    public static final ModelLayerLocation HYENA_LAYER = layer("hyena");
    public static final ModelLayerLocation SKELETAL_HYENA_LAYER = layer("skeletal_hyena");
    public static final ModelLayerLocation OUTLANDER_LAYER = layer("outlander");
    public static final ModelLayerLocation VULTURE_LAYER = layer("vulture");
    public static final ModelLayerLocation CROCODILE_LAYER = layer("crocodile");
    public static final ModelLayerLocation TERMITE_LAYER = layer("termite");

    // NPC layers (reuse animal mesh definitions)
    public static final ModelLayerLocation RAFIKI_LAYER = layer(RafikiEntity.REGISTRY_NAME);
    public static final ModelLayerLocation SIMBA_LAYER = layer(SimbaEntity.REGISTRY_NAME);
    public static final ModelLayerLocation TIMON_LAYER = layer(TimonEntity.REGISTRY_NAME);
    public static final ModelLayerLocation PUMBAA_LAYER = layer(PumbaaEntity.REGISTRY_NAME);
    public static final ModelLayerLocation SCAR_LAYER = layer(ScarEntity.REGISTRY_NAME);
    public static final ModelLayerLocation ZIRA_LAYER = layer(ZiraEntity.REGISTRY_NAME);

    // Ticket Lion (uses lion mesh)
    public static final ModelLayerLocation TICKET_LION_LAYER = layer("ticket_lion");

    // Interactive entity layers
    public static final ModelLayerLocation RUG_LAYER = layer("rug");

    // Skeletal Hyena Head
    public static final ModelLayerLocation SKELETAL_HYENA_HEAD_LAYER = layer("skeletal_hyena_head");

    // Block entity layers
    public static final ModelLayerLocation HYENA_HEAD_LAYER = layer("hyena_head");

    // Block entity models
    public static final ModelLayerLocation MOUNTED_SHOOTER_LAYER = layer("mounted_shooter");
    public static final ModelLayerLocation AMULET_LAYER = layer("amulet");

    // Keybinds
    public static final KeyMapping SIMBA_SIT_KEY = new KeyMapping(
            "key.circleofcraft.simba_sit",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_Z,
            "key.categories.circleofcraft");

    private static ModelLayerLocation layer(String name) {
        return new ModelLayerLocation(CircleOfCraftMod.id(name), "main");
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        // Passive
        event.registerLayerDefinition(LION_LAYER, LionModel::createBodyLayer);
        event.registerLayerDefinition(LION_BABY_LAYER, LionBabyModel::createBodyLayer);
        event.registerLayerDefinition(ZEBRA_LAYER, ZebraModel::createBodyLayer);
        event.registerLayerDefinition(ZEBRA_BABY_LAYER, ZebraBabyModel::createBodyLayer);
        event.registerLayerDefinition(GIRAFFE_LAYER, GiraffeModel::createBodyLayer);
        event.registerLayerDefinition(GIRAFFE_BABY_LAYER, GiraffeBabyModel::createBodyLayer);
        event.registerLayerDefinition(RHINO_LAYER, RhinoModel::createBodyLayer);
        event.registerLayerDefinition(GEMSBOK_LAYER, GemsbokModel::createBodyLayer);
        event.registerLayerDefinition(WILDEBEEST_LAYER, WildebeestModel::createBodyLayer);
        event.registerLayerDefinition(HIPPO_LAYER, HippoModel::createBodyLayer);
        event.registerLayerDefinition(OSTRICH_LAYER, OstrichModel::createBodyLayer);
        event.registerLayerDefinition(ELEPHANT_LAYER, ElephantModel::createBodyLayer);
        event.registerLayerDefinition(DIKDIK_LAYER, DikDikModel::createBodyLayer);
        event.registerLayerDefinition(FLAMINGO_LAYER, FlamingoModel::createBodyLayer);
        event.registerLayerDefinition(ZAZU_LAYER, ZazuModel::createBodyLayer);
        event.registerLayerDefinition(MEERKAT_LAYER, MeerkatModel::createBodyLayer);
        event.registerLayerDefinition(TOUCAN_LAYER, ToucanModel::createBodyLayer);
        event.registerLayerDefinition(WARTHOG_LAYER, WarthogModel::createBodyLayer);
        event.registerLayerDefinition(BUG_LAYER, InsectModel::createBodyLayer);

        // Hostile
        event.registerLayerDefinition(HYENA_LAYER, HyenaModel::createBodyLayer);
        event.registerLayerDefinition(SKELETAL_HYENA_LAYER, HyenaModel::createBodyLayer);
        event.registerLayerDefinition(OUTLANDER_LAYER, OutlanderModel::createBodyLayer);
        event.registerLayerDefinition(VULTURE_LAYER, VultureModel::createBodyLayer);
        event.registerLayerDefinition(CROCODILE_LAYER, CrocodileModel::createBodyLayer);
        event.registerLayerDefinition(TERMITE_LAYER, InsectModel::createBodyLayer);

        // NPC layers (proper models ported from original mod)
        event.registerLayerDefinition(RAFIKI_LAYER, RafikiModel::createBodyLayer);
        event.registerLayerDefinition(SIMBA_LAYER, SimbaModel::createBodyLayer);
        event.registerLayerDefinition(TIMON_LAYER, TimonModel::createBodyLayer);
        event.registerLayerDefinition(PUMBAA_LAYER, PumbaaModel::createBodyLayer);
        event.registerLayerDefinition(SCAR_LAYER, NpcLionModel::createManedBodyLayer);
        event.registerLayerDefinition(ZIRA_LAYER, NpcLionModel::createManelessBodyLayer);

        // Ticket Lion (lion mesh)
        event.registerLayerDefinition(TICKET_LION_LAYER, LionModel::createBodyLayer);

        // Interactive entity layers
        event.registerLayerDefinition(RUG_LAYER, RugModel::createBodyLayer);

        // Skeletal Hyena Head
        event.registerLayerDefinition(SKELETAL_HYENA_HEAD_LAYER, SkeletalHyenaHeadModel::createBodyLayer);

        // Block entity layers
        event.registerLayerDefinition(HYENA_HEAD_LAYER, HyenaHeadBlockEntityRenderer::createHeadLayer);
        event.registerLayerDefinition(MOUNTED_SHOOTER_LAYER, MountedShooterModel::createBodyLayer);
        event.registerLayerDefinition(AMULET_LAYER, AmuletModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        // Passive
        event.registerEntityRenderer(EntityTypes.LION.get(), LionRenderer::new);
        event.registerEntityRenderer(EntityTypes.ZEBRA.get(), ZebraRenderer::new);
        event.registerEntityRenderer(EntityTypes.GIRAFFE.get(), GiraffeRenderer::new);
        event.registerEntityRenderer(
                EntityTypes.RHINO.get(),
                ctx -> new RhinoRenderer(ctx, new RhinoModel(ctx.bakeLayer(RHINO_LAYER)), RhinoEntity.SHADOW_RADIUS));
        event.registerEntityRenderer(
                EntityTypes.GEMSBOK.get(),
                ctx -> new AnimalRenderer<>(
                        ctx,
                        new GemsbokModel<>(ctx.bakeLayer(GEMSBOK_LAYER)),
                        "gemsbok",
                        GemsbokEntity.SHADOW_RADIUS,
                        GemsbokEntity.BABY_SCALE));
        event.registerEntityRenderer(
                EntityTypes.WILDEBEEST.get(),
                ctx -> new AnimalRenderer<>(
                        ctx,
                        new WildebeestModel(ctx.bakeLayer(WILDEBEEST_LAYER)),
                        "wildebeest",
                        WildebeestEntity.SHADOW_RADIUS,
                        WildebeestEntity.BABY_SCALE));
        event.registerEntityRenderer(
                EntityTypes.HIPPO.get(),
                ctx -> new AnimalRenderer<>(
                        ctx,
                        new HippoModel(ctx.bakeLayer(HIPPO_LAYER)),
                        "hippo",
                        HippoEntity.SHADOW_RADIUS,
                        HippoEntity.BABY_SCALE));
        event.registerEntityRenderer(
                EntityTypes.OSTRICH.get(),
                ctx -> new AnimalRenderer<>(
                        ctx,
                        new OstrichModel(ctx.bakeLayer(OSTRICH_LAYER)),
                        "ostrich",
                        OstrichEntity.SHADOW_RADIUS,
                        OstrichEntity.BABY_SCALE));
        event.registerEntityRenderer(
                EntityTypes.ELEPHANT.get(),
                ctx -> new AnimalRenderer<>(
                        ctx,
                        new ElephantModel(ctx.bakeLayer(ELEPHANT_LAYER)),
                        "elephant",
                        ElephantEntity.SHADOW_RADIUS,
                        ElephantEntity.BABY_SCALE));
        event.registerEntityRenderer(
                EntityTypes.DIKDIK.get(),
                ctx -> new DikDikRenderer(
                        ctx,
                        new DikDikModel(ctx.bakeLayer(DIKDIK_LAYER)),
                        DikDikEntity.SHADOW_RADIUS,
                        DikDikEntity.BABY_SCALE));
        event.registerEntityRenderer(
                EntityTypes.FLAMINGO.get(),
                ctx -> new AnimalRenderer<>(
                        ctx,
                        new FlamingoModel(ctx.bakeLayer(FLAMINGO_LAYER)),
                        "flamingo",
                        FlamingoEntity.SHADOW_RADIUS,
                        FlamingoEntity.BABY_SCALE));
        event.registerEntityRenderer(
                EntityTypes.ZAZU.get(),
                ctx -> new AnimalRenderer<>(
                        ctx,
                        new ZazuModel<>(ctx.bakeLayer(ZAZU_LAYER)),
                        "zazu",
                        ZazuEntity.SHADOW_RADIUS,
                        ZazuEntity.BABY_SCALE));
        event.registerEntityRenderer(
                EntityTypes.MEERKAT.get(),
                ctx -> new AnimalRenderer<>(
                        ctx,
                        new MeerkatModel(ctx.bakeLayer(MEERKAT_LAYER)),
                        "meerkat",
                        MeerkatEntity.SHADOW_RADIUS,
                        MeerkatEntity.BABY_SCALE));
        event.registerEntityRenderer(
                EntityTypes.TOUCAN.get(),
                ctx -> new ToucanRenderer(
                        ctx,
                        new ToucanModel(ctx.bakeLayer(TOUCAN_LAYER)),
                        ToucanEntity.SHADOW_RADIUS,
                        ToucanEntity.BABY_SCALE));
        event.registerEntityRenderer(
                EntityTypes.WARTHOG.get(),
                ctx -> new AnimalRenderer<>(
                        ctx,
                        new WarthogModel(ctx.bakeLayer(WARTHOG_LAYER)),
                        "warthog",
                        WarthogEntity.SHADOW_RADIUS,
                        WarthogEntity.BABY_SCALE));
        event.registerEntityRenderer(
                EntityTypes.BUG.get(),
                ctx -> new BugRenderer<>(
                        ctx,
                        new InsectModel<>(ctx.bakeLayer(BUG_LAYER)),
                        "bug",
                        BugEntity.SHADOW_RADIUS,
                        BugEntity.BABY_SCALE));

        // Hostile
        event.registerEntityRenderer(
                EntityTypes.HYENA.get(),
                ctx -> new HyenaRenderer(ctx, new HyenaModel<>(ctx.bakeLayer(HYENA_LAYER)), 0.5F));
        event.registerEntityRenderer(
                EntityTypes.SKELETAL_HYENA.get(),
                ctx -> new MobRenderer<>(
                        ctx, new HyenaModel<>(ctx.bakeLayer(SKELETAL_HYENA_LAYER)), "skeletal_hyena", 0.5F));
        event.registerEntityRenderer(
                EntityTypes.OUTLANDER.get(),
                ctx -> new OutlanderRenderer(ctx, new OutlanderModel<>(ctx.bakeLayer(OUTLANDER_LAYER))));
        event.registerEntityRenderer(
                EntityTypes.VULTURE.get(),
                ctx -> new MobRenderer<>(ctx, new VultureModel<>(ctx.bakeLayer(VULTURE_LAYER)), "vulture", 0.5F));
        event.registerEntityRenderer(
                EntityTypes.CROCODILE.get(),
                ctx -> new CrocodileRenderer(ctx, new CrocodileModel(ctx.bakeLayer(CROCODILE_LAYER)), 0.8F));
        event.registerEntityRenderer(
                EntityTypes.TERMITE.get(),
                ctx -> new TermiteRenderer<>(ctx, new InsectModel<>(ctx.bakeLayer(TERMITE_LAYER)), 0.2F));
        event.registerEntityRenderer(EntityTypes.TERMITE_QUEEN.get(), TermiteQueenRenderer::new);

        // NPCs — proper models ported from original mod (shadow, scale from old code)
        event.registerEntityRenderer(
                EntityTypes.RAFIKI.get(),
                ctx -> new RafikiRenderer(ctx, new RafikiModel(ctx.bakeLayer(RAFIKI_LAYER)), 0.35F, 1.0F));
        event.registerEntityRenderer(
                EntityTypes.SIMBA.get(),
                ctx -> new NpcRenderer(
                        ctx, new SimbaModel(ctx.bakeLayer(SIMBA_LAYER)), SimbaEntity.REGISTRY_NAME, 0.5F));
        event.registerEntityRenderer(
                EntityTypes.TIMON.get(),
                ctx -> new NpcRenderer(
                        ctx, new TimonModel(ctx.bakeLayer(TIMON_LAYER)), TimonEntity.REGISTRY_NAME, 0.2F, 0.5F));
        event.registerEntityRenderer(
                EntityTypes.PUMBAA.get(),
                ctx -> new NpcRenderer(
                        ctx, new PumbaaModel(ctx.bakeLayer(PUMBAA_LAYER)), PumbaaEntity.REGISTRY_NAME, 0.6F));
        event.registerEntityRenderer(
                EntityTypes.SCAR.get(),
                ctx -> new NpcRenderer(
                        ctx, new NpcLionModel(ctx.bakeLayer(SCAR_LAYER)), ScarEntity.REGISTRY_NAME, 0.7F));
        event.registerEntityRenderer(
                EntityTypes.ZIRA.get(),
                ctx -> new NpcRenderer(
                        ctx, new NpcLionModel(ctx.bakeLayer(ZIRA_LAYER)), ZiraEntity.REGISTRY_NAME, 0.5F));

        // Ticket Lion
        event.registerEntityRenderer(
                EntityTypes.TICKET_LION.get(),
                ctx -> new NpcRenderer(
                        ctx, new TicketLionModel(ctx.bakeLayer(TICKET_LION_LAYER)), "ticket_lion", 0.7F));

        // Rug
        event.registerEntityRenderer(
                EntityTypes.RUG.get(), ctx -> new RugRenderer(ctx, new RugModel(ctx.bakeLayer(RUG_LAYER))));

        // Skeletal Hyena Head
        event.registerEntityRenderer(
                EntityTypes.SKELETAL_HYENA_HEAD.get(),
                ctx -> new MobRenderer<>(
                        ctx,
                        new SkeletalHyenaHeadModel(ctx.bakeLayer(SKELETAL_HYENA_HEAD_LAYER)),
                        "hyena_skeleton",
                        0.3F));

        // Projectiles
        event.registerEntityRenderer(EntityTypes.DART.get(), ctx -> new ArrowRenderer<>(ctx) {
            private final ResourceLocation BLUE = CircleOfCraftMod.id("textures/entity/dart_blue.png");
            private final ResourceLocation RED = CircleOfCraftMod.id("textures/entity/dart_red.png");
            private final ResourceLocation YELLOW = CircleOfCraftMod.id("textures/entity/dart_yellow.png");
            private final ResourceLocation PINK = CircleOfCraftMod.id("textures/entity/dart_pink.png");
            private final ResourceLocation BLACK = CircleOfCraftMod.id("textures/entity/dart_black.png");

            @Override
            public @NotNull ResourceLocation getTextureLocation(@NotNull DartEntity entity) {
                return switch (entity.getDartType()) {
                    case RED -> RED;
                    case YELLOW -> YELLOW;
                    case PINK -> PINK;
                    case BLACK -> BLACK;
                    default -> BLUE;
                };
            }
        });
        event.registerEntityRenderer(EntityTypes.SPEAR.get(), ctx -> new ArrowRenderer<>(ctx) {
            private final ResourceLocation SPEAR = CircleOfCraftMod.id("textures/entity/spear.png");

            @Override
            public @NotNull ResourceLocation getTextureLocation(@NotNull SpearEntity entity) {
                return SPEAR;
            }
        });
        event.registerEntityRenderer(EntityTypes.PUMBAA_BOMB.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(EntityTypes.TERMITE_THROWN.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(EntityTypes.ZAZU_EGG.get(), ThrownItemRenderer::new);

        // Transient effects — invisible, no rendering needed
        event.registerEntityRenderer(
                EntityTypes.PUMBAA_EXPLOSION.get(), ctx -> new EntityRenderer<PumbaaExplosionEntity>(ctx) {
                    @Override
                    public @NotNull ResourceLocation getTextureLocation(@NotNull PumbaaExplosionEntity entity) {
                        return ResourceLocation.parse("missingno");
                    }
                });

        // Weather effects — uses vanilla lightning renderer since LightningBoltEntity extends
        // LightningBolt
        event.registerEntityRenderer(EntityTypes.LIGHTNING_BOLT.get(), LightningBoltRenderer::new);

        // Block entity renderers
        event.registerBlockEntityRenderer(BlockEntityTypes.HYENA_HEAD.get(), HyenaHeadBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(BlockEntityTypes.PRIDE_BED.get(), PrideBedRenderer::new);
        event.registerBlockEntityRenderer(
                BlockEntityTypes.GRINDING_BOWL.get(),
                io.github.ron1196.circleofcraft.client.renderer.GrindingBowlRenderer::new);
        event.registerBlockEntityRenderer(BlockEntityTypes.MOUNTED_SHOOTER.get(), MountedShooterRenderer::new);
        event.registerBlockEntityRenderer(
                BlockEntityTypes.BUG_TRAP.get(),
                io.github.ron1196.circleofcraft.client.renderer.BugTrapBlockEntityRenderer::new);
    }

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(SIMBA_SIT_KEY);
    }

    @SubscribeEvent
    public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        // Pride Lands portal: gold/orange (R=1.0, G=0.7, B=0.1)
        event.registerSpriteSet(
                ParticleTypes.PRIDE_LANDS_PORTAL.get(),
                sprites -> new ColoredPortalParticle.Provider(sprites, 1.0F, 0.7F, 0.1F));
        // Outlands portal: red (R=1.0, G=0.2, B=0.0)
        event.registerSpriteSet(
                ParticleTypes.OUTLANDS_PORTAL.get(),
                sprites -> new ColoredPortalParticle.Provider(sprites, 1.0F, 0.2F, 0.0F));
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(MenuTypes.GRINDING_BOWL_MENU.get(), GrindingBowlScreen::new);
        event.register(MenuTypes.BUG_TRAP_MENU.get(), BugTrapScreen::new);
        event.register(MenuTypes.BONGO_DRUM_MENU.get(), BongoDrumScreen::new);
        event.register(MenuTypes.QUIVER_MENU.get(), QuiverScreen::new);
        event.register(MenuTypes.TIMON_MERCHANT_MENU.get(), TimonMerchantScreen::new);
        event.register(MenuTypes.SIMBA_INVENTORY_MENU.get(), SimbaInventoryScreen::new);
        event.register(MenuTypes.QUEST_BOOK_MENU.get(), QuestBookScreen::new);
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            // Hyena head item variant property
            ItemProperties.register(
                    ModItems.HYENA_HEAD_ITEM.get(), CircleOfCraftMod.id("hyena_type"), (stack, level, entity, seed) -> {
                        CustomData beData = stack.getOrDefault(DataComponents.BLOCK_ENTITY_DATA, CustomData.EMPTY);
                        return beData.copyTag().getInt("HyenaType");
                    });

            // Astral Charm active/inactive texture switch
            ItemProperties.register(
                    ModItems.ASTRAL_CHARM.get(),
                    CircleOfCraftMod.id("inactive"),
                    (stack, level, entity, seed) -> AstralCharmItem.isActive(stack) ? 0.0F : 1.0F);

            // Pride Compass needle angle — points to last-used portal in Pride Lands
            ItemProperties.register(
                    ModItems.PRIDE_COMPASS.get(), ResourceLocation.parse("angle"), (stack, level, entity, seed) -> {
                        if (entity == null || level == null) {
                            return 0.0F;
                        }
                        if (level.dimension() != Dimensions.PRIDE_LANDS_LEVEL) {
                            // Spin smoothly in non-Pride-Lands dimensions
                            return Mth.positiveModulo(level.getGameTime() / 80.0F, 1.0F);
                        }
                        double dx = ClientWorldState.playerHomePortalX - entity.getX();
                        double dz = ClientWorldState.playerHomePortalZ - entity.getZ();
                        double angleToTarget = Math.atan2(dz, dx) / (Math.PI * 2);
                        // Body rotation (getVisualRotationYInDegrees), NOT getYRot — the held compass
                        // is anchored to the body, so the head-look yaw would swing the needle wrongly.
                        double viewY = Mth.positiveModulo(entity.getVisualRotationYInDegrees() / 360.0, 1.0);
                        if (entity instanceof Player player && player.isLocalPlayer()) {
                            PRIDE_COMPASS_WOBBLE.update(level.getGameTime(), 0.5 - (viewY - 0.25));
                            return Mth.positiveModulo((float) (angleToTarget + PRIDE_COMPASS_WOBBLE.rotation()), 1.0F);
                        }
                        return Mth.positiveModulo((float) (0.5 - (viewY - 0.25 - angleToTarget)), 1.0F);
                    });
        });
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(
                new IClientItemExtensions() {
                    private BlockEntityWithoutLevelRenderer renderer;

                    @Override
                    public @NotNull BlockEntityWithoutLevelRenderer getCustomRenderer() {
                        if (renderer == null) {
                            renderer = new HyenaHeadItemRenderer();
                        }
                        return renderer;
                    }
                },
                ModItems.HYENA_HEAD_ITEM.get());

        event.registerItem(
                new IClientItemExtensions() {
                    private AmuletModel model;

                    @Override
                    public @NotNull HumanoidModel<?> getHumanoidArmorModel(
                            LivingEntity wearer, ItemStack stack, EquipmentSlot slot, HumanoidModel<?> original) {
                        if (model == null) {
                            model = new AmuletModel(
                                    Minecraft.getInstance().getEntityModels().bakeLayer(AMULET_LAYER));
                        }
                        return model;
                    }
                },
                ModItems.AMULET.get());
    }
}
