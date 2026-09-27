package net.nebular.survivalmod.menu;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.MenuType;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.menu.custom.BrewingCauldronMenu;

public class ModMenuTypes {
    public static final MenuType<BrewingCauldronMenu> BREWING_CAULDRON_MENU =
            Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "brewing_cauldron_menu"),
                    new ExtendedMenuType<>(BrewingCauldronMenu::new, BlockPos.STREAM_CODEC));

    public static void registerModMenuTypes() {
        SurvivalMod.LOGGER.info("Registering ModMenuTypes for " + SurvivalMod.MOD_ID);
    }
}
