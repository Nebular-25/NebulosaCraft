package net.nebular.survivalmod.components;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.nebular.survivalmod.SurvivalMod;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ModComponents {
    public static void registerModComponents() {
        SurvivalMod.LOGGER.info("Registering Components for " + SurvivalMod.MOD_ID);
    }
    public static final DataComponentType<@NotNull WarpStoneComponent> WarpStoneData = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "warpstone_data"),
            DataComponentType.<WarpStoneComponent>builder().persistent(WarpStoneComponent.CODEC).build()
    );
    public static final DataComponentType<ConnectingComponent> ConnectingData = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "connecting_data"),
            DataComponentType.<ConnectingComponent>builder().persistent(ConnectingComponent.CODEC).build()
    );
}
