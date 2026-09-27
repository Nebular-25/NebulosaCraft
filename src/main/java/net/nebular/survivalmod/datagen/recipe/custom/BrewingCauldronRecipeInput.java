package net.nebular.survivalmod.datagen.recipe.custom;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

public record BrewingCauldronRecipeInput(ItemStack input, ItemStack ingredient, int heat, int water) implements RecipeInput {
    @Override
    public ItemStack getItem(int index) {
        return input;
    }

    public ItemStack getIngredient() {
        return ingredient;
    }

    public int getHeat(){
        return heat;
    }

    public int getWater() {
        return water;
    }

    @Override
    public int size() {
        return 1;
    }
}
