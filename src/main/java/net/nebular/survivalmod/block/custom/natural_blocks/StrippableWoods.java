package net.nebular.survivalmod.block.custom.natural_blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.nebular.survivalmod.block.ModBlocks;

public class StrippableWoods extends RotatedPillarBlock {
    public StrippableWoods(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState blockState, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        Block block = blockState.getBlock();
        Item item = itemStack.getItem();
        if (item.builtInRegistryHolder().is(ItemTags.AXES)) {
            if (!level.isClientSide()) {
                level.setBlockAndUpdate(pos, ModBlocks.STRIPPED_ARCANE_WOOD.defaultBlockState());
                itemStack.hurtAndBreak(1, player, hand);
            } else {
                player.playSound(SoundEvents.AXE_STRIP, 2f, 1f);
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }
}
