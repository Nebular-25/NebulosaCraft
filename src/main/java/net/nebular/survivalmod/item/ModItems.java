package net.nebular.survivalmod.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.food.ModFoods;
import net.nebular.survivalmod.item.custom.IronCopperAlloy;

import java.util.function.Function;

public class ModItems {
    public static final Item CHROMERITE_INGOT = registerItem("chromerite_ingot", Item::new);
    public static final Item CHROMERITE_DUST = registerItem("chromerite_dust", Item::new);
    public static final Item IRON_AND_COPPER_INGOT = registerItem("iron_and_copper_ingot", properties -> new Item(properties.stacksTo(32)));
    public static final Item IRON_COPPER_ALLOY = registerItem("iron_copper_alloy", IronCopperAlloy::new);
    public static final Item GOLD_SHEET = registerItem("gold_sheet", Item::new);
    public static final Item COPPER_SHEET = registerItem("copper_sheet", Item::new);

    public static final Item BASIC_INK = registerItem("basic_ink", properties -> new Item(properties.food(ModFoods.INK, ModFoods.INK_CONSUMABLE).stacksTo(16).rarity(Rarity.COMMON)));
    public static final Item UNCOMMEN_INK = registerItem("uncommen_ink", properties -> new Item(properties.food(ModFoods.INK, ModFoods.INK_CONSUMABLE).stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final Item GLOW_INK = registerItem("glow_ink", properties -> new Item(properties.food(ModFoods.INK, ModFoods.INK_CONSUMABLE).stacksTo(16).rarity(Rarity.RARE)));
    public static final Item EPIC_INK = registerItem("epic_ink", properties -> new Item(properties.food(ModFoods.INK, ModFoods.INK_CONSUMABLE).stacksTo(16).rarity(Rarity.EPIC)));
    public static final Item PERFECT_INK = registerItem("perfect_ink", properties -> new Item(properties.food(ModFoods.INK, ModFoods.INK_CONSUMABLE).stacksTo(16).rarity(Rarity.EPIC)));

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
            fabricCreativeModeTabOutput.accept(CHROMERITE_DUST);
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
