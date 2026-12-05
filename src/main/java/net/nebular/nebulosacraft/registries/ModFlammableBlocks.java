package net.nebular.nebulosacraft.registries;

import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.nebular.nebulosacraft.block.ModBlocks;

public class ModFlammableBlocks {
    public static void registerFlammableBlocks(){
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ARCANE_LOG, 5,5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_ARCANE_LOG, 5,5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ARCANE_WOOD, 5,5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_ARCANE_WOOD, 5,5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ARCANE_PLANKS, 5,20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ARCANE_STAIRS, 5,20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ARCANE_SLAB, 5,20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ARCANE_LEAVES, 30,60);
    }
}
