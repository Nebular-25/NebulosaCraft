package net.nebular.survivalmod.components;

import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.nebular.survivalmod.SurvivalMod;

public class ModComponents {
    public static void registerModComponents() {
        SurvivalMod.LOGGER.info("Registering Components for " + SurvivalMod.MOD_ID);
    }
    public static final DataComponentType<String> MAGIC_SCROLL_SPELL = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "spell"),
            DataComponentType.<String>builder().persistent(Codec.STRING).build()
    );
    public static final DataComponentType<Integer> MAGIC_SCROLL_MANA_COST = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "mana_cost"),
            DataComponentType.<Integer>builder().persistent(Codec.INT).build()
    );
    public static final DataComponentType<Integer> MAGIC_SCROLL_SPELL_LEVEL = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "spell_level"),
            DataComponentType.<Integer>builder().persistent(Codec.INT).build()
    );
}
