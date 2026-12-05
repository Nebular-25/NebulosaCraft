package net.nebular.nebulosacraft.datagen.recipe;

import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.datagen.recipe.custom.PedestalRecipe;

public class ModRecipes{
    public static final RecipeSerializer<PedestalRecipe> PEDESTAL_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "pedestal"),
            new RecipeSerializer<>(PedestalRecipe.CODEC, PedestalRecipe.STREAM_CODEC));

    public static final RecipeType<PedestalRecipe> PEDESTAL_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "pedestal"),
            new RecipeType<PedestalRecipe>() {
                @Override
                public String toString() {
                    return "pedestal";
                }
            });

    public static void registerModRecipes() {
        RecipeSynchronization.synchronizeRecipeSerializer(PEDESTAL_SERIALIZER);

        NebulosaCraft.LOGGER.info("Registering ModRecipes for " + NebulosaCraft.MOD_ID);
    }
}
