package net.nebular.survivalmod.block.blockentities;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.nebular.survivalmod.block.ModBlockEntity;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CrusherBlockEntity extends BlockEntity {
    public CrusherBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntity.CRUSHER_ENTITY, pos, state);
        this.itemStacks = NonNullList.withSize(4, ItemStack.EMPTY);
    }

    private final NonNullList<ItemStack> itemStacks;
    public List<ItemStack> getItemStacks() {
        return this.itemStacks;
    }

    public void addItemStack(ItemStack itemStack) {
        for(int i = 0; i < this.itemStacks.size(); i++) {
            if (this.itemStacks.get(i).equals(itemStack) && this.itemStacks.get(i).count() + itemStack.count() < 65){
                ItemStack newItemstack = this.itemStacks.get(i);
                newItemstack.setCount(newItemstack.count() + itemStack.count());
                this.itemStacks.set(i, newItemstack);
            }
            if(this.itemStacks.get(i).equals(ItemStack.EMPTY)) {
                this.itemStacks.set(i, itemStack);
                break;
            }
        }
        this.setChanged();
    }

    public void removeItems(int listSlot, int count){
        if(this.itemStacks.get(listSlot).count() - count < 1) {
            this.itemStacks.set(listSlot, ItemStack.EMPTY);
        }
        else {
            ItemStack itemStack = this.itemStacks.get(listSlot);
            itemStack.setCount(this.itemStacks.get(listSlot).count() - count);
            this.itemStacks.set(listSlot, itemStack);
        }
    }

    private int crushTime = 0;
    public int getCrushTime() {
        return this.crushTime;
    }

    public void setCrushTime(int crushTime) {
        this.crushTime = crushTime;
        this.setChanged();
    }

    public void decrementCrushTime() {
        this.crushTime--;
        this.setChanged();
    }

    private int ticksSinceLast = 0;
    public static void tick(Level level, BlockPos blockPos, BlockState blockState, CrusherBlockEntity entity) {
        entity.ticksSinceLast++;
        if (entity.ticksSinceLast < 20) return;
        entity.ticksSinceLast = 0;
        if(entity.getPower() > 0) {
            if (entity.getCrushTime() > 0) {
                entity.decrementCrushTime();
                if (entity.getCrushTime() == 1) {
                    for (int i = 0; i < entity.getItemStacks().size(); i++) {
                        if (!entity.getItemStacks().get(i).equals(ItemStack.EMPTY)) {
                            entity.addItemStack(Items.SAND.getDefaultInstance());
                            entity.removeItems(i, 1);
                        }
                    }
                }
                entity.setPower(entity.getPower() - 5);
            }
        }
    }

    private int power = 0;
    public int getPower() {
        return this.power;
    }

    public void setPower(int power) {
        this.power = power;
        this.setChanged();
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        ContainerHelper.saveAllItems(output, this.itemStacks);
        output.putInt("crush_time", this.crushTime);
        output.putInt("power", this.power);

        super.saveAdditional(output);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);

        ContainerHelper.loadAllItems(input, this.itemStacks);
        this.crushTime = input.getIntOr("crush_time", 0);
        this.power = input.getIntOr("power", 0);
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
