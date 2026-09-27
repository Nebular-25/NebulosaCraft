package net.nebular.survivalmod.datagen.recipe.custom;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.nebular.survivalmod.datagen.recipe.ModRecipes;

import java.util.Objects;

public record BrewingCauldronRecipe(ItemStackTemplate inputItem, Ingredient ingredient, int heat, int water, ItemStackTemplate output) implements Recipe<BrewingCauldronRecipeInput> {
    public static final MapCodec<BrewingCauldronRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    ItemStackTemplate.CODEC.fieldOf("input").forGetter(BrewingCauldronRecipe::inputItem),
                    Ingredient.CODEC.fieldOf("ingredient").forGetter(BrewingCauldronRecipe::ingredient),
                    Codec.INT.fieldOf("heat").forGetter(BrewingCauldronRecipe::heat),
                    Codec.INT.fieldOf("water").forGetter(BrewingCauldronRecipe::water),
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(BrewingCauldronRecipe::output)

                    ).apply(instance, BrewingCauldronRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, BrewingCauldronRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    ItemStackTemplate.STREAM_CODEC,
                    BrewingCauldronRecipe::inputItem,

                    Ingredient.CONTENTS_STREAM_CODEC,
                    BrewingCauldronRecipe::ingredient,

                    ByteBufCodecs.INT,
                    BrewingCauldronRecipe::heat,

                    ByteBufCodecs.INT,
                    BrewingCauldronRecipe::water,

                    ItemStackTemplate.STREAM_CODEC,
                    BrewingCauldronRecipe::output,


                    BrewingCauldronRecipe::new);

    @Override
    public boolean matches(BrewingCauldronRecipeInput input, Level level) {
        if (level.isClientSide()){
            return false;
        }
        if (!inputItem.create().has(DataComponents.POTION_CONTENTS) || !input.getItem(0).has(DataComponents.POTION_CONTENTS)){
            return false;
        }
        return inputItem.create().get(DataComponents.POTION_CONTENTS).customEffects()
                .equals(input.getItem(0).get(DataComponents.POTION_CONTENTS).customEffects()) &&
                ingredient.test(input.getIngredient());
    }

    @Override
    public ItemStack assemble(BrewingCauldronRecipeInput input) {
        return output.create().copy();
    }

    @Override
    public boolean showNotification() {
        return true;
    }

    @Override
    public String group() {
        return "CauldronBrewing";
    }

    @Override
    public RecipeSerializer<? extends Recipe<BrewingCauldronRecipeInput>> getSerializer() {
        return ModRecipes.BREWING_CAULDRON_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<BrewingCauldronRecipeInput>> getType() {
        return ModRecipes.BREWING_CAULDRON_TYPE;
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }
}
