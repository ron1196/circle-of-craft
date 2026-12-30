package io.github.ron1196.circleofcraft.item;

import io.github.ron1196.circleofcraft.entity.animal.LionEntity;
import io.github.ron1196.circleofcraft.entity.hostile.HyenaEntity;
import io.github.ron1196.circleofcraft.entity.hostile.SkeletalHyenaEntity;
import io.github.ron1196.circleofcraft.entity.hostile.SkeletalHyenaHeadEntity;
import io.github.ron1196.circleofcraft.entity.npc.MufasaEntity;
import io.github.ron1196.circleofcraft.entity.npc.SarabiEntity;
import io.github.ron1196.circleofcraft.entity.npc.SimbaEntity;
import io.github.ron1196.circleofcraft.quest.actions.PrideRockQuestActions;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import io.github.ron1196.circleofcraft.util.DirectionHelper;
import io.github.ron1196.circleofcraft.world.dimension.Dimensions;
import io.github.ron1196.circleofcraft.world.terrain.PrideRockLandmark;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * King's Horn — Mufasa's royal reward from Pride Rock.
 *
 * <p>Right-click unleashes a resonant lion's roar that knocks back and weakens nearby hyenas while
 * rallying nearby lions, Simba, and allies with Strength and Speed. Sneak + right-click reveals
 * the direction and distance back to Pride Rock from anywhere in the Pride Lands.
 */
public class KingsHornItem extends Item {

    public static final int ROAR_COOLDOWN_TICKS = 240;
    public static final int BEARING_COOLDOWN_TICKS = 40;
    public static final double HYENA_RADIUS = 14.0D;
    public static final double ALLY_RADIUS = 16.0D;
    public static final int HYENA_DEBUFF_TICKS = 120;
    public static final int ALLY_BUFF_TICKS = 300;
    private static final double KNOCKBACK_HORIZONTAL = 1.15D;
    private static final double KNOCKBACK_VERTICAL = 0.35D;

    public KingsHornItem(@NotNull Properties properties) {
        super(properties.stacksTo(1).rarity(Rarity.RARE));
    }

    @Override
    public boolean isFoil(@NotNull ItemStack stack) {
        return true;
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(
            @NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.isShiftKeyDown()) {
            if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
                reportPrideRockBearing(serverLevel, player);
            }
            player.getCooldowns().addCooldown(this, BEARING_COOLDOWN_TICKS);
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }

        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            soundRoyalRoar(serverLevel, player);
            if (player instanceof ServerPlayer serverPlayer) {
                PrideRockQuestActions.handleKingsHornOnPromontory(serverLevel, serverPlayer);
            }
        }
        player.getCooldowns().addCooldown(this, ROAR_COOLDOWN_TICKS);
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    /**
     * Unleashes the King's Horn roar around {@code caller}: drives back and weakens hyenas while
     * empowering nearby lions, Simba, Mufasa, and players.
     */
    public static void soundRoyalRoar(@NotNull ServerLevel level, @NotNull LivingEntity caller) {
        level.playSound(
                null,
                caller.blockPosition(),
                ModSoundEvents.LION_ROAR.get(),
                SoundSource.PLAYERS,
                2.2F,
                0.85F + level.random.nextFloat() * 0.1F);
        level.playSound(null, caller.blockPosition(), SoundEvents.RAID_HORN.value(), SoundSource.PLAYERS, 0.7F, 1.15F);

        spawnRoarParticles(level, caller.position().add(0.0D, 1.0D, 0.0D));

        AABB hyenaBox = caller.getBoundingBox().inflate(HYENA_RADIUS);
        for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, hyenaBox, KingsHornItem::isHyena)) {
            if (!entity.isAlive()) continue;
            Vec3 away = entity.position().subtract(caller.position());
            double horiz = Math.hypot(away.x, away.z);
            double pushX = horiz > 1.0E-4 ? (away.x / horiz) * KNOCKBACK_HORIZONTAL : KNOCKBACK_HORIZONTAL;
            double pushZ = horiz > 1.0E-4 ? (away.z / horiz) * KNOCKBACK_HORIZONTAL : 0.0D;
            entity.setDeltaMovement(entity.getDeltaMovement().add(pushX, KNOCKBACK_VERTICAL, pushZ));
            entity.hurtMarked = true;
            entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, HYENA_DEBUFF_TICKS, 0));
            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, HYENA_DEBUFF_TICKS, 1));
            level.sendParticles(
                    ParticleTypes.SMOKE,
                    entity.getX(),
                    entity.getY() + 0.8D,
                    entity.getZ(),
                    8,
                    0.3D,
                    0.3D,
                    0.3D,
                    0.03D);
        }

        AABB allyBox = caller.getBoundingBox().inflate(ALLY_RADIUS);
        for (LivingEntity ally : level.getEntitiesOfClass(LivingEntity.class, allyBox, KingsHornItem::isPrideAlly)) {
            if (!ally.isAlive()) continue;
            ally.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, ALLY_BUFF_TICKS, 0));
            ally.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, ALLY_BUFF_TICKS, 0));
            level.sendParticles(
                    ParticleTypes.END_ROD, ally.getX(), ally.getY() + 1.0D, ally.getZ(), 6, 0.4D, 0.4D, 0.4D, 0.02D);
        }
    }

    public static boolean isHyena(@Nullable LivingEntity entity) {
        return entity instanceof HyenaEntity
                || entity instanceof SkeletalHyenaEntity
                || entity instanceof SkeletalHyenaHeadEntity;
    }

    public static boolean isPrideAlly(@Nullable LivingEntity entity) {
        return entity instanceof Player
                || entity instanceof LionEntity
                || entity instanceof SarabiEntity
                || entity instanceof SimbaEntity
                || entity instanceof MufasaEntity;
    }

    private static void reportPrideRockBearing(@NotNull ServerLevel level, @NotNull Player player) {
        if (level.dimension() != Dimensions.PRIDE_LANDS_LEVEL) {
            player.displayClientMessage(
                    Component.literal("\u00a76The King's Horn resonates only within the Pride Lands."), true);
            return;
        }
        BlockPos tip = PrideRockLandmark.PROMONTORY_TIP;
        int distance = (int) Math.round(Math.sqrt(player.blockPosition().distSqr(tip)));
        String message = distance <= 36
                ? "\u00a76You stand upon Pride Rock."
                : "\u00a76Pride Rock lies "
                        + DirectionHelper.getCompassDirection(player.blockPosition(), tip)
                        + ", about "
                        + distance
                        + " blocks away.";
        player.displayClientMessage(Component.literal(message), true);
        level.playSound(
                null, player.blockPosition(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 0.8F, 1.2F);
    }

    private static void spawnRoarParticles(@NotNull ServerLevel level, @NotNull Vec3 center) {
        int ringPoints = 24;
        for (int i = 0; i < ringPoints; i++) {
            double angle = (Math.PI * 2.0D * i) / ringPoints;
            double dx = Math.cos(angle);
            double dz = Math.sin(angle);
            level.sendParticles(
                    ParticleTypes.END_ROD,
                    center.x + dx * 1.4D,
                    center.y,
                    center.z + dz * 1.4D,
                    1,
                    dx * 0.25D,
                    0.05D,
                    dz * 0.25D,
                    0.18D);
        }
        level.sendParticles(ParticleTypes.WAX_ON, center.x, center.y + 0.4D, center.z, 18, 1.0D, 0.4D, 1.0D, 0.04D);
    }

    @Override
    public void appendHoverText(
            @NotNull ItemStack stack,
            @NotNull Item.TooltipContext context,
            @NotNull List<Component> tooltip,
            @NotNull TooltipFlag flag) {
        tooltip.add(
                Component.literal("\u00a76Right-click: \u00a77Unleash a royal roar (repels hyenas, rallies allies)"));
        tooltip.add(Component.literal("\u00a76Sneak + Right-click: \u00a77Sense the bearing to Pride Rock"));
        tooltip.add(Component.literal(
                "\u00a76At Pride Rock tip: \u00a77Chorus roar by day, or summon a Night Assault at night"));
    }
}
