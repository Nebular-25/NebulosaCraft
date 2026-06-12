package net.nebular.survivalmod.item.custom;


import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.datagen.ModAdvancementProvider;

public class IronCopperAlloy extends Item {
    public IronCopperAlloy(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Block block = level.getBlockState(context.getClickedPos()).getBlock();
        Player player = context.getPlayer();
        ItemStack item = context.getItemInHand();
        if(block.toString().contains("stripped")){
            if(!level.isClientSide()){
                level.setBlockAndUpdate(context.getClickedPos(), ModBlocks.IRON_COPPER_CASING.defaultBlockState());
                player.playSound(SoundEvents.AXE_STRIP, 2f, 1f);
                item.consume(1, player);
            }
        }
        return InteractionResult.FAIL;
    }
}
