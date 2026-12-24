package io.github.ron1196.circleofcraft.block.entity;

import io.github.ron1196.circleofcraft.entity.HyenaAppearance;
import io.github.ron1196.circleofcraft.registry.BlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class HyenaHeadBlockEntity extends BlockEntity {

    private int hyenaType;
    private int rotation;

    public HyenaHeadBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityTypes.HYENA_HEAD.get(), pos, state);
    }

    public int getHyenaType() {
        return hyenaType;
    }

    public void setHyenaType(int hyenaType) {
        this.hyenaType = HyenaAppearance.byId(hyenaType).id;
        setChanged();
    }

    public int getRotation() {
        return rotation;
    }

    public void setRotation(int rotation) {
        this.rotation = rotation & 15;
        setChanged();
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag, @NotNull HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("HyenaType", hyenaType);
        tag.putInt("Rotation", rotation);
    }

    @Override
    protected void loadAdditional(@NotNull CompoundTag tag, @NotNull HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        hyenaType = HyenaAppearance.byId(tag.getInt("HyenaType")).id;
        rotation = tag.getInt("Rotation");
    }

    @Override
    public @NotNull CompoundTag getUpdateTag(@NotNull HolderLookup.Provider registries) {
        CompoundTag tag = super.getUpdateTag(registries);
        saveAdditional(tag, registries);
        return tag;
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
