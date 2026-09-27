package net.nebular.survivalmod;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;
import net.nebular.survivalmod.components.ModComponents;
import net.nebular.survivalmod.menu.ModMenuTypes;
import net.nebular.survivalmod.menu.custom.BrewingCauldronScreen;

public class SurvivalModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MenuScreens.register(ModMenuTypes.BREWING_CAULDRON_MENU, BrewingCauldronScreen::new);

    }
}
