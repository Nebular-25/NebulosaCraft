package net.nebular.survivalmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.nebular.survivalmod.entity.ModEntities;
import net.nebular.survivalmod.entity.client.LevaboModel;
import net.nebular.survivalmod.entity.client.LevaboRenderer;
import net.nebular.survivalmod.entity.client.ModModelLayerLocation;
import net.nebular.survivalmod.menu.ModMenuTypes;
import net.nebular.survivalmod.menu.custom.PedestalScreen;

public class SurvivalModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MenuScreens.register(ModMenuTypes.PEDESTAL_MENU, PedestalScreen::new);

        ModelLayerRegistry.registerModelLayer(ModModelLayerLocation.LEVABO, LevaboModel::createBodyLayer);
        EntityRenderers.register(ModEntities.LEVABO, LevaboRenderer::new);
    }
}
