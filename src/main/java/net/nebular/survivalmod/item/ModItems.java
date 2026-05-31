package net.nebular.survivalmod.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.food.ModFoods;
import net.nebular.survivalmod.item.custom.*;

import java.util.function.Function;

public class ModItems {
    public static final Item CHROMERITE_INGOT = registerItem("chromerite_ingot", Item::new);
    public static final Item RAW_CHROMERITE = registerItem("raw_chromerite", Item::new);

    public static final Item MAGIC_SCROLL = registerItem("magic_scroll", properties -> new MagicScroll(properties.stacksTo(1).durability(1)));

    public static final Item STAR_BERRY = registerItem("star_berry", properties -> new Item(properties.food(ModFoods.STAR_BERRY, ModFoods.STAR_BERRY_CONSUMABLE)));
    public static final Item STAR_BERRY_SEEDS = registerItem("star_berry_seeds", Item::new);
    public static final Item GLOW_LEAF = registerItem("glow_leaf", properties -> new Item(properties.food(ModFoods.GLOW_LEAF, ModFoods.GLOW_LEAF_CONSUMABLE)));

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM,
                Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, name)))));
    }

    public static void registerModItems() {
        SurvivalMod.LOGGER.info("Registering Mod Items for " + SurvivalMod.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(CHROMERITE_INGOT);
            fabricCreativeModeTabOutput.accept(RAW_CHROMERITE);
        } );
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(fabricCreativeModeTabOutput -> {
        } );
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(STAR_BERRY_SEEDS);
        } );
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(STAR_BERRY);
            fabricCreativeModeTabOutput.accept(GLOW_LEAF);
        } );
    }
}
