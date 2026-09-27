package net.nebular.survivalmod.datagen.recipe;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.datagen.recipe.custom.BrewingCauldronRecipe;

public class ModRecipes{
    public static final RecipeSerializer<BrewingCauldronRecipe> BREWING_CAULDRON_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "cauldron_brewing"),
            new RecipeSerializer<>(BrewingCauldronRecipe.CODEC, BrewingCauldronRecipe.STREAM_CODEC));

    public static final RecipeType<BrewingCauldronRecipe> BREWING_CAULDRON_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "cauldron_brewing"),
            new RecipeType<BrewingCauldronRecipe>() {
                @Override
                public String toString() {
                    return "cauldron_brewing";
                }
            });

    public static void registerModRecipes() {
        SurvivalMod.LOGGER.info("Registering ModRecipes for " + SurvivalMod.MOD_ID);
    }
}
