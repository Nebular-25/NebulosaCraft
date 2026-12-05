package net.nebular.nebulosacraft.compat;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.block.ModBlocks;
import net.nebular.nebulosacraft.datagen.recipe.custom.PedestalRecipe;
import org.jetbrains.annotations.Nullable;

public class PedestalRecipeCategory implements IRecipeCategory<RecipeHolder<PedestalRecipe>> {
    public static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID,
            "textures/gui/pedestal/pedestal_gui_jei.png");
    private final IDrawable icon;
    private final IDrawable overlay;

    public PedestalRecipeCategory(IGuiHelper helper) {
        this.overlay = helper.createDrawable(TEXTURE,0 ,0, 176, 85);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(ModBlocks.PEDESTAL));
    }

    @Override
    public IRecipeType<RecipeHolder<PedestalRecipe>> getRecipeType() {
        return ModJeiRecipeTypes.PEDESTAL;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("block.nebulosa-craft.pedestal");
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<PedestalRecipe> recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.OUTPUT, 98, 35).add(recipe.value().output());
        builder.addSlot(RecipeIngredientRole.INPUT, 98, 5).add(recipe.value().input_top());
        builder.addSlot(RecipeIngredientRole.INPUT, 74, 11).add(recipe.value().input_top_left());
        builder.addSlot(RecipeIngredientRole.INPUT, 68, 35).add(recipe.value().input_left());
        builder.addSlot(RecipeIngredientRole.INPUT, 74, 59).add(recipe.value().input_bottom_left());
        builder.addSlot(RecipeIngredientRole.INPUT, 98, 65).add(recipe.value().input_bottom());
        builder.addSlot(RecipeIngredientRole.INPUT, 122, 59).add(recipe.value().input_bottom_right());
        builder.addSlot(RecipeIngredientRole.INPUT, 128, 35).add(recipe.value().input_right());
        builder.addSlot(RecipeIngredientRole.INPUT, 122, 11).add(recipe.value().input_top_right());
    }

    @Override
    public void draw(RecipeHolder<PedestalRecipe> recipe, IRecipeSlotsView recipeSlotsView, GuiGraphicsExtractor guiGraphics, double mouseX, double mouseY) {
        this.overlay.draw(guiGraphics, 0, 0);
    }

    @Override
    public int getWidth() {
        return 176;
    }

    @Override
    public int getHeight() {
        return 85;
    }
}
