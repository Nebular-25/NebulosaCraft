package net.nebular.survivalmod.registries;

import net.fabricmc.fabric.api.item.v1.BlockTransformerHelper;
import net.nebular.survivalmod.block.ModBlocks;

public class ModTransformBlocks {
    public static void registerStrippableBlocks() {
        BlockTransformerHelper.registerStripping(ModBlocks.ARCANE_LOG, ModBlocks.STRIPPED_ARCANE_LOG);
        BlockTransformerHelper.registerStripping(ModBlocks.ARCANE_WOOD, ModBlocks.STRIPPED_ARCANE_WOOD);
    }
}
