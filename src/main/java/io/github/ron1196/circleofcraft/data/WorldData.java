package io.github.ron1196.circleofcraft.data;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.quest.questline.QuestlineManager;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;

public class WorldData extends SavedData {

    private static final String DATA_NAME = CircleOfCraftMod.MOD_ID + "_data";

    private final QuestlineManager questManager = new QuestlineManager(this);
    public static final int TIMON_RALLY_INTRO_LINE_COUNT = 3;

    private int ziraTreeTalkCount = 0;
    private int pumbaaTalkCount = 0;
    private int timonRafikiTalkCount = 0;

    /** Ticks since Lion Dust ceremony started. 0 = not active, >0 = active. */
    private int rafikiCeremonyTick = 0;

    private boolean questBookPillar;

    /** Bitmask of Elephant Graveyard hyena trio defeated during Pride Rock quest (Shenzi=1, Banzai=2, Ed=4). */
    public static final int TRIO_SHENZI_BIT = 1;

    public static final int TRIO_BANZAI_BIT = 1 << 1;
    public static final int TRIO_ED_BIT = 1 << 2;
    public static final int TRIO_ALL_BITS = TRIO_SHENZI_BIT | TRIO_BANZAI_BIT | TRIO_ED_BIT;

    private int defeatedHyenaTrioMask = 0;
    private int prideRockRaidWave = 0;
    private boolean foothillScoutsSpawned = false;
    private boolean prideRockDenFurnished = false;
    private boolean nightChallengeActive = false;
    private long lastDawnRoarDay = -1L;

    public WorldData() {}

    public QuestlineManager getQuestManager() {
        return questManager;
    }

    public int getZiraTreeTalkCount() {
        return ziraTreeTalkCount;
    }

    public void incrementZiraTreeTalkCount() {
        this.ziraTreeTalkCount++;
        setDirty();
    }

    public void resetZiraTreeTalkCount() {
        this.ziraTreeTalkCount = 0;
        setDirty();
    }

    public int getPumbaaTalkCount() {
        return pumbaaTalkCount;
    }

    public void incrementPumbaaTalkCount() {
        this.pumbaaTalkCount++;
        setDirty();
    }

    public void resetPumbaaTalkCount() {
        this.pumbaaTalkCount = 0;
        setDirty();
    }

    public int getTimonRafikiTalkCount() {
        return timonRafikiTalkCount;
    }

    public void incrementTimonRafikiTalkCount() {
        this.timonRafikiTalkCount++;
        setDirty();
    }

    public void resetTimonRafikiTalkCount() {
        this.timonRafikiTalkCount = 0;
        setDirty();
    }

    public boolean isTimonRafikiIntroDone() {
        return timonRafikiTalkCount >= TIMON_RALLY_INTRO_LINE_COUNT;
    }

    public int getRafikiCeremonyTick() {
        return rafikiCeremonyTick;
    }

    public void setRafikiCeremonyTick(int tick) {
        this.rafikiCeremonyTick = tick;
        setDirty();
    }

    public boolean isCeremonyActive() {
        return rafikiCeremonyTick > 0;
    }

    public boolean hasQuestBookPillar() {
        return questBookPillar;
    }

    public void markQuestBookPillar() {
        questBookPillar = true;
        setDirty();
    }

    public int getDefeatedHyenaTrioMask() {
        return defeatedHyenaTrioMask;
    }

    /** Records a trio member kill bit. Returns true if the bit was newly set. */
    public boolean recordHyenaTrioKill(int bit) {
        int masked = bit & TRIO_ALL_BITS;
        if (masked == 0 || (defeatedHyenaTrioMask & masked) == masked) {
            return false;
        }
        defeatedHyenaTrioMask |= masked;
        setDirty();
        return true;
    }

    public boolean isHyenaTrioDefeated() {
        return (defeatedHyenaTrioMask & TRIO_ALL_BITS) == TRIO_ALL_BITS;
    }

    public void resetDefeatedHyenaTrioMask() {
        if (defeatedHyenaTrioMask != 0) {
            defeatedHyenaTrioMask = 0;
            setDirty();
        }
    }

    public boolean isPrideRockRaidSpawned() {
        return prideRockRaidWave > 0;
    }

    public void setPrideRockRaidSpawned(boolean spawned) {
        setPrideRockRaidWave(spawned ? Math.max(1, prideRockRaidWave) : 0);
    }

    public int getPrideRockRaidWave() {
        return prideRockRaidWave;
    }

    public void setPrideRockRaidWave(int wave) {
        int clamped = Math.max(0, wave);
        if (this.prideRockRaidWave != clamped) {
            this.prideRockRaidWave = clamped;
            setDirty();
        }
    }

    public boolean areFoothillScoutsSpawned() {
        return foothillScoutsSpawned;
    }

    public void setFoothillScoutsSpawned(boolean spawned) {
        if (this.foothillScoutsSpawned != spawned) {
            this.foothillScoutsSpawned = spawned;
            setDirty();
        }
    }

    public boolean isPrideRockDenFurnished() {
        return prideRockDenFurnished;
    }

    public void markPrideRockDenFurnished() {
        if (!this.prideRockDenFurnished) {
            this.prideRockDenFurnished = true;
            setDirty();
        }
    }

    public boolean isNightChallengeActive() {
        return nightChallengeActive;
    }

    public void setNightChallengeActive(boolean active) {
        if (this.nightChallengeActive != active) {
            this.nightChallengeActive = active;
            setDirty();
        }
    }

    public long getLastDawnRoarDay() {
        return lastDawnRoarDay;
    }

    public void setLastDawnRoarDay(long day) {
        if (this.lastDawnRoarDay != day) {
            this.lastDawnRoarDay = day;
            setDirty();
        }
    }

    @SuppressWarnings("resource") // ServerLevel is managed by the server, never closed manually
    public static WorldData get(ServerLevel level) {
        // Always use overworld data storage so quest state is shared across all dimensions
        ServerLevel overworld = level.getServer().overworld();
        return overworld
                .getDataStorage()
                .computeIfAbsent(new SavedData.Factory<>(WorldData::new, WorldData::load), DATA_NAME);
    }

    public static WorldData load(CompoundTag tag, HolderLookup.Provider lookup) {
        WorldData data = new WorldData();
        data.questManager.readFromNBT(tag);
        data.ziraTreeTalkCount = tag.getInt("ZiraTreeTalkCount");
        data.pumbaaTalkCount = tag.getInt("PumbaaTalkCount");
        data.timonRafikiTalkCount = tag.getInt("TimonRafikiTalkCount");
        data.rafikiCeremonyTick = tag.getInt("RafikiCeremonyTick");
        data.questBookPillar = tag.getBoolean("QuestBookPillar");
        data.defeatedHyenaTrioMask = tag.getInt("DefeatedHyenaTrioMask") & TRIO_ALL_BITS;
        if (tag.contains("PrideRockRaidWave")) {
            data.prideRockRaidWave = Math.max(0, tag.getInt("PrideRockRaidWave"));
        } else if (tag.getBoolean("PrideRockRaidSpawned")) {
            data.prideRockRaidWave = 1;
        }
        data.foothillScoutsSpawned = tag.getBoolean("FoothillScoutsSpawned");
        data.prideRockDenFurnished = tag.getBoolean("PrideRockDenFurnished");
        data.nightChallengeActive = tag.getBoolean("NightChallengeActive");
        data.lastDawnRoarDay = tag.contains("LastDawnRoarDay") ? tag.getLong("LastDawnRoarDay") : -1L;
        return data;
    }

    @Override
    public @NotNull CompoundTag save(@NotNull CompoundTag tag, @NotNull HolderLookup.Provider lookup) {
        questManager.writeToNBT(tag);
        tag.putInt("ZiraTreeTalkCount", ziraTreeTalkCount);
        tag.putInt("PumbaaTalkCount", pumbaaTalkCount);
        tag.putInt("TimonRafikiTalkCount", timonRafikiTalkCount);
        tag.putInt("RafikiCeremonyTick", rafikiCeremonyTick);
        tag.putBoolean("QuestBookPillar", questBookPillar);
        tag.putInt("DefeatedHyenaTrioMask", defeatedHyenaTrioMask);
        tag.putInt("PrideRockRaidWave", prideRockRaidWave);
        tag.putBoolean("PrideRockRaidSpawned", prideRockRaidWave > 0);
        tag.putBoolean("FoothillScoutsSpawned", foothillScoutsSpawned);
        tag.putBoolean("PrideRockDenFurnished", prideRockDenFurnished);
        tag.putBoolean("NightChallengeActive", nightChallengeActive);
        tag.putLong("LastDawnRoarDay", lastDawnRoarDay);
        return tag;
    }
}
