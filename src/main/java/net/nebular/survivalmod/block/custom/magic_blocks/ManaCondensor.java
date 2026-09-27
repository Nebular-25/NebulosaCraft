package net.nebular.survivalmod.block.custom.magic_blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.nebular.survivalmod.block.entity.ModBlockEntity;
import net.nebular.survivalmod.block.entity.blockentities.magic.ConnectorBlockEntity;
import net.nebular.survivalmod.block.entity.blockentities.magic.ManaCondenserBlockEntity;
import org.jspecify.annotations.Nullable;

public class ManaCondensor extends CopperConnector{
    public ManaCondensor(Properties properties) {
        super(properties);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ManaCondenserBlockEntity(pos, state);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (level.getBlockEntity(pos) instanceof ConnectorBlockEntity connectorBlock) {
            connectorBlock.setMaxMana(25);
            connectorBlock.setManaTransfer(10);
        }
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        return createTickerHelper(type, ModBlockEntity.MANA_CONDENSER_ENTITY, (level1, pos, state, entity) -> ManaCondenserBlockEntity.manaCondenserTick(level1, pos, entity, state));
    }
}
