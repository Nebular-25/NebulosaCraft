package net.nebular.survivalmod.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class TestItem extends Item {
    public TestItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        assert context.getPlayer() != null;
        if(context.getPlayer().isShiftKeyDown()) {
            for (int x = -3; x < 3; x++ ){
                for (int y = 1; y > -1; y--) {
                    for (int z = -3; z < 3; z++) {
                        BlockPos pos = context.getClickedPos().offset(x, y, z);
                        BlockState state = level.getBlockState(pos);
                        makeBlockFall(level, pos, state);
                    }
                }
            }
            BlockPos pos = context.getClickedPos();
            level.playLocalSound(pos, SoundEvents.WOODEN_BUTTON_CLICK_ON, SoundSource.BLOCKS, 1f, 0.5f, true);
        }else{
            BlockPos pos = context.getClickedPos();
            BlockState state = level.getBlockState(pos);
            makeBlockFall(level, pos, state);
            level.playLocalSound(pos, SoundEvents.WOODEN_BUTTON_CLICK_ON, SoundSource.BLOCKS, 1f, 1f, true);
        }
        return  InteractionResult.SUCCESS;
    }

    public static void makeBlockFall(Level level, BlockPos pos, BlockState state){
        net.minecraft.world.entity.item.FallingBlockEntity block = FallingBlockEntity.fall(level, pos, state);
        block.setDeltaMovement(0,1,0);
        level.addFreshEntity(block);
        level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
    }
}
