package net.nebular.survivalmod.datagen.recipe.custom;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.nebular.survivalmod.datagen.recipe.ModRecipes;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public record PedestalRecipe(Ingredient input_top, Ingredient input_top_left, Ingredient input_left,
                             Ingredient input_bottom_left, Ingredient input_bottom, Ingredient input_bottom_right,
                             Ingredient input_right, Ingredient input_top_right, ItemStackTemplate output) implements Recipe<PedestalRecipeInput> {
    public static final MapCodec<PedestalRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Ingredient.CODEC.fieldOf("top").forGetter(PedestalRecipe::input_top),
                    Ingredient.CODEC.fieldOf("top_left").forGetter(PedestalRecipe::input_top_left),
                    Ingredient.CODEC.fieldOf("left").forGetter(PedestalRecipe::input_left),
                    Ingredient.CODEC.fieldOf("bottom_left").forGetter(PedestalRecipe::input_bottom_left),
                    Ingredient.CODEC.fieldOf("bottom").forGetter(PedestalRecipe::input_bottom),
                    Ingredient.CODEC.fieldOf("bottom_right").forGetter(PedestalRecipe::input_bottom_right),
                    Ingredient.CODEC.fieldOf("right").forGetter(PedestalRecipe::input_right),
                    Ingredient.CODEC.fieldOf("top_right").forGetter(PedestalRecipe::input_top_right),
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(PedestalRecipe::output)
                    ).apply(instance, PedestalRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, PedestalRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    Ingredient.CONTENTS_STREAM_CODEC,
                    PedestalRecipe::input_top,
                    Ingredient.CONTENTS_STREAM_CODEC,
                    PedestalRecipe::input_top_left,
                    Ingredient.CONTENTS_STREAM_CODEC,
                    PedestalRecipe::input_left,
                    Ingredient.CONTENTS_STREAM_CODEC,
                    PedestalRecipe::input_bottom_left,
                    Ingredient.CONTENTS_STREAM_CODEC,
                    PedestalRecipe::input_bottom,
                    Ingredient.CONTENTS_STREAM_CODEC,
                    PedestalRecipe::input_bottom_right,
                    Ingredient.CONTENTS_STREAM_CODEC,
                    PedestalRecipe::input_right,
                    Ingredient.CONTENTS_STREAM_CODEC,
                    PedestalRecipe::input_top_right,
                    ItemStackTemplate.STREAM_CODEC,
                    PedestalRecipe::output,

                    PedestalRecipe::new);

    public Ingredient getIngredient(int index) {
        return switch (index) {
            case 0 -> input_top;
            case 1 -> input_top_left;
            case 2 -> input_left;
            case 3 -> input_bottom_left;
            case 4 -> input_bottom;
            case 5 -> input_bottom_right;
            case 6 -> input_right;
            case 7 -> input_top_right;
            default -> Ingredient.of(Items.AIR);
        };
    }

    @Override
    public boolean matches(PedestalRecipeInput input, Level level) {
        return false;
    }

    public boolean matchesRecipe(RecipeHolder<PedestalRecipe> recipe, PedestalRecipeInput input, @NotNull Level level) {
        if (level.isClientSide()){
            return false;
        }
        if(input.isEmpty()){
            return false;
        }
        boolean has_items = true;
        for(int i = 0; i < 8; i++) {
            if (!recipe.value().getIngredient(i).test(input.getItem(i))) {
                has_items = false;
                break;
            };
        }
        return has_items;
    }

    @Override
    public ItemStack assemble(PedestalRecipeInput input) {
        return output.create().copy();
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public boolean showNotification() {
        return true;
    }

    @Override
    public String group() {
        return "Pedestal";
    }

    @Override
    public RecipeSerializer<? extends Recipe<PedestalRecipeInput>> getSerializer() {
        return ModRecipes.PEDESTAL_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<PedestalRecipeInput>> getType() {
        return ModRecipes.PEDESTAL_TYPE;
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
