package net.nebular.survivalmod.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

import java.util.Map;

public class RedstoneLauncher extends DirectionalBlock {
    public static final IntegerProperty SIGNAL = IntegerProperty.create("signal", 0, 15);
    public static final EnumProperty<Direction> FACING = BlockStateProperties.FACING;
    private static final Map<Direction, VoxelShape> SHAPES = Shapes.rotateAll(Shapes.box(0, 0, 0.01, 1, 1, 1));;

    public RedstoneLauncher(Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(SIGNAL, 0));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES.get(state.getValue(FACING));
    }

    @Override
    protected MapCodec<? extends DirectionalBlock> codec() {
        return simpleCodec(RedstoneLauncher::new);
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effectApplier, boolean isPrecise) {
        if (state.getValue(SIGNAL) > 0) {
            float multiplier = (float) state.getValue(SIGNAL) / 8;
            double speedX = entity.getDeltaMovement().x;
            double speedY = entity.getDeltaMovement().y;
            double speedZ = entity.getDeltaMovement().z;
            switch (state.getValue(FACING).getAxis()){
                case X -> speedX = state.getValue(FACING).getUnitVec3().x * multiplier;
                case Y -> speedY = state.getValue(FACING).getUnitVec3().y * multiplier;
                case Z -> speedZ = state.getValue(FACING).getUnitVec3().z * multiplier;
            }
            entity.setDeltaMovement(speedX, speedY, speedZ);
            level.playLocalSound(pos, SoundEvents.WIND_CHARGE_BURST.value(), SoundSource.BLOCKS, multiplier, 1f, true);
        }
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
        return this.defaultBlockState().setValue(FACING, context.getNearestLookingDirection().getOpposite()).setValue(SIGNAL, context.getLevel().getBestOwnOrNeighbourSignal(context.getClickedPos()));
    }

    protected void createBlockStateDefinition(final StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SIGNAL).add(FACING);
    }
}
