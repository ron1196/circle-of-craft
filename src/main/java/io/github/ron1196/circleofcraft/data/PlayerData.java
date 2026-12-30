package io.github.ron1196.circleofcraft.data;

import io.github.ron1196.circleofcraft.registry.ModAttachments;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.common.util.INBTSerializable;
import org.jetbrains.annotations.NotNull;

public class PlayerData implements INBTSerializable<CompoundTag> {

    public static PlayerData get(Player player) {
        return player.getData(ModAttachments.PLAYER_DATA.get());
    }

    private boolean receivedQuestBook;
    private int homePortalX;
    private int homePortalY;
    private int homePortalZ;
    private boolean hasSimba;
    private boolean enteredPrideLands;
    private boolean enteredOutlands;
    private boolean enteredUpendi;
    private long lastPrideBlessingDay = -1L;
    private long lastSimbaPresentationDay = -1L;
    private final Set<String> claimedRewards = new HashSet<>();

    // ── Getters ─────────────────────────────────────────────────────────────────

    public boolean hasReceivedQuestBook() {
        return receivedQuestBook;
    }

    public int getHomePortalX() {
        return homePortalX;
    }

    public int getHomePortalY() {
        return homePortalY;
    }

    public int getHomePortalZ() {
        return homePortalZ;
    }

    public boolean hasSimba() {
        return hasSimba;
    }

    public boolean hasEnteredPrideLands() {
        return enteredPrideLands;
    }

    public boolean hasEnteredOutlands() {
        return enteredOutlands;
    }

    public boolean hasEnteredUpendi() {
        return enteredUpendi;
    }

    public long getLastPrideBlessingDay() {
        return lastPrideBlessingDay;
    }

    public long getLastSimbaPresentationDay() {
        return lastSimbaPresentationDay;
    }

    public Set<String> getClaimedRewards() {
        return claimedRewards;
    }

    public boolean hasClaimedReward(String rewardKey) {
        return claimedRewards.contains(rewardKey);
    }

    // ── Setters ─────────────────────────────────────────────────────────────────

    public void setReceivedQuestBook(boolean receivedQuestBook) {
        this.receivedQuestBook = receivedQuestBook;
    }

    public void setHomePortalX(int homePortalX) {
        this.homePortalX = homePortalX;
    }

    public void setHomePortalY(int homePortalY) {
        this.homePortalY = homePortalY;
    }

    public void setHomePortalZ(int homePortalZ) {
        this.homePortalZ = homePortalZ;
    }

    public void setHasSimba(boolean hasSimba) {
        this.hasSimba = hasSimba;
    }

    public void setEnteredPrideLands(boolean entered) {
        this.enteredPrideLands = entered;
    }

    public void setEnteredOutlands(boolean entered) {
        this.enteredOutlands = entered;
    }

    public void setEnteredUpendi(boolean entered) {
        this.enteredUpendi = entered;
    }

    public void setLastPrideBlessingDay(long day) {
        this.lastPrideBlessingDay = day;
    }

    public void setLastSimbaPresentationDay(long day) {
        this.lastSimbaPresentationDay = day;
    }

    public void claimReward(String rewardKey) {
        claimedRewards.add(rewardKey);
    }

    // ── Copy ────────────────────────────────────────────────────────────────────

    public void copyFrom(PlayerData other) {
        this.receivedQuestBook = other.receivedQuestBook;
        this.homePortalX = other.homePortalX;
        this.homePortalY = other.homePortalY;
        this.homePortalZ = other.homePortalZ;
        this.hasSimba = other.hasSimba;
        this.enteredPrideLands = other.enteredPrideLands;
        this.enteredOutlands = other.enteredOutlands;
        this.enteredUpendi = other.enteredUpendi;
        this.lastPrideBlessingDay = other.lastPrideBlessingDay;
        this.lastSimbaPresentationDay = other.lastSimbaPresentationDay;
        this.claimedRewards.clear();
        this.claimedRewards.addAll(other.claimedRewards);
    }

    // ── NBT ─────────────────────────────────────────────────────────────────────

    @Override
    public @NotNull CompoundTag serializeNBT(@NotNull HolderLookup.Provider provider) {
        CompoundTag tag = new CompoundTag();
        tag.putBoolean("ReceivedQuestBook", receivedQuestBook);
        tag.putInt("HomePortalX", homePortalX);
        tag.putInt("HomePortalY", homePortalY);
        tag.putInt("HomePortalZ", homePortalZ);
        tag.putBoolean("HasSimba", hasSimba);
        tag.putBoolean("EnteredPrideLands", enteredPrideLands);
        tag.putBoolean("EnteredOutlands", enteredOutlands);
        tag.putBoolean("EnteredUpendi", enteredUpendi);
        tag.putLong("LastPrideBlessingDay", lastPrideBlessingDay);
        tag.putLong("LastSimbaPresentationDay", lastSimbaPresentationDay);
        serializeClaimedRewards(tag);
        return tag;
    }

    private void serializeClaimedRewards(CompoundTag tag) {
        ListTag rewardsList = new ListTag();
        for (String reward : claimedRewards) {
            rewardsList.add(StringTag.valueOf(reward));
        }
        tag.put("ClaimedRewards", rewardsList);
    }

    @Override
    public void deserializeNBT(@NotNull HolderLookup.Provider provider, @NotNull CompoundTag tag) {
        receivedQuestBook = tag.getBoolean("ReceivedQuestBook");
        homePortalX = tag.getInt("HomePortalX");
        homePortalY = tag.getInt("HomePortalY");
        homePortalZ = tag.getInt("HomePortalZ");
        hasSimba = tag.getBoolean("HasSimba");
        enteredPrideLands = tag.getBoolean("EnteredPrideLands");
        enteredOutlands = tag.getBoolean("EnteredOutlands");
        enteredUpendi = tag.getBoolean("EnteredUpendi");
        lastPrideBlessingDay = tag.contains("LastPrideBlessingDay") ? tag.getLong("LastPrideBlessingDay") : -1L;
        lastSimbaPresentationDay =
                tag.contains("LastSimbaPresentationDay") ? tag.getLong("LastSimbaPresentationDay") : -1L;
        deserializeClaimedRewards(tag);
    }

    private void deserializeClaimedRewards(CompoundTag tag) {
        claimedRewards.clear();
        ListTag rewardsList = tag.getList("ClaimedRewards", Tag.TAG_STRING);
        for (int i = 0; i < rewardsList.size(); i++) {
            claimedRewards.add(rewardsList.getString(i));
        }
    }
}
