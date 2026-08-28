package net.nebular.survivalmod.registries;

import net.fabricmc.fabric.api.registry.CompostableRegistry;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.item.ModItems;

public class ModCompostables {
    public static void registerCompostables(){
        CompostableRegistry.INSTANCE.add(ModBlocks.ARCANE_LEAVES.asItem(), 0.3f);
        CompostableRegistry.INSTANCE.add(ModItems.GLOW_LEAF, 0.2f);
        CompostableRegistry.INSTANCE.add(ModItems.SPLENDOR_BERRIES, 0.3f);
        CompostableRegistry.INSTANCE.add(ModItems.TOMATO, 0.65f);
        CompostableRegistry.INSTANCE.add(ModItems.ROTTEN_TOMATO, 0.75f);
        CompostableRegistry.INSTANCE.add(ModItems.TOMATO_SEEDS, 0.3f);

    }
}
