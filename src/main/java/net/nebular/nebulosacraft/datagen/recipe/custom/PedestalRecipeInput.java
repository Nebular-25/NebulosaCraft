package net.nebular.nebulosacraft.datagen.recipe.custom;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

public record PedestalRecipeInput(ItemStack input_top, ItemStack input_top_left, ItemStack input_left,
                                  ItemStack input_bottom_left, ItemStack input_bottom, ItemStack input_bottom_right,
                                  ItemStack input_right, ItemStack input_top_right) implements RecipeInput {
    @Override
    public ItemStack getItem(int index) {
        return switch (index) {
            case 0 -> input_top;
            case 1 -> input_top_left;
            case 2 -> input_left;
            case 3 -> input_bottom_left;
            case 4 -> input_bottom;
            case 5 -> input_bottom_right;
            case 6 -> input_right;
            case 7 -> input_top_right;
            default -> ItemStack.EMPTY;
        };
    }

    @Override
    public int size() {
        return 8;
    }
}
