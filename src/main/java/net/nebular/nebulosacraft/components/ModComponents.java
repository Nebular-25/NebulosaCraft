package net.nebular.nebulosacraft.components;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.nebular.nebulosacraft.NebulosaCraft;
import org.jetbrains.annotations.NotNull;

public class ModComponents {
    public static void registerModComponents() {
        NebulosaCraft.LOGGER.info("Registering Components for " + NebulosaCraft.MOD_ID);
    }
    public static final DataComponentType<@NotNull WarpStoneComponent> WarpStoneData = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "warpstone_data"),
            DataComponentType.<WarpStoneComponent>builder().persistent(WarpStoneComponent.CODEC).build()
    );
}
