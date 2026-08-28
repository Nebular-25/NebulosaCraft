package net.nebular.survivalmod.block.custom.natural_blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.nebular.survivalmod.item.ModItems;

import java.util.Random;

public class ArcaneLeaves extends UntintedParticleLeavesBlock implements BonemealableBlock, SimpleWaterloggedBlock {
    public static final BooleanProperty HAS_BERRIES = BooleanProperty.create("has_berries");

    public ArcaneLeaves(float leafParticleChance, ParticleOptions leafParticle, Properties properties) {
        super(leafParticleChance, leafParticle, properties);
        registerDefaultState(this.defaultBlockState().setValue(HAS_BERRIES, false).setValue(DISTANCE, 7));
    }

    @Override
    public MapCodec<UntintedParticleLeavesBlock> codec() {
        return CODEC;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (state.getValue(HAS_BERRIES).equals(true)) {
            if (!level.isClientSide()) {
                ItemStack drops = ModItems.SPLENDOR_BERRIES.getDefaultInstance();
                drops.setCount(1 + new Random().nextInt(4));

                ItemEntity itemEntity = new ItemEntity(EntityTypes.ITEM, level);
                itemEntity.setItem(drops);
                itemEntity.setPos(Vec3.atCenterOf(pos));

                level.addFreshEntity(itemEntity);
                level.setBlockAndUpdate(pos, state.setValue(HAS_BERRIES, false));
                state.setValue(PERSISTENT, true);

                return InteractionResult.SUCCESS;
            }
            player.playSound(SoundEvents.CAVE_VINES_PICK_BERRIES);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if(state.getValue(HAS_BERRIES).equals(false)) {
            if (state.getValue(PERSISTENT).equals(true)){
                if (new Random().nextInt(3) == 0) {
                    this.growBerries(level, pos, state);
                } else {
                    if (state.getValue(DISTANCE) == 7) {
                        dropResources(state, level, pos);
                        level.removeBlock(pos, false);
                    }
                }
            }
        }
    }

    @Override
    public BlockState getStateForPlacement(final BlockPlaceContext context) {
        FluidState replacedFluidState = context.getLevel().getFluidState(context.getClickedPos());
        BlockState state = this.defaultBlockState().setValue(PERSISTENT, true).setValue(WATERLOGGED, replacedFluidState.is(Fluids.WATER)).setValue(HAS_BERRIES, false);
        return state;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(HAS_BERRIES).add(DISTANCE).add(PERSISTENT).add(WATERLOGGED);
    }

    @Override
    public boolean isValidBonemealTarget(final LevelReader level, final BlockPos pos, final BlockState state) {
        return level.getBlockState(pos.above()).isAir() && level.isInsideBuildHeight(pos.above());
    }

    @Override
    public boolean isBonemealSuccess(final Level level, final RandomSource random, final BlockPos pos, final BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(final ServerLevel level, final RandomSource random, final BlockPos pos, final BlockState state) {
        this.growBerries(level, pos, state);
    }

    @Override
    protected int getLightDampening(final BlockState state) {
        return 1;
    }

    @Override
    protected FluidState getFluidState(final BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    public static void dropResources(final BlockState state, final Level level, final BlockPos pos) {
        if (level instanceof ServerLevel serverLevel) {
            getDrops(state, serverLevel, pos, null).forEach(stack -> popResource(level, pos, stack));
            state.spawnAfterBreak(serverLevel, pos, ItemStack.EMPTY, true);
        }
    }

    protected void growBerries(final Level level, final BlockPos pos, final BlockState state) {
        level.setBlockAndUpdate(pos, state.setValue(HAS_BERRIES, true));
    }
}
