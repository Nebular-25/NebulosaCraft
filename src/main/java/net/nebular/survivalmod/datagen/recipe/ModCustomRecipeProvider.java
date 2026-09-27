package net.nebular.survivalmod.datagen.recipe;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.core.*;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.nebular.survivalmod.datagen.recipe.custom.BrewingCauldronRecipeBuilder;
import org.jetbrains.annotations.NotNull;


import java.awt.*;
import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

import static net.minecraft.data.recipes.RecipeProvider.inventoryTrigger;

public class ModCustomRecipeProvider extends FabricRecipeProvider {

    private HolderGetter<@NotNull Item> items;

    public ModCustomRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NotNull RecipeProvider createRecipeProvider(HolderLookup.@NotNull Provider registries, @NotNull RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                makePotionRecipes(Potions.WATER, Items.GOLD_NUGGET, Items.GOLD_INGOT, Items.GOLD_BLOCK, 5, 1800, MobEffects.HASTE, output);
                makePotionRecipes(Potions.SLOW_FALLING, Items.FERMENTED_SPIDER_EYE, Items.PHANTOM_MEMBRANE, Items.SHULKER_SHELL, 5, 200,MobEffects.LEVITATION, output);
            }
        };
    }

    // makePotionRecipes(Potions.WATER, Items.IRON_NUGGET, 10, MobEffects.HASTE, output);


    private void makePotionRecipes(Holder<Potion> potion, ItemLike firstIngredient, ItemLike secondIngredient, ItemLike thirdIngredient, int amplifier, int startTime ,Holder<@NotNull MobEffect> effect, RecipeOutput output) {
        for (int a = 0; a < amplifier; a++) {
            ItemLike ingredient;
            if (a < Math.round((float) amplifier / 3)) {
                ingredient = firstIngredient;
            } else if (a < Math.round(((float) amplifier / 3) * 2)) {
                ingredient = secondIngredient;
            } else {
                ingredient = thirdIngredient;
            }

            String nameWithoutSpace;
            if(effect.getRegisteredName().contains("minecraft:")){
                nameWithoutSpace = Arrays.stream(effect.getRegisteredName().split("minecraft:")).toList().getLast();
            }else{
                nameWithoutSpace = Arrays.stream(effect.getRegisteredName().split("survival-mod:")).toList().getLast();
            }

            String name = nameWithoutSpace + a;

            MobEffectInstance effectInstance = new MobEffectInstance(effect, startTime, a);
            ItemStackTemplate result = new ItemStackTemplate(Items.POTION, DataComponentPatch.builder().set(
                    DataComponents.POTION_CONTENTS, PotionContents.EMPTY.withEffectAdded(effectInstance)).build());
            ItemStackTemplate potionItem;
            if (a > 0) {
                MobEffectInstance potionEffect = new MobEffectInstance(effect, startTime, a - 1);
                potionItem = getPotion(PotionContents.EMPTY.withEffectAdded(potionEffect), effect);
            } else {
                potionItem = getPotion(new PotionContents(potion), effect);
            }

            BrewingCauldronRecipeBuilder.brewingCauldronRecipe(RecipeCategory.MISC, potionItem, Ingredient.of(ingredient), a, 1, result)
                    .unlockedBy(nameWithoutSpace, has(ingredient))
                    .save(output, "survival-mod:" + name + "_from_brewing");
        }
        for (int d = 1; d < 11; d++) {
            ItemLike ingredient;
            if (d - 1 < Math.round((float) amplifier / 2)) {
                ingredient = Items.REDSTONE;
            } else {
                ingredient = Items.REDSTONE_BLOCK;
            }

            String nameWithoutSpace;
            if(effect.getRegisteredName().contains("minecraft:")){
                nameWithoutSpace = Arrays.stream(effect.getRegisteredName().split("minecraft:")).toList().getLast();
            }else{
                nameWithoutSpace = Arrays.stream(effect.getRegisteredName().split("survival-mod:")).toList().getLast();
            }

                String name = (startTime * d) / 20 + nameWithoutSpace;

            MobEffectInstance effectInstance = new MobEffectInstance(effect, startTime * d, 0);
            ItemStackTemplate result = new ItemStackTemplate(Items.POTION, DataComponentPatch.builder().set(
                    DataComponents.POTION_CONTENTS, PotionContents.EMPTY.withEffectAdded(effectInstance)).build());
            ItemStackTemplate potionItem;
            MobEffectInstance potionEffect = new MobEffectInstance(effect, startTime * (d - 1), 0);
            potionItem = getPotion(PotionContents.EMPTY.withEffectAdded(potionEffect), effect);

            BrewingCauldronRecipeBuilder.brewingCauldronRecipe(RecipeCategory.MISC, potionItem, Ingredient.of(ingredient), 0, d, result)
                    .unlockedBy(nameWithoutSpace, has(ingredient))
                    .save(output, "survival-mod:" + name + "_from_brewing");
        }
    }

    public static String getHasName(final ItemLike baseBlock) {
        return "has_" + getItemName(baseBlock);
    }

    public static ItemStackTemplate getPotion(PotionContents contents, Holder<@NotNull MobEffect> effect){
        String nameWithoutSpace;
        if(effect.getRegisteredName().contains("minecraft:")){
            nameWithoutSpace = Arrays.stream(effect.getRegisteredName().split("minecraft:")).toList().getLast();
        }else{
            nameWithoutSpace = Arrays.stream(effect.getRegisteredName().split("survival-mod:")).toList().getLast();
        }

        return new ItemStackTemplate(Items.POTION, DataComponentPatch.builder().set(
                        DataComponents.POTION_CONTENTS, contents)
                .set(DataComponents.ITEM_NAME, Component.literal("Potion of " + nameWithoutSpace))
                .build());
    }

    public static String getItemName(final ItemLike itemLike) {
        return BuiltInRegistries.ITEM.getKey(itemLike.asItem()).getPath();
    }

    public Criterion<?> has(final ItemLike item) {
        return inventoryTrigger(ItemPredicate.Builder.item().of(this.items, item));
    }

    @Override
    public @NotNull String getName() {
        return "Survival-Mod Custom Recipes";
    }
}
