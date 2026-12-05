package net.nebular.nebulosacraft.compat;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.fabricmc.fabric.api.client.recipe.v1.sync.ClientRecipeSynchronizedEvent;
import net.fabricmc.fabric.api.recipe.v1.sync.SynchronizedRecipes;
import net.fabricmc.fabric.impl.recipe.sync.SynchronizedRecipesImpl;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.block.ModBlocks;
import net.nebular.nebulosacraft.datagen.recipe.ModRecipes;
import net.nebular.nebulosacraft.menu.custom.PedestalScreen;

import java.util.List;

@JeiPlugin
public class JEIModPlugin implements IModPlugin {
        @Override
        public Identifier getPluginUid() {
            return Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "jei_plugin");
        }

        public static SynchronizedRecipes recipeMap = SynchronizedRecipesImpl.EMPTY;
        public JEIModPlugin() {
            ClientRecipeSynchronizedEvent.EVENT.register((client, recipes) -> recipeMap = recipes);
        }

        // From Occultism
        // Under MIT License
        @SuppressWarnings({"unchecked", "rawtypes"})
        private <I extends RecipeInput, T extends Recipe<I>> List<RecipeHolder<T>> getRecipes(SynchronizedRecipes recipeMap, RecipeType<T> type) {
            return (List) recipeMap.getAllOfType(type);
        }

        @Override
        public void registerCategories(IRecipeCategoryRegistration registration) {
            registration.addRecipeCategories(new PedestalRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        }

        @Override
        public void registerRecipes(IRecipeRegistration registration) {
            registration.addRecipes(ModJeiRecipeTypes.PEDESTAL, this.getRecipes(recipeMap,
                    ModRecipes.PEDESTAL_TYPE));
        }

        @Override
        public void registerGuiHandlers(IGuiHandlerRegistration registration) {
            registration.addRecipeClickArea(PedestalScreen.class, 45, 35, 16, 16,
                    ModJeiRecipeTypes.PEDESTAL);
        }

        @Override
        public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
            registration.addCraftingStation(ModJeiRecipeTypes.PEDESTAL, new ItemStack(ModBlocks.PEDESTAL.asItem()));
        }
}

