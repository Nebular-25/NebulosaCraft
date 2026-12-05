package net.nebular.nebulosacraft.menu;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.MenuType;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.menu.custom.PedestalMenu;

public class ModMenuTypes {
    public static final MenuType<PedestalMenu> PEDESTAL_MENU =
            Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "pedestal_menu"),
                    new ExtendedMenuType<>(PedestalMenu::new, BlockPos.STREAM_CODEC));

    public static void registerModMenuTypes() {
        NebulosaCraft.LOGGER.info("Registering ModMenuTypes for " + NebulosaCraft.MOD_ID);
    }
}
