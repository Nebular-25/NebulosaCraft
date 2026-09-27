package net.nebular.survivalmod.block.entity.blockentities.magic;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.nebular.survivalmod.block.entity.blockentities.BrewingCauldronBlockEntity;
import net.nebular.survivalmod.menu.custom.BrewingCauldronMenu;
import net.nebular.survivalmod.specialTasks.GlobalTasks;
import net.nebular.survivalmod.block.custom.magic_blocks.CopperConnector;
import net.nebular.survivalmod.block.entity.ModBlockEntity;
import org.jspecify.annotations.Nullable;

public class ConnectorBlockEntity extends BlockEntity {
    public BlockPos connectedPos = new BlockPos(BlockPos.ZERO);
    public int mana = 0;
    public int maxMana = 0;
    public int manaTransfer = 0;

    public int ticksSinceLast = 0;
    public int poweredTicks = 0;
    public int notConnectedTicks = 0;

    public ConnectorBlockEntity(BlockPos worldPosition, BlockState blockState) {
        this(ModBlockEntity.CONNECTOR_ENTITY, worldPosition, blockState);
    }
    public ConnectorBlockEntity(final BlockEntityType<? extends BlockEntity> type, final BlockPos worldPosition, final BlockState blockState) {
        super(type, worldPosition, blockState);
    }

    public BlockPos getConnectedPos() {
        return connectedPos;
    }

    public void setConnectedPos(BlockPos connectedPos) {
        this.connectedPos = connectedPos;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public int getMaxMana() {
        return maxMana;
    }

    public void setMaxMana(int maxMana) {
        this.maxMana = maxMana;
    }

    public int getManaTransfer() {
        return manaTransfer;
    }

    public void setManaTransfer(int mana) {
        this.manaTransfer = mana;
    }

    public static void tick(Level level, BlockPos pos, ConnectorBlockEntity entity, BlockState state) {
        entity.ticksSinceLast++;
        if (entity.ticksSinceLast < 5) return;
        entity.ticksSinceLast = 0;

        if(entity.getMana() > 0) {entity.poweredTicks = 4;}
        if(entity.poweredTicks > 0){entity.poweredTicks--;}
        if(state.getValue(CopperConnector.POWERED) != (entity.poweredTicks > 0)) {
            state = state.setValue(CopperConnector.POWERED, (entity.poweredTicks > 0));
            level.setBlock(pos, state, 3);
            setChanged(level, pos, state);
        }
        if(level.getBlockEntity(entity.getConnectedPos()) instanceof ConnectorBlockEntity connectorBlock) {
            moveMana(entity, connectorBlock, level, pos);
        }else{
            checkConnected(entity);
        }
    }

    public static void moveMana(ConnectorBlockEntity entity, ConnectorBlockEntity connectorBlock, Level level, BlockPos pos) {
        if (!entity.getConnectedPos().equals(BlockPos.ZERO)) {
            GlobalTasks.spawnParticleLine(level, pos, entity.getConnectedPos(), 1, entity.poweredTicks > 0, ParticleTypes.GLOW, ParticleTypes.CRIT);
            transferMana(entity, connectorBlock);
            entity.notConnectedTicks = 0;
        }
    }

    public static void checkConnected(ConnectorBlockEntity entity) {
        if(entity.notConnectedTicks >= 8) {
            entity.setConnectedPos(BlockPos.ZERO);
            entity.notConnectedTicks = 0;
        }else{
            entity.notConnectedTicks++;
        }
    }

    private static void transferMana(ConnectorBlockEntity entity, ConnectorBlockEntity otherEntity) {
        int MyMana = entity.getMana();
        int OtherMana = otherEntity.getMana();
        if (MyMana > 0 && OtherMana < otherEntity.getMaxMana()) {
            int ManaTransferred = Math.min(MyMana, entity.getManaTransfer());
            if (OtherMana + ManaTransferred <= otherEntity.getMaxMana()) {
                otherEntity.setMana(OtherMana + ManaTransferred);
                entity.setMana(MyMana - ManaTransferred);
            }else{
                entity.setMana(MyMana - (otherEntity.getMaxMana()) - OtherMana);
                otherEntity.setMana(otherEntity.getMaxMana());
            }
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        output.store("connected", BlockPos.CODEC ,this.connectedPos);
        output.putInt("mana", this.mana);
        output.putInt("max_mana", this.maxMana);
        output.putInt("transfer", this.manaTransfer);

        output.putInt("ticks_since_last", this.ticksSinceLast);
        output.putInt("powered_ticks", this.poweredTicks);

        super.saveAdditional(output);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);

        this.connectedPos = input.read("connected", BlockPos.CODEC).orElse(BlockPos.ZERO);
        this.mana = input.getIntOr("mana", 120);
        this.maxMana = input.getIntOr("max_mana", 0);
        this.manaTransfer = input.getIntOr("transfer", 1);

        this.ticksSinceLast = input.getIntOr("ticks_since_last", 0);
        this.poweredTicks = input.getIntOr("powered_ticks", 0);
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
