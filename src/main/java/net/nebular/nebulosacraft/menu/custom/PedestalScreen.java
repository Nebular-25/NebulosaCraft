package net.nebular.nebulosacraft.menu.custom;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.nebular.nebulosacraft.NebulosaCraft;

public class PedestalScreen extends AbstractContainerScreen<PedestalMenu> {
    private static final Identifier GUI_TEXTURE =
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID,"textures/gui/pedestal/pedestal_gui.png");
    private static final Identifier PROGRESS_TEXTURE =
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID,"textures/gui/pedestal/pedestal_progress.png");
    private static final Identifier DUST_TEXTURE =
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID,"textures/gui/pedestal/pedestal_dust.png");

    public PedestalScreen(PedestalMenu menu, Inventory inventory, Component title) {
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
        renderMana(graphics, x, y);
    }

    private void renderProgressArrow(GuiGraphicsExtractor guiGraphics, int x, int y) {
        if(menu.isCrafting()) {
            guiGraphics.blit(RenderPipelines.GUI_TEXTURED, PROGRESS_TEXTURE,
                    x + 74, y + 11,
                    0, 0,
                    menu.getScaledProgress(), 64,
                    64, 64);
        }
    }

    private void renderMana(GuiGraphicsExtractor guiGraphics, int x, int y) {
            guiGraphics.blit(RenderPipelines.GUI_TEXTURED, DUST_TEXTURE,
                    x + 53, y + 68 - menu.getScaledDust(),
                    0, 51 - menu.getScaledDust(),
                    5, menu.getScaledDust(),
                    5, 51);
    }
}
