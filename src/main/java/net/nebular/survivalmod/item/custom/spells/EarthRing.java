package net.nebular.survivalmod.item.custom.spells;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.nebular.survivalmod.block.ModBlocks;

import java.util.Map;

public class EarthRing extends Item {
    public EarthRing(Properties properties) {
        super(properties);
    }

    private static final Map<Block, Block> EARTH_STAFF_MAP =
            Map.ofEntries(
                    Map.entry(Blocks.COBBLESTONE, Blocks.STONE),
                    Map.entry(Blocks.STONE, Blocks.CRACKED_STONE_BRICKS),
                    Map.entry(Blocks.CRACKED_STONE_BRICKS, Blocks.STONE_BRICKS),
                    Map.entry(Blocks.STONE_BRICKS, Blocks.CHISELED_STONE_BRICKS),

                    Map.entry(Blocks.MOSSY_COBBLESTONE, Blocks.MOSSY_STONE_BRICKS),

                    Map.entry(Blocks.COBBLED_DEEPSLATE, Blocks.DEEPSLATE),
                    Map.entry(Blocks.DEEPSLATE, Blocks.POLISHED_DEEPSLATE),
                    Map.entry(Blocks.POLISHED_DEEPSLATE, Blocks.CRACKED_DEEPSLATE_BRICKS),
                    Map.entry(Blocks.CRACKED_DEEPSLATE_BRICKS, Blocks.DEEPSLATE_BRICKS),
                    Map.entry(Blocks.DEEPSLATE_BRICKS, Blocks.CRACKED_DEEPSLATE_TILES),
                    Map.entry(Blocks.CRACKED_DEEPSLATE_TILES, Blocks.DEEPSLATE_TILES),
                    Map.entry(Blocks.DEEPSLATE_TILES, Blocks.CHISELED_DEEPSLATE),

                    Map.entry(Blocks.TUFF, Blocks.POLISHED_TUFF),
                    Map.entry(Blocks.POLISHED_TUFF, Blocks.TUFF_BRICKS),
                    Map.entry(Blocks.TUFF_BRICKS, Blocks.CHISELED_TUFF),

                    Map.entry(Blocks.ANDESITE, Blocks.POLISHED_ANDESITE),
                    Map.entry(Blocks.DIORITE, Blocks.POLISHED_DIORITE),
                    Map.entry(Blocks.GRANITE, Blocks.POLISHED_GRANITE),

                    Map.entry(Blocks.PACKED_MUD, Blocks.MUD_BRICKS),

                    Map.entry(Blocks.BLACKSTONE, Blocks.POLISHED_BLACKSTONE),
                    Map.entry(Blocks.POLISHED_BLACKSTONE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS),
                    Map.entry(Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS, Blocks.POLISHED_BLACKSTONE_BRICKS),
                    Map.entry(Blocks.POLISHED_BLACKSTONE_BRICKS, Blocks.CHISELED_POLISHED_BLACKSTONE),

                    Map.entry(Blocks.END_STONE, Blocks.END_STONE_BRICKS),

                    Map.entry(Blocks.SANDSTONE, Blocks.SMOOTH_SANDSTONE),
                    Map.entry(Blocks.SMOOTH_SANDSTONE, Blocks.CUT_SANDSTONE),
                    Map.entry(Blocks.CUT_SANDSTONE, Blocks.CHISELED_SANDSTONE),

                    Map.entry(Blocks.RED_SANDSTONE, Blocks.SMOOTH_RED_SANDSTONE),
                    Map.entry(Blocks.SMOOTH_RED_SANDSTONE, Blocks.CUT_RED_SANDSTONE),
                    Map.entry(Blocks.CUT_RED_SANDSTONE, Blocks.CHISELED_RED_SANDSTONE),

                    Map.entry(ModBlocks.CHROMERITE_BLOCK, ModBlocks.CHROMERITE_BRICKS),
                    Map.entry(ModBlocks.CHROMERITE_BRICKS, ModBlocks.CHROMERITE_PILLAR)
            );

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();
        Block block = level.getBlockState(context.getClickedPos()).getBlock();

        if (EARTH_STAFF_MAP.containsKey(block)) {
            if (!level.isClientSide()) {
                level.setBlockAndUpdate(context.getClickedPos(), EARTH_STAFF_MAP.get(block).defaultBlockState());
            } else {
                player.playSound(SoundEvents.UI_STONECUTTER_TAKE_RESULT, 2f, 1f);
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }
}
