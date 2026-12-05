package net.nebular.nebulosacraft.specialTasks;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Map;

public class GlobalMaps {
    public static Map<Block, Integer> heatMap = Map.ofEntries(
            Map.entry(Blocks.TORCH,1), Map.entry(Blocks.REDSTONE_TORCH,1), Map.entry(Blocks.COPPER_TORCH,1),
            Map.entry(Blocks.WALL_TORCH,1), Map.entry(Blocks.REDSTONE_WALL_TORCH,1), Map.entry(Blocks.COPPER_WALL_TORCH,1),
            Map.entry(Blocks.CANDLE,1),
            Map.entry(Blocks.DYED_CANDLE.asList().get(0),1), Map.entry(Blocks.DYED_CANDLE.asList().get(1),1),
            Map.entry(Blocks.DYED_CANDLE.asList().get(2),1), Map.entry(Blocks.DYED_CANDLE.asList().get(3),1),
            Map.entry(Blocks.DYED_CANDLE.asList().get(4),1), Map.entry(Blocks.DYED_CANDLE.asList().get(5),1),
            Map.entry(Blocks.DYED_CANDLE.asList().get(6),1), Map.entry(Blocks.DYED_CANDLE.asList().get(7),1),
            Map.entry(Blocks.DYED_CANDLE.asList().get(8),1), Map.entry(Blocks.DYED_CANDLE.asList().get(9),1),
            Map.entry(Blocks.DYED_CANDLE.asList().get(10),1), Map.entry(Blocks.DYED_CANDLE.asList().get(11),1),
            Map.entry(Blocks.DYED_CANDLE.asList().get(12),1), Map.entry(Blocks.DYED_CANDLE.asList().get(13),1),
            Map.entry(Blocks.DYED_CANDLE.asList().get(14),1), Map.entry(Blocks.DYED_CANDLE.asList().get(15),1),

            Map.entry(Blocks.SOUL_TORCH,2),

            Map.entry(Blocks.CAMPFIRE,4),

            Map.entry(Blocks.SOUL_CAMPFIRE,5),

            Map.entry(Blocks.MAGMA_BLOCK,6), Map.entry(Blocks.FIRE,6),

            Map.entry(Blocks.SOUL_FIRE,7),

            Map.entry(Blocks.LAVA_CAULDRON,9), Map.entry(Blocks.LAVA,9)
    );
}
