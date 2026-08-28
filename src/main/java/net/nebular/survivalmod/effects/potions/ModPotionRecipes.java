package net.nebular.survivalmod.effects.potions;

import net.fabricmc.fabric.api.registry.FabricPotionBrewingBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;

public class ModPotionRecipes{
    public static void registerPotionRecipes() {
        FabricPotionBrewingBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(Potions.AWKWARD, Ingredient.of(Items.ICE), ModPotions.SLIDING_POTION);
            builder.registerPotionRecipe(Potions.WATER_BREATHING, Ingredient.of(Items.SPONGE), ModPotions.WATER_MINER_POTION);
        });
    }
}
