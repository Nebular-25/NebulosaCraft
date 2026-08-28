package net.nebular.survivalmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.item.crafting.StonecutterRecipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.item.ModItems;
import net.nebular.survivalmod.tags.ModTags;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import static net.minecraft.data.recipes.RecipeProvider.getConversionRecipeName;
import static net.minecraft.data.recipes.RecipeProvider.inventoryTrigger;
import static net.minecraft.world.level.block.Blocks.*;

public class ModRecipeProvider extends FabricRecipeProvider {

    private HolderGetter<Item> items;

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
                List<ItemLike> MELTING_DISC_SMELTABLES = List.of(
                        Items.MUSIC_DISC_11,
                        Items.MUSIC_DISC_13,
                        Items.MUSIC_DISC_OTHERSIDE,
                        Items.MUSIC_DISC_BLOCKS,
                        Items.MUSIC_DISC_CAT,
                        Items.MUSIC_DISC_CHIRP,
                        Items.MUSIC_DISC_FAR,
                        Items.MUSIC_DISC_MALL,
                        Items.MUSIC_DISC_STAL,
                        Items.MUSIC_DISC_STRAD,
                        Items.MUSIC_DISC_MELLOHI,
                        Items.MUSIC_DISC_WARD,
                        Items.MUSIC_DISC_WAIT,
                        ModItems.BOUND_MUSIC_DISC);

                oreSmelting(CHROMERITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.CHROMERITE_INGOT, 0.25f, 250, "chromerite");
                oreBlasting(CHROMERITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.CHROMERITE_INGOT, 0.25f, 125, "chromerite");
                oreSmelting(MELTING_DISC_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.MELTING_MUSIC_DISC, 0.3f, 100, "melting_disc");
                smeltingResultFromBase(Items.STAINED_GLASS.black(), ModBlocks.DRAGON_SAND);

                nineBlockStorageRecipes(RecipeCategory.MISC, ModItems.CHROMERITE_INGOT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHROMERITE_BLOCK);
                nineBlockStorageRecipes(RecipeCategory.MISC, ModItems.CHROMERITE_DUST, RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_CHROMERITE_BLOCK);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHROMERITE_BRICKS, 4)
                        .pattern("CC")
                        .pattern("CC")
                        .define('C', ModBlocks.CHROMERITE_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.CHROMERITE_BLOCK), has(ModBlocks.CHROMERITE_BLOCK)).group("chromerite_bricks").save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_SANDSTONE, 1)
                        .pattern("DD")
                        .pattern("DD")
                        .define('D', ModBlocks.DRAGON_SAND)
                        .unlockedBy(getHasName(ModBlocks.DRAGON_SAND), has(ModBlocks.DRAGON_SAND)).group("dragon_sandstone").save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_DRAGON_SANDSTONE, 4)
                        .pattern("DD")
                        .pattern("DD")
                        .define('D', ModBlocks.DRAGON_SANDSTONE)
                        .unlockedBy(getHasName(ModBlocks.DRAGON_SANDSTONE), has(ModBlocks.DRAGON_SANDSTONE)).group("cut_dragon_sandstone").save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_DRAGON_SANDSTONE, 1)
                        .pattern("D")
                        .pattern("D")
                        .define('D', ModBlocks.DRAGON_SANDSTONE_SLAB)
                        .unlockedBy(getHasName(ModBlocks.DRAGON_SANDSTONE_SLAB), has(ModBlocks.DRAGON_SANDSTONE_SLAB)).group("chiseled_dragon_sandstone").save(output);
                stairBuilder(ModBlocks.DRAGON_SANDSTONE_STAIR, Ingredient.of(ModBlocks.DRAGON_SANDSTONE))
                        .unlockedBy(getHasName(ModBlocks.DRAGON_SANDSTONE), has(ModBlocks.DRAGON_SANDSTONE)).group("dragon_sandstone_stairs").save(output);
                stairBuilder(ModBlocks.SMOOTH_DRAGON_SANDSTONE_STAIR, Ingredient.of(ModBlocks.SMOOTH_DRAGON_SANDSTONE))
                        .unlockedBy(getHasName(ModBlocks.SMOOTH_DRAGON_SANDSTONE), has(ModBlocks.SMOOTH_DRAGON_SANDSTONE)).group("smooth_dragon_sandstone_stairs").save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_SANDSTONE_SLAB, ModBlocks.DRAGON_SANDSTONE);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_DRAGON_SANDSTONE_SLAB, ModBlocks.SMOOTH_DRAGON_SANDSTONE);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_DRAGON_SANDSTONE_SLAB, ModBlocks.CUT_DRAGON_SANDSTONE);

                stonecutterGroupRecipe(ModBlocks.DRAGON_SANDSTONE, ModBlocks.DRAGON_SANDSTONE_SLAB, output, ModBlocks.DRAGON_SANDSTONE_STAIR, ModBlocks.SMOOTH_DRAGON_SANDSTONE, ModBlocks.SMOOTH_DRAGON_SANDSTONE_SLAB, ModBlocks.SMOOTH_DRAGON_SANDSTONE_STAIR, ModBlocks.CUT_DRAGON_SANDSTONE, ModBlocks.CUT_DRAGON_SANDSTONE_SLAB, ModBlocks.CHISELED_DRAGON_SANDSTONE);
                stonecutterGroupRecipe(ModBlocks.SMOOTH_DRAGON_SANDSTONE, ModBlocks.SMOOTH_DRAGON_SANDSTONE_SLAB, output, ModBlocks.SMOOTH_DRAGON_SANDSTONE_STAIR, ModBlocks.CUT_DRAGON_SANDSTONE, ModBlocks.CUT_DRAGON_SANDSTONE_SLAB, ModBlocks.CHISELED_DRAGON_SANDSTONE);
                stonecutterGroupRecipe(ModBlocks.CUT_DRAGON_SANDSTONE, ModBlocks.CUT_DRAGON_SANDSTONE_SLAB, output, ModBlocks.CHISELED_DRAGON_SANDSTONE);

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

                shaped(RecipeCategory.MISC, ModBlocks.WARPSTONE, 1)
                        .pattern("AEA")
                        .pattern("GLG")
                        .pattern("AEA")
                        .define('A', Items.AMETHYST_SHARD).define('E', Items.ENDER_PEARL).define('G', Items.GOLD_INGOT).define('L', Items.LODESTONE)
                        .unlockedBy(getHasName(Blocks.LODESTONE), has(Blocks.LODESTONE)).group("warpstone").save(output);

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
                        .define('I', Items.INK_SAC).define('D', Items.DYE.green()).define('G', Items.GLASS_BOTTLE)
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

                shapeless(RecipeCategory.MISC, ModItems.TOMATO_SEEDS, 2)
                        .requires(ModTags.Items.TOMATOES)
                        .unlockedBy(getHasName(ModItems.TOMATO), has(ModTags.Items.TOMATOES)).group("tomato").save(output);
                shapeless(RecipeCategory.MISC, ModItems.TOMATO_SOUP, 1)
                        .requires(ModItems.TOMATO, 3)
                        .requires(Items.BOWL)
                        .unlockedBy(getHasName(ModItems.TOMATO), has(ModItems.TOMATO)).group("tomato_soup").save(output);

                shaped(RecipeCategory.TOOLS, ModItems.WARP_COMPASS, 1)
                        .pattern(" G ")
                        .pattern("APA")
                        .pattern(" G ")
                        .define('G', Items.GOLD_INGOT).define('A', Items.AMETHYST_SHARD).define('P', Items.ENDER_PEARL)
                        .unlockedBy(getHasName(Items.ENDER_PEARL), has(Items.ENDER_PEARL)).group("warp_compass").save(output);

                shaped(RecipeCategory.TOOLS, ModItems.LILY_PAD_MUSIC_DISC, 1)
                        .pattern("LLL")
                        .pattern("LPL")
                        .pattern("LLL")
                        .define('L', Items.LILY_PAD).define('P', Items.DYE.pink())
                        .unlockedBy(getHasName(Items.LILY_PAD), has(Items.LILY_PAD)).group("lily_pad_disc").save(output);

                shaped(RecipeCategory.MISC, Blocks.DIRT, 2)
                        .pattern("GB")
                        .pattern("BG")
                        .define('G', Blocks.GRAVEL).define('B', Items.BONE_MEAL)
                        .unlockedBy(getHasName(Blocks.GRAVEL), has(Blocks.GRAVEL)).group("dirt").save(output);
                shaped(RecipeCategory.MISC, Items.EXPERIENCE_BOTTLE, 1)
                        .pattern(" L ")
                        .pattern("LBL")
                        .pattern("LLL")
                        .define('L', Blocks.LAPIS_BLOCK).define('B', Items.GLASS_BOTTLE)
                        .unlockedBy(getHasName(Items.LAPIS_LAZULI), has(Items.LAPIS_LAZULI)).group("experience_bottle").save(output);

            }
        };
    }
    public ShapedRecipeBuilder swordRecipe(final RecipeCategory category, final ItemLike output, final ItemLike ingredient, final String group) {
        return ShapedRecipeBuilder.shaped(this.items, category, output, 1)
                .pattern("#")
                .pattern("#")
                .pattern("S")
                .define('S', Items.STICK).define('#', ingredient)
                .unlockedBy(getHasName(ingredient), has(ingredient)).group(group);
    }
    public void stonecutterGroupRecipe(Block base,Block slab, RecipeOutput output, Block... blocks){
        if(slab != Blocks.AIR) {
            String name = getConversionRecipeName(slab, base);
            SingleItemRecipeBuilder.stonecutting(Ingredient.of(base), RecipeCategory.MISC, slab, 2).unlockedBy(getHasName(base), has(base)).save(output, name);
        }
        for(int i = 0; i < blocks.length; i++) {
            Block result = Arrays.stream(blocks).toList().get(i);
            String name = getConversionRecipeName(result, base);
            if (result.toString().contains("_slab")) {
                SingleItemRecipeBuilder.stonecutting(Ingredient.of(base), RecipeCategory.MISC, result, 2).unlockedBy(getHasName(base), has(base)).save(output, name);
            }else{
                SingleItemRecipeBuilder.stonecutting(Ingredient.of(base), RecipeCategory.MISC, result, 1).unlockedBy(getHasName(base), has(base)).save(output, name);
            }
        }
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
    public String getName() {
        return "Survival-Mod Recipes";
    }
}
