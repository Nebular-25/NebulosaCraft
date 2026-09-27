package net.nebular.survivalmod.menu.custom;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.nebular.survivalmod.SurvivalMod;

public class BrewingCauldronScreen extends AbstractContainerScreen<BrewingCauldronMenu> {
    private static final Identifier GUI_TEXTURE =
            Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID,"textures/gui/brewing_cauldron/brewing_cauldron_gui.png");
    private static final Identifier ARROW_TEXTURE =
            Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID,"textures/gui/brewing_cauldron/brewing_cauldron_progress.png");
    private static final Identifier HEAT_TEXTURE =
            Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID,"textures/gui/brewing_cauldron/brewing_cauldron_heat.png");
    private static final Identifier WATER_TEXTURE =
            Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID,"textures/gui/brewing_cauldron/brewing_cauldron_water.png");


    public BrewingCauldronScreen(BrewingCauldronMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractBackground(graphics, mouseX, mouseY, a);
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        graphics.blit(RenderPipelines.GUI_TEXTURED, GUI_TEXTURE, x, y, 0, 0,
                imageWidth, imageHeight, 256, 256);

        renderProgressArrow(graphics, x, y);
        renderHeat(graphics, x, y);
        renderWater(graphics, x, y);
    }

    private void renderProgressArrow(GuiGraphicsExtractor guiGraphics, int x, int y) {
        if(menu.isCrafting()) {
            guiGraphics.blit(RenderPipelines.GUI_TEXTURED, ARROW_TEXTURE,
                    x + 48 + 24 - menu.getScaledArrowProgress(), y + 37,
                    24 - menu.getScaledArrowProgress(), 0,
                    menu.getScaledArrowProgress(), 16,
                    24, 16);
        }
    }

    private void renderHeat(GuiGraphicsExtractor guiGraphics, int x, int y) {
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, HEAT_TEXTURE,
                x + 113, y + 16 + 55 - menu.getScaledHeatProgress(),
                0,55 - menu.getScaledHeatProgress(),
                6, menu.getScaledHeatProgress(),
                6, 55);
    }
    private void renderWater(GuiGraphicsExtractor guiGraphics, int x, int y) {
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, WATER_TEXTURE,
                x + 126, y + 16 + 55 - menu.getScaledWaterProgress(),
                0,55 - menu.getScaledWaterProgress(),
                6, menu.getScaledWaterProgress(),
                6, 55);
    }
}
