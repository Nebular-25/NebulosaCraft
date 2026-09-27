package net.nebular.survivalmod.datagen.recipe.custom;

import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import org.jspecify.annotations.Nullable;

public class BrewingCauldronRecipeBuilder implements RecipeBuilder {
    private final RecipeCategory category;
    private final ItemStackTemplate result;
    private final Ingredient ingredient;
    private final ItemStackTemplate potion;
    private final int heat;
    private final int water;
    private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder();
    private @Nullable String group;

    private BrewingCauldronRecipeBuilder(RecipeCategory category, Ingredient ingredient, ItemStackTemplate potion,int heat, int water, ItemStackTemplate result) {
        this.category = category;
        this.result = result;
        this.ingredient = ingredient;
        this.potion = potion;
        this.heat = heat;
        this.water = water;
    }

    public static BrewingCauldronRecipeBuilder brewingCauldronRecipe(RecipeCategory category, ItemStackTemplate potion, Ingredient ingredient, int heat, int water, ItemStackTemplate result) {
        return new BrewingCauldronRecipeBuilder(category, ingredient, potion, heat, water, result);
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
        return RecipeBuilder.getDefaultRecipeId((ItemInstance) result);
    }

    @Override
    public void save(RecipeOutput output, ResourceKey<Recipe<?>> id) {
        BrewingCauldronRecipe recipe = new BrewingCauldronRecipe(potion, ingredient, heat, water, result);

        output.accept(id, recipe, advancementBuilder.build(output, id, category));
    }
}
