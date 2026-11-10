package net.nebular.survivalmod.datagen.recipe.custom;

import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;

import org.jspecify.annotations.Nullable;

public class PedestalRecipeBuilder implements RecipeBuilder {
    private final RecipeCategory category;
    private final ItemStackTemplate result;
    private final Ingredient input_top;
    private final Ingredient input_top_left;
    private final Ingredient input_left;
    private final Ingredient input_bottom_left;
    private final Ingredient input_bottom;
    private final Ingredient input_bottom_right;
    private final Ingredient input_right;
    private final Ingredient input_top_right;

    private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder();
    private @Nullable String group;

    public PedestalRecipeBuilder(RecipeCategory category, Ingredient input_top, Ingredient input_top_left, Ingredient input_left,
                                 Ingredient input_bottom_left, Ingredient input_bottom, Ingredient input_bottom_right,
                                 Ingredient input_right, Ingredient input_top_right, ItemStackTemplate result) {
        this.category = category;
        this.result = result;
        this.input_top = input_top;
        this.input_top_left = input_top_left;
        this.input_left = input_left;
        this.input_bottom_left = input_bottom_left;
        this.input_bottom = input_bottom;
        this.input_bottom_right = input_bottom_right;
        this.input_right = input_right;
        this.input_top_right = input_top_right;
    }

    public static PedestalRecipeBuilder pedestalRecipe(RecipeCategory category, Ingredient input_top, Ingredient input_top_left, Ingredient input_left,
                                                       Ingredient input_bottom_left, Ingredient input_bottom, Ingredient input_bottom_right,
                                                       Ingredient input_right, Ingredient input_top_right, ItemStackTemplate result) {
        return new PedestalRecipeBuilder(category, input_top, input_top_left, input_left,
                 input_bottom_left, input_bottom, input_bottom_right,
                 input_right, input_top_right, result);
    }

    @Override
    public RecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        advancementBuilder.unlockedBy(name, criterion);
        return this;
    }

    @Override
    public RecipeBuilder group(@Nullable String group) {
        this.group = group;
        return this;
    }

    @Override
    public ResourceKey<Recipe<?>> defaultId() {
        return RecipeBuilder.getDefaultRecipeId(result);
    }



    @Override
    public void save(RecipeOutput output, ResourceKey<Recipe<?>> id) {
        PedestalRecipe recipe = new PedestalRecipe(input_top, input_top_left, input_left,
                input_bottom_left, input_bottom, input_bottom_right,
                input_right, input_top_right, result);

        output.accept(id, recipe, advancementBuilder.build(output, id, category));
    }
}
