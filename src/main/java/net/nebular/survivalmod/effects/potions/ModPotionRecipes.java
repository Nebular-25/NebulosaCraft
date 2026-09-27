package net.nebular.survivalmod.effects.potions;

import net.fabricmc.fabric.api.registry.FabricPotionBrewingBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;

public class ModPotionRecipes{
    public static void registerPotionRecipes() {
        FabricPotionBrewingBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(Potions.AWKWARD, Ingredient.of(Items.ICE), ModPotions.SLIDING_POTION);
            builder.registerPotionRecipe(ModPotions.SLIDING_POTION, Ingredient.of(Items.REDSTONE), ModPotions.LONG_SLIDING_POTION);
            builder.registerPotionRecipe(ModPotions.SLIDING_POTION, Ingredient.of(Items.GLOWSTONE_DUST), ModPotions.STRONG_SLIDING_POTION);

            builder.registerPotionRecipe(ModPotions.HASTE_POTION, Ingredient.of(Items.NAUTILUS_SHELL), ModPotions.WATER_MINER_POTION);
            builder.registerPotionRecipe(ModPotions.LONG_HASTE_POTION, Ingredient.of(Items.NAUTILUS_SHELL), ModPotions.LONG_WATER_MINER_POTION);
            builder.registerPotionRecipe(ModPotions.WATER_MINER_POTION, Ingredient.of(Items.REDSTONE), ModPotions.LONG_WATER_MINER_POTION);
            builder.registerPotionRecipe(ModPotions.STRONG_HASTE_POTION, Ingredient.of(Items.NAUTILUS_SHELL), ModPotions.STRONG_WATER_MINER_POTION);
            builder.registerPotionRecipe(ModPotions.WATER_MINER_POTION, Ingredient.of(Items.GLOWSTONE_DUST), ModPotions.STRONG_WATER_MINER_POTION);

            builder.registerPotionRecipe(Potions.SLOW_FALLING, Ingredient.of(Items.FERMENTED_SPIDER_EYE), ModPotions.LEVITATION_POTION);
            builder.registerPotionRecipe(Potions.LONG_SLOW_FALLING, Ingredient.of(Items.FERMENTED_SPIDER_EYE), ModPotions.LONG_LEVITATION_POTION);
            builder.registerPotionRecipe(ModPotions.LEVITATION_POTION, Ingredient.of(Items.REDSTONE), ModPotions.LONG_LEVITATION_POTION);
            builder.registerPotionRecipe(ModPotions.LEVITATION_POTION, Ingredient.of(Items.GLOWSTONE_DUST), ModPotions.STRONG_LEVITATION_POTION);

            builder.registerPotionRecipe(Potions.AWKWARD, Ingredient.of(Items.IRON_NUGGET), ModPotions.HASTE_POTION);
            builder.registerPotionRecipe(ModPotions.HASTE_POTION, Ingredient.of(Items.REDSTONE), ModPotions.LONG_HASTE_POTION);
            builder.registerPotionRecipe(ModPotions.HASTE_POTION, Ingredient.of(Items.GLOWSTONE_DUST), ModPotions.STRONG_HASTE_POTION);
        });
    }
}
