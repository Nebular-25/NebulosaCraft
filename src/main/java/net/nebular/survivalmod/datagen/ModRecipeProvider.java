package net.nebular.survivalmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.ItemTags;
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
                        ModItems.CHROMERITE_DUST,
                        ModBlocks.CHROMERITE_ORE,
                        ModBlocks.CHROMERITE_DEEPSLATE_ORE);
                List<ItemLike> ALLOY_SMELTABLES = List.of(
                        ModItems.IRON_AND_COPPER_INGOT);

                oreSmelting(CHROMERITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.CHROMERITE_INGOT, 0.25f, 250, "chromerite");
                oreBlasting(CHROMERITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.CHROMERITE_INGOT, 0.25f, 125, "chromerite");
                oreSmelting(ALLOY_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.IRON_COPPER_ALLOY, 0.5f, 350, "alloy");
                oreBlasting(ALLOY_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.IRON_COPPER_ALLOY, 0.5f, 175, "alloy");

                nineBlockStorageRecipes(RecipeCategory.MISC, ModItems.CHROMERITE_INGOT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHROMERITE_BLOCK);
                nineBlockStorageRecipes(RecipeCategory.MISC, ModItems.CHROMERITE_DUST, RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_CHROMERITE_BLOCK);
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
                buttonBuilder(ModBlocks.ARCANE_BUTTON, Ingredient.of(ModBlocks.ARCANE_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.ARCANE_PLANKS), has(ModBlocks.ARCANE_PLANKS))
                        .group("arcane_button")
                        .save(output);
                pressurePlate(ModBlocks.ARCANE_PRESSURE_PLATE, ModBlocks.ARCANE_PLANKS);
                fenceBuilder(ModBlocks.ARCANE_FENCE, Ingredient.of(ModBlocks.ARCANE_PLANKS));
                fenceGateBuilder(ModBlocks.ARCANE_FENCE_GATE, Ingredient.of(ModBlocks.ARCANE_PLANKS));
                doorBuilder(ModBlocks.ARCANE_DOOR, Ingredient.of(ModBlocks.ARCANE_PLANKS));
                trapdoorBuilder(ModBlocks.ARCANE_TRAPDOOR, Ingredient.of(ModBlocks.ARCANE_PLANKS));

                shapeless(RecipeCategory.MISC, ModItems.STAR_BERRY_SEEDS)
                        .requires(ModItems.STAR_BERRY)
                        .unlockedBy(getHasName(ModItems.STAR_BERRY), has(ModItems.STAR_BERRY)).group("star_berry_seeds").save(output);

                shaped(RecipeCategory.MISC, ModItems.IRON_AND_COPPER_INGOT, 1)
                        .pattern("C")
                        .pattern("I")
                        .define('C', Items.COPPER_INGOT).define('I', Items.IRON_INGOT)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT)).group("join_ingot").save(output);
                shaped(RecipeCategory.MISC, ModItems.BASIC_INK, 3)
                        .pattern("ICI")
                        .pattern("GGG")
                        .pattern("ICI")
                        .define('I', Items.INK_SAC).define('C', ItemTags.COALS).define('G', Items.GLASS_BOTTLE)
                        .unlockedBy(getHasName(Items.INK_SAC), has(Items.INK_SAC)).group("ink").save(output);
                shaped(RecipeCategory.MISC, ModItems.UNCOMMEN_INK, 3)
                        .pattern("DID")
                        .pattern("GGG")
                        .pattern("DID")
                        .define('I', Items.INK_SAC).define('D', Items.GREEN_DYE).define('G', Items.GLASS_BOTTLE)
                        .unlockedBy(getHasName(Items.INK_SAC), has(Items.INK_SAC)).group("ink").save(output);
                shaped(RecipeCategory.MISC, ModItems.GLOW_INK, 3)
                        .pattern("ILI")
                        .pattern("GGG")
                        .pattern("ILI")
                        .define('I', Items.GLOW_INK_SAC).define('L', ModItems.GLOW_LEAF).define('G', Items.GLASS_BOTTLE)
                        .unlockedBy(getHasName(Items.GLOW_INK_SAC), has(Items.GLOW_INK_SAC)).group("ink").save(output);
                shaped(RecipeCategory.MISC, ModItems.EPIC_INK, 3)
                        .pattern("AID")
                        .pattern("GGG")
                        .pattern("DIA")
                        .define('I', Items.GLOW_INK_SAC).define('A', Items.AMETHYST_SHARD).define('D', Items.DIAMOND).define('G', Items.GLASS_BOTTLE)
                        .unlockedBy(getHasName(Items.GLOW_INK_SAC), has(Items.GLOW_INK_SAC)).group("ink").save(output);
                shaped(RecipeCategory.MISC, ModItems.PERFECT_INK, 4)
                        .pattern("SGS")
                        .pattern("GNG")
                        .pattern("SGS")
                        .define('S', Items.SUNFLOWER).define('N', Items.NETHER_STAR).define('G', Items.GLASS_BOTTLE)
                        .unlockedBy(getHasName(Items.NETHER_STAR), has(Items.NETHER_STAR)).group("ink").save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "Survival-Mod Recipes";
    }
}
