package io.github.ron1196.circleofcraft.entity.npc;

import io.github.ron1196.circleofcraft.data.WorldData;
import io.github.ron1196.circleofcraft.menu.TimonMerchantMenu;
import io.github.ron1196.circleofcraft.quest.CharacterSpeech;
import io.github.ron1196.circleofcraft.quest.NpcInteraction;
import io.github.ron1196.circleofcraft.quest.questline.RafikiQuestline;
import io.github.ron1196.circleofcraft.quest.stage.QuestTrigger;
import io.github.ron1196.circleofcraft.registry.ModItems;
import io.github.ron1196.circleofcraft.util.ChatHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.NotNull;

public class TimonEntity extends PathfinderMob implements TimonGesture {

    public static final String REGISTRY_NAME = "timon";

    private static final int DEFAULT_COOLDOWN_TICKS = 120;
    private static final int SCARED_COOLDOWN_TICKS = 100;
    private static final int AMBIENT_MIN_TICKS = 140;
    private static final int AMBIENT_RANGE_TICKS = 180;
    private static final double HOSTILE_ALERT_RADIUS = 6.0D;
    private static final double SOCIAL_LAUGH_RADIUS = 8.0D;
    private static final float FALL_LAND_MIN_DISTANCE = 0.85F;

    private final NpcBehavior questBehavior = new NpcBehavior(this, 30, null);
    private boolean hasGivenFirstBugs = false;

    // Client-side gesture playback state
    private byte currentGesture;
    private int gestureStart;

    // Server-side animation trigger timers
    private int nextAmbientGestureTick = 80;
    private int nextScaredTick = 0;
    private boolean wasOnGround = true;
    private float peakFallDistance = 0.0F;

    public TimonEntity(EntityType<? extends TimonEntity> type, Level level) {
        super(type, level);
        this.setCustomName(Component.literal("Timon"));
        this.setCustomNameVisible(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 100.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.2D);
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event >= TimonGesture.TALK && event <= TimonGesture.SIT) {
            currentGesture = event;
            gestureStart = tickCount;
        } else {
            super.handleEntityEvent(event);
        }
    }

    @Override
    public byte timonGesture() {
        return currentGesture;
    }

    @Override
    public int timonGestureTick() {
        return gestureStart;
    }

    public void triggerGesture(byte gesture) {
        if (!level().isClientSide()) {
            level().broadcastEntityEvent(this, gesture);
            nextAmbientGestureTick = Math.max(nextAmbientGestureTick, tickCount + 90);
        }
    }

    @Override
    protected void jumpFromGround() {
        super.jumpFromGround();
        if (!level().isClientSide() && !isInWater()) {
            triggerGesture(TimonGesture.JUMP);
        }
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        if (!level().isClientSide() && source.getEntity() != null && tickCount >= nextScaredTick) {
            nextScaredTick = tickCount + SCARED_COOLDOWN_TICKS;
            triggerGesture(TimonGesture.SCARED);
        }
        return false; // Invulnerable NPC
    }

    @Override
    public void tick() {
        super.tick();
        questBehavior.tick();
        if (!level().isClientSide()) {
            tickAnimationTriggers();
        }
    }

    private void tickAnimationTriggers() {
        // Detect landing after a drop for Fall / Land
        if (!onGround()) {
            if (!isInWater()) {
                peakFallDistance = Math.max(peakFallDistance, this.fallDistance);
            } else {
                peakFallDistance = 0.0F;
            }
        } else {
            if (!wasOnGround && peakFallDistance >= FALL_LAND_MIN_DISTANCE && !isInWater()) {
                triggerGesture(TimonGesture.FALL_LAND);
            }
            peakFallDistance = 0.0F;
        }
        wasOnGround = onGround();

        if (!onGround() || isInWater()) {
            return;
        }

        // Startled recoil when a hostile mob approaches closely
        if (tickCount % 20 == 0 && tickCount >= nextScaredTick) {
            boolean hostileNearby = !level().getEntitiesOfClass(
                            Monster.class, getBoundingBox().inflate(HOSTILE_ALERT_RADIUS), Monster::isAlive)
                    .isEmpty();
            if (hostileNearby) {
                nextScaredTick = tickCount + SCARED_COOLDOWN_TICKS;
                triggerGesture(TimonGesture.SCARED);
                return;
            }
        }

        // Ambient idle gestures when standing still
        if (tickCount >= nextAmbientGestureTick
                && getNavigation().isDone()
                && getDeltaMovement().horizontalDistanceSqr() < 0.0005D) {
            nextAmbientGestureTick = tickCount + AMBIENT_MIN_TICKS + random.nextInt(AMBIENT_RANGE_TICKS);
            triggerGesture(pickAmbientGesture());
        }
    }

    private byte pickAmbientGesture() {
        BlockState below = level().getBlockState(getBlockPosBelowThatAffectsMyMovement());
        boolean canDig = below.is(BlockTags.DIRT) || below.is(BlockTags.SAND);
        boolean friendNearby = level().getNearestPlayer(this, SOCIAL_LAUGH_RADIUS) != null
                || !level().getEntitiesOfClass(
                                PumbaaEntity.class, getBoundingBox().inflate(SOCIAL_LAUGH_RADIUS))
                        .isEmpty();

        int roll = random.nextInt(100);
        if (roll < 25) {
            return TimonGesture.LOOK_AROUND;
        } else if (roll < 45) {
            return TimonGesture.EAT_BUG;
        } else if (roll < 62 && canDig) {
            return TimonGesture.DIG;
        } else if (roll < 78) {
            return TimonGesture.SIT;
        } else if (roll < 90 && friendNearby) {
            return TimonGesture.LAUGH;
        } else {
            return TimonGesture.SHRUG;
        }
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        questBehavior.saveToNbt(tag);
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        questBehavior.loadFromNbt(tag);
    }

    private static final int RALLY_COOLDOWN_TICKS = 40;

    private static final String[][] RALLY_INTRO_DIALOGUE = {
        {
            "Timon",
            "Whoa whoa WHOA! You want US to fight Scar?! That guy's got claws the size of my whole body! Are you NUTS?!"
        },
        {
            "Pumbaa",
            "Timon, we HAVE to help! Remember what Rafiki said? The Pride Lands need us! It's the right thing to do!"
        },
        {
            "Timon",
            "Ugh, fine, FINE! But Pumbaa here's gonna need some fuel first. Bring him four bugs and he'll be ready to rumble. Hakuna Matata, am I right?"
        }
    };

    @Override
    protected @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        if (level().isClientSide()) return InteractionResult.SUCCESS;

        // Sneak+interact always opens the shop — no cooldown, no prerequisite
        if (player.isShiftKeyDown()) {
            if (player instanceof ServerPlayer serverPlayer) {
                NetworkHooks.openScreen(serverPlayer, TimonMerchantMenu.PROVIDER);
            }
            return InteractionResult.SUCCESS;
        }

        if (questBehavior.isOnCooldown()) return InteractionResult.SUCCESS;

        // RALLY_PUMBAA — scripted intro dialogue
        NpcInteraction ctx = NpcInteraction.tryCreate(player);
        if (ctx != null) {
            RafikiQuestline.Stage rafikiStage = ctx.stage(RafikiQuestline.QUEST_ID, RafikiQuestline.Stage.class);
            if (rafikiStage == RafikiQuestline.Stage.RALLY_PUMBAA) {
                questBehavior.startCooldown(RALLY_COOLDOWN_TICKS);
                handleRallyPumbaaIntro(player, ctx);
                return InteractionResult.SUCCESS;
            }
            if (rafikiStage == RafikiQuestline.Stage.COLLECT_BUGS) {
                questBehavior.startCooldown(RALLY_COOLDOWN_TICKS);
                triggerGesture(random.nextInt(3) == 0 ? TimonGesture.SHRUG : TimonGesture.TALK);
                CharacterSpeech.sendSpeech(player, CharacterSpeech.TIMON_WAITING_BUGS);
                return InteractionResult.SUCCESS;
            }
        }

        questBehavior.startCooldown(DEFAULT_COOLDOWN_TICKS);

        // Accept bugs for a quick trade
        ItemStack held = player.getItemInHand(hand);
        if (held.is(ModItems.BUG.get()) && held.getCount() >= 5) {
            held.shrink(5);
            int reward = random.nextInt(4);
            switch (reward) {
                case 0 -> player.addItem(new ItemStack(ModItems.PUMBAA_BOMB.get(), 3));
                case 1 -> player.addItem(new ItemStack(ModItems.CRYSTAL.get(), 1));
                case 2 -> player.addItem(new ItemStack(ModItems.AMULET.get(), 1));
                case 3 -> player.giveExperiencePoints(50);
            }
            triggerGesture(TimonGesture.TRADE);
            hasGivenFirstBugs = true;
            ChatHelper.sendNpcMessage(
                    player, "Timon", "Slimy yet satisfying, am I right? Here's a little somethin' for ya, kid!");
            return InteractionResult.SUCCESS;
        }

        triggerGesture(random.nextInt(3) == 0 ? TimonGesture.SHRUG : TimonGesture.TALK);
        CharacterSpeech.sendSpeech(player, hasGivenFirstBugs ? CharacterSpeech.MORE_BUGS : CharacterSpeech.BUGS);
        return InteractionResult.SUCCESS;
    }

    private void handleRallyPumbaaIntro(@NotNull Player player, @NotNull NpcInteraction ctx) {
        WorldData worldData = ctx.worldData();
        int talkIndex = worldData.getTimonRafikiTalkCount();

        if (talkIndex < RALLY_INTRO_DIALOGUE.length) {
            ChatHelper.sendNpcMessage(player, RALLY_INTRO_DIALOGUE[talkIndex][0], RALLY_INTRO_DIALOGUE[talkIndex][1]);
            if ("Timon".equals(RALLY_INTRO_DIALOGUE[talkIndex][0])) {
                triggerGesture(talkIndex == 0 ? TimonGesture.SCARED : TimonGesture.SHRUG);
            }
            worldData.incrementTimonRafikiTalkCount();
        }

        // After the last line, advance RALLY_PUMBAA → COLLECT_BUGS
        if (talkIndex >= RALLY_INTRO_DIALOGUE.length - 1) {
            ctx.quests().tryAdvance(RafikiQuestline.QUEST_ID, ctx.serverPlayer(), QuestTrigger.TIMON_TALK);
        }
    }
}
