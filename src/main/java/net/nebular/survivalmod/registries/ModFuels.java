package net.nebular.survivalmod.registries;

import net.fabricmc.fabric.api.registry.FuelValueEvents;
import net.minecraft.tags.ItemTags;
import net.nebular.survivalmod.item.ModItems;

public class ModFuels {
    public static void registerFuel(){
        FuelValueEvents.BUILD.register((builder, context) -> {
            builder.add(ModItems.GLOW_LEAF, 100);
        });
        FuelValueEvents.BUILD.register((builder, context) -> {
            builder.add(ItemTags.ACACIA_LOGS, 1200);
        });

    }
}
