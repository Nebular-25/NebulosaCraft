package net.nebular.survivalmod.block.entity.blockentities;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.nebular.survivalmod.block.entity.ModBlockEntity;

public class PlaceholderBlockEntity extends BlockEntity {
    public PlaceholderBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntity.BREWING_CAULDRON_ENTITY, pos, state);
    }
    
    private int test_int = 0;
    public int getTest_int() {
        return this.test_int;
    }

    public void setTest_int(int test_int) {
        this.test_int = test_int;
        this.setChanged();
    }

    public void decrementTest_int() {
        this.test_int--;
        this.setChanged();
    }

    private int ticksSinceLast = 0;
    public static void tick(Level level, BlockPos blockPos, BlockState blockState, PlaceholderBlockEntity entity) {
        entity.ticksSinceLast++;
        if (entity.ticksSinceLast < 20) return;
        entity.ticksSinceLast = 0;
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        output.putInt("crush_time", this.test_int);

        super.saveAdditional(output);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);

        this.test_int = input.getIntOr("crush_time", 0);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registryLookup) {
        return saveWithoutMetadata(registryLookup);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public void setChanged() {
        super.setChanged();

        if (level == null) return;

        BlockState state = getBlockState();
        level.sendBlockUpdated(worldPosition, state, state, Block.UPDATE_ALL);
    }
}
