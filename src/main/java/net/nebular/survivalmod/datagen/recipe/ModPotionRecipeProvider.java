package net.nebular.survivalmod.datagen.recipe;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.*;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.effects.potions.ModPotions;
import net.nebular.survivalmod.item.ModItems;
import net.nebular.survivalmod.tags.ModTags;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import static net.minecraft.data.recipes.RecipeProvider.getConversionRecipeName;
import static net.minecraft.data.recipes.RecipeProvider.inventoryTrigger;
import static net.minecraft.world.level.block.Blocks.REDSTONE_LAMP;

public class ModPotionRecipeProvider extends FabricRecipeProvider {

    private HolderGetter<Item> items;

    public ModPotionRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                for(Item potion : List.of(Items.POTION, Items.SPLASH_POTION, Items.LINGERING_POTION)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Blocks.ICE.asItem(), ModPotions.SLIDING_POTION)
                            .save(output, SurvivalMod.MOD_ID + ":brewing/" + getItemName(potion) + "_awkward_ice");
                    BrewingRecipeBuilder.brewingMix(potion, ModPotions.SLIDING_POTION, Items.GLOWSTONE_DUST, ModPotions.STRONG_SLIDING_POTION)
                            .save(output, SurvivalMod.MOD_ID + ":brewing/" + getItemName(potion) + "_sliding_glowstone_dust");
                    BrewingRecipeBuilder.brewingMix(potion, ModPotions.SLIDING_POTION, Items.REDSTONE, ModPotions.LONG_SLIDING_POTION)
                            .save(output, SurvivalMod.MOD_ID + ":brewing/" + getItemName(potion) + "_sliding_redstone_dust");

                    BrewingRecipeBuilder.brewingMix(potion, ModPotions.HASTE_POTION, Items.NAUTILUS_SHELL, ModPotions.WATER_MINER_POTION)
                            .save(output, SurvivalMod.MOD_ID + ":brewing/" + getItemName(potion) + "_haste_nautilus_shell");
                    BrewingRecipeBuilder.brewingMix(potion, ModPotions.WATER_MINER_POTION, Items.GLOWSTONE_DUST, ModPotions.STRONG_WATER_MINER_POTION)
                            .save(output, SurvivalMod.MOD_ID + ":brewing/" + getItemName(potion) + "_water_miner_glowstone_dust");
                    BrewingRecipeBuilder.brewingMix(potion, ModPotions.WATER_MINER_POTION, Items.REDSTONE, ModPotions.LONG_WATER_MINER_POTION)
                            .save(output, SurvivalMod.MOD_ID + ":brewing/" + getItemName(potion) + "_water_miner_redstone_dust");

                    BrewingRecipeBuilder.brewingMix(potion, Potions.SLOW_FALLING, Items.FERMENTED_SPIDER_EYE, ModPotions.LEVITATION_POTION)
                            .save(output, SurvivalMod.MOD_ID + ":brewing/" + getItemName(potion) + "_slow_falling_fermented_spider_eye");
                    BrewingRecipeBuilder.brewingMix(potion, ModPotions.LEVITATION_POTION, Items.GLOWSTONE_DUST, ModPotions.STRONG_LEVITATION_POTION)
                            .save(output, SurvivalMod.MOD_ID + ":brewing/" + getItemName(potion) + "_levitation_glowstone_dust");
                    BrewingRecipeBuilder.brewingMix(potion, ModPotions.LEVITATION_POTION, Items.REDSTONE, ModPotions.LONG_LEVITATION_POTION)
                            .save(output, SurvivalMod.MOD_ID + ":brewing/" + getItemName(potion) + "_levitation_redstone_dust");

                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.IRON_NUGGET, ModPotions.HASTE_POTION)
                            .save(output, SurvivalMod.MOD_ID + ":brewing/" + getItemName(potion) + "_awkward_iron_nugger");
                    BrewingRecipeBuilder.brewingMix(potion, ModPotions.LEVITATION_POTION, Items.GLOWSTONE_DUST, ModPotions.STRONG_HASTE_POTION)
                            .save(output, SurvivalMod.MOD_ID + ":brewing/" + getItemName(potion) + "_haste_glowstone_dust");
                    BrewingRecipeBuilder.brewingMix(potion, ModPotions.LEVITATION_POTION, Items.REDSTONE, ModPotions.LONG_HASTE_POTION)
                            .save(output, SurvivalMod.MOD_ID + ":brewing/" + getItemName(potion) + "_haste_redstone_dust");
                }
            }
        };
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
        return "Survival-Mod Potion Recipes";
    }
}
