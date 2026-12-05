package net.nebular.nebulosacraft.datagen.recipe;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.core.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.nebular.nebulosacraft.block.ModBlocks;
import net.nebular.nebulosacraft.datagen.recipe.custom.PedestalRecipeBuilder;
import net.nebular.nebulosacraft.item.ModItems;
import org.jetbrains.annotations.NotNull;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import static net.minecraft.data.recipes.RecipeProvider.inventoryTrigger;

public class ModCustomRecipeProvider extends FabricRecipeProvider {

    private HolderGetter<@NotNull Item> items;

    public ModCustomRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                pedestalRecipe(output, Items.ECHO_SHARD, 4,"echo_shard", Items.AMETHYST_SHARD,
                        Items.AMETHYST_SHARD, Items.SCULK, Items.AMETHYST_SHARD,
                        Items.SCULK, Items.AMETHYST_SHARD, Items.SCULK,
                        Items.AMETHYST_SHARD, Items.SCULK);

                pedestalRecipe(output, ModBlocks.ECHO_PORTAL, 1,"echo_portal", Items.ECHO_SHARD,
                        Items.ECHO_SHARD, Items.ECHO_SHARD, Items.ENDER_PEARL,
                        Items.ENDER_PEARL, Items.NETHER_STAR, Items.ENDER_PEARL,
                        Items.ENDER_PEARL, Items.ECHO_SHARD);

                pedestalRecipe(output, Items.WITHER_SKELETON_SKULL, 1,"wither_skull", Items.SKELETON_SKULL,
                        Items.SKELETON_SKULL, Items.SOUL_SAND, Items.SOUL_SAND,
                        Items.COAL, Items.COAL, Items.COAL,
                        Items.SOUL_SAND, Items.SOUL_SAND);

                pedestalRecipe(output, Items.EXPERIENCE_BOTTLE, 3,"xp_bottle", Items.LAPIS_LAZULI,
                        Items.LAPIS_LAZULI, Items.LAPIS_BLOCK, Items.LAPIS_LAZULI,
                        Items.GLASS_BOTTLE, Items.GLASS_BOTTLE, Items.GLASS_BOTTLE,
                        Items.LAPIS_LAZULI, Items.LAPIS_BLOCK);

                pedestalRecipe(output, ModItems.ECHO_DIAMOND, 2,"echo_diamond", ModItems.ECHORTIE_SCRAP,
                        Items.ECHO_SHARD, ModItems.ECHORTIE_SCRAP, ModItems.ECHORTIE_SCRAP,
                        Items.DIAMOND, Items.ECHO_SHARD, Items.DIAMOND,
                        ModItems.ECHORTIE_SCRAP, ModItems.ECHORTIE_SCRAP);

                pedestalRecipe(output, ModItems.ECHORITE_APPLE, 1, "echorite_apple", Items.GOLDEN_APPLE,
                        Items.ECHO_SHARD, Items.ECHO_SHARD, ModItems.ECHORTIE_SCRAP,
                        ModItems.ECHO_DIAMOND, Items.GOLDEN_APPLE, ModItems.ECHO_DIAMOND,
                        ModItems.ECHORTIE_SCRAP, Items.ECHO_SHARD);
            }
        };
    }

    public void pedestalRecipe(RecipeOutput output, ItemLike result, int count, String group,
                               ItemLike unlockItem, Item... ingredients){
        List<Ingredient> ingredientList = new ArrayList<>(Collections.emptyList());
        for(int i = 0; i < 8; i++){
            Ingredient ingredient = Ingredient.of(Arrays.stream(ingredients).toList().get(i));
            ingredientList.add(ingredient);
        }
        PedestalRecipeBuilder.pedestalRecipe(RecipeCategory.MISC, ingredientList.get(0), ingredientList.get(1), ingredientList.get(2),
                ingredientList.get(3), ingredientList.get(4), ingredientList.get(5),
                ingredientList.get(6), ingredientList.get(7), new ItemStackTemplate(result.asItem(), count))
                .unlockedBy(getHasName(unlockItem), has(unlockItem)).save(output, "nebulosa-craft:" + group + "_pedestal");
    }
    public static String getHasName(final ItemLike baseBlock) {
        return "has_" + getItemName(baseBlock);
    }

    public static String getItemName(final ItemLike itemLike) {
        return BuiltInRegistries.ITEM.getKey(itemLike.asItem()).getPath();
    }

    public Criterion<?> has(final ItemLike item) {
        return inventoryTrigger(ItemPredicate.Builder.item().of(this.items, item));
    }

    @Override
    public @NotNull String getName() {
        return "nebulosa-craft Custom Recipes";
    }
}
