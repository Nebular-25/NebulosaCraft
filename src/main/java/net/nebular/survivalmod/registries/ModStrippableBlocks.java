package net.nebular.survivalmod.registries;

import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.nebular.survivalmod.block.ModBlocks;

public class ModStrippableBlocks {
    public static void registerStrippableBlocks() {
        StrippableBlockRegistry.register(ModBlocks.ARCANE_LOG, ModBlocks.STRIPPED_ARCANE_LOG);
        StrippableBlockRegistry.register(ModBlocks.ARCANE_WOOD, ModBlocks.STRIPPED_ARCANE_WOOD);
    }
}
