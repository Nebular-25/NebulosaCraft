package net.nebular.survivalmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.item.ModItems;
import net.nebular.survivalmod.tags.ModTags;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {

    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NotNull RecipeProvider createRecipeProvider(HolderLookup.@NotNull Provider registries, @NotNull RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                List<ItemLike> CHROMERITE_SMELTABLES = List.of(
                        ModItems.RAW_CHROMERITE,
                        ModBlocks.CHROMERITE_ORE,
                        ModBlocks.CHROMERITE_DEEPSLATE_ORE);

                oreSmelting(CHROMERITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.CHROMERITE_INGOT, 0.25f, 250, "chromerite");
                oreBlasting(CHROMERITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.CHROMERITE_INGOT, 0.25f, 125, "chromerite");

                nineBlockStorageRecipes(RecipeCategory.MISC, ModItems.CHROMERITE_INGOT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHROMERITE_BLOCK);
                nineBlockStorageRecipes(RecipeCategory.MISC, ModItems.RAW_CHROMERITE, RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_CHROMERITE_BLOCK);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHROMERITE_BRICKS, 4)
                        .pattern("CC")
                        .pattern("CC")
                        .define('C', ModBlocks.CHROMERITE_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.CHROMERITE_BLOCK), has(ModBlocks.CHROMERITE_BLOCK)).group("chromerite_bricks").save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHROMERITE_PILLAR, 4)
                        .pattern("CC")
                        .pattern("CC")
                        .define('C', ModBlocks.CHROMERITE_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.CHROMERITE_BRICKS), has(ModBlocks.CHROMERITE_BRICKS)).group("chromerite_pillar").save(output);
                planksFromLogs(ModBlocks.ARCANE_PLANKS, ModTags.Items.ARCANE_PLANK_CRAFTABLE, 4);
                woodFromLogs(ModBlocks.ARCANE_WOOD, ModBlocks.ARCANE_LOG);
                woodFromLogs(ModBlocks.STRIPPED_ARCANE_WOOD, ModBlocks.STRIPPED_ARCANE_LOG);
                stairBuilder(ModBlocks.ARCANE_STAIRS, Ingredient.of(ModBlocks.ARCANE_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.ARCANE_PLANKS), has(ModBlocks.ARCANE_PLANKS))
                        .group("arcane_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ARCANE_SLAB, ModBlocks.ARCANE_PLANKS);
                
                shapeless(RecipeCategory.MISC, ModItems.STAR_BERRY_SEEDS)
                        .requires(ModItems.STAR_BERRY)
                        .unlockedBy(getHasName(ModItems.STAR_BERRY), has(ModItems.STAR_BERRY)).group("star_berry_seeds").save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "Survival-Mod Recipes";
    }
}
