package net.nebular.survivalmod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RedstoneTorchBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.redstone.Orientation;
import org.jspecify.annotations.Nullable;

public class CalibratedRedstoneLamp extends Block {
    public static final IntegerProperty SIGNAL = IntegerProperty.create("signal", 0, 15);

    public CalibratedRedstoneLamp(Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(SIGNAL, 0));
    }

    public static int getLuminance(BlockState state) {
        return state.getValue(SIGNAL);
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation orientation, boolean movedByPiston) {
        if (!level.isClientSide()) {
            int signal = state.getValue(SIGNAL);
            if (signal != level.getBestOwnOrNeighbourSignal(pos)) {

                level.setBlockAndUpdate(pos, state.setValue(SIGNAL, level.getBestOwnOrNeighbourSignal(pos)));
            }
        }
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(SIGNAL, context.getLevel().getBestOwnOrNeighbourSignal(context.getClickedPos()));
    }

    protected void createBlockStateDefinition(final StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SIGNAL);
    }
}
