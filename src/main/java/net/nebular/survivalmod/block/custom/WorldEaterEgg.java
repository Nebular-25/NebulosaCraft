package net.nebular.survivalmod.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.nebular.survivalmod.advancements.ModCriterions;

public class WorldEaterEgg extends FallingBlock {
    public WorldEaterEgg(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends FallingBlock> codec() {
        return simpleCodec(WorldEaterEgg::new);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Block.column(14.0F, 0.0F, 16.0F);
    }

    @Override
    public int getDustColor(BlockState blockState, BlockGetter level, BlockPos pos) {
        return 10;
    }

    @Override
    public void fallOn(Level level, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
        if(entity instanceof FallingBlockEntity fallingBlockEntity && fallingBlockEntity.getBlockState().getBlock() instanceof AnvilBlock && fallDistance > 4){
                level.destroyBlock(pos, false);
                level.playPlayerSound(SoundEvents.TURTLE_EGG_HATCH, SoundSource.BLOCKS, 2f, 1f);
                ModCriterions.WORLD_EATER_EGG_OPEN.trigger((ServerPlayer) level.getNearestPlayer(pos.getX(), pos.getY(), pos.getZ(), 10, false));
        }
    }
}
