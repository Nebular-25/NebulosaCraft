package net.nebular.survivalmod.item.custom.spells;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class IceSpell{
    public static void ice_wall(Level level, Player player) {
        BlockPos blockPos = player.blockPosition();
            for (int y = 0; y < 3; y++) {
                for (int x = -1; x < 2; x++) {
                    Block block = level.getBlockState(blockPos.offset(x, y, 1)).getBlock();
                    if (block == Blocks.AIR) {
                        level.setBlockAndUpdate(blockPos.offset(x, y, 1), Blocks.BLUE_ICE.defaultBlockState());
                    }
                }
                for (int z = -1; z < 1; z++) {
                    Block block = level.getBlockState(blockPos.offset(-1, y, z)).getBlock();
                    if (block == Blocks.AIR) {
                        level.setBlockAndUpdate(blockPos.offset(-1, y, z), Blocks.BLUE_ICE.defaultBlockState());
                    }
                    block = level.getBlockState(blockPos.offset(1, y, z)).getBlock();
                    if (block == Blocks.AIR) {
                        level.setBlockAndUpdate(blockPos.offset(1, y, z), Blocks.BLUE_ICE.defaultBlockState());
                    }
                }
                for (int x = -1; x < 2; x++) {
                    Block block = level.getBlockState(blockPos.offset(x, y, -1)).getBlock();
                    if (block == Blocks.AIR) {
                        level.setBlockAndUpdate(blockPos.offset(x, y, -1), Blocks.BLUE_ICE.defaultBlockState());
                    }
                }
            }
    }
}
