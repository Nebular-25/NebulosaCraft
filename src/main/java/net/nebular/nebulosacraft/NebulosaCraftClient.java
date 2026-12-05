package net.nebular.nebulosacraft;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.nebular.nebulosacraft.entity.ModEntities;
import net.nebular.nebulosacraft.entity.client.levabo.LevaboModel;
import net.nebular.nebulosacraft.entity.client.levabo.LevaboRenderer;
import net.nebular.nebulosacraft.entity.client.ModModelLayerLocation;
import net.nebular.nebulosacraft.keymapping.ModKeyMappings;
import net.nebular.nebulosacraft.menu.ModMenuTypes;
import net.nebular.nebulosacraft.menu.custom.PedestalScreen;

public class NebulosaCraftClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModKeyMappings.register();
        MenuScreens.register(ModMenuTypes.PEDESTAL_MENU, PedestalScreen::new);

        ModelLayerRegistry.registerModelLayer(ModModelLayerLocation.LEVABO, LevaboModel::createBodyLayer);
        EntityRenderers.register(ModEntities.LEVABO, LevaboRenderer::new);
    }
}
