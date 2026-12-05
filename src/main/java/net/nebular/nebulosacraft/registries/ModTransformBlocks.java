package net.nebular.nebulosacraft.registries;

import net.fabricmc.fabric.api.item.v1.BlockTransformerHelper;
import net.nebular.nebulosacraft.block.ModBlocks;

public class ModTransformBlocks {
    public static void registerStrippableBlocks() {
        BlockTransformerHelper.registerStripping(ModBlocks.ARCANE_LOG, ModBlocks.STRIPPED_ARCANE_LOG);
        BlockTransformerHelper.registerStripping(ModBlocks.ARCANE_WOOD, ModBlocks.STRIPPED_ARCANE_WOOD);
    }
}
