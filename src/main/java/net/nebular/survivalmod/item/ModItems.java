package net.nebular.survivalmod.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.food.ModFoods;
import net.nebular.survivalmod.item.custom.TestItem;
import net.nebular.survivalmod.item.custom.WarpCompass;
import net.nebular.survivalmod.sound.ModJukeboxSongsProvider;

import java.util.function.Function;

import static net.minecraft.world.item.Items.GLASS_BOTTLE;

public class ModItems {
    public static final Item CHROMERITE_INGOT = registerItem("chromerite_ingot", Item::new);
    public static final Item CHROMERITE_DUST = registerItem("chromerite_dust", Item::new);

    public static final Item ENDER_DRAGON_SCALE = registerItem("ender_dragon_scale", Item::new);
    public static final Item ENDER_DRAGON_TOOTH = registerItem("ender_dragon_tooth", Item::new);
    public static final Item ENDER_DRAGON_WING = registerItem("ender_dragon_wing", Item::new);

    public static final Item BASIC_INK = registerItem("basic_ink", properties -> new Item(properties.food(ModFoods.INK, ModFoods.INK_CONSUMABLE).usingConvertsTo(GLASS_BOTTLE).stacksTo(16).rarity(Rarity.COMMON)));
    public static final Item UNCOMMEN_INK = registerItem("uncommen_ink", properties -> new Item(properties.food(ModFoods.INK, ModFoods.INK_CONSUMABLE).usingConvertsTo(GLASS_BOTTLE).stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final Item GLOW_INK = registerItem("glow_ink", properties -> new Item(properties.food(ModFoods.INK, ModFoods.INK_CONSUMABLE).usingConvertsTo(GLASS_BOTTLE).stacksTo(16).rarity(Rarity.RARE)));
    public static final Item EPIC_INK = registerItem("epic_ink", properties -> new Item(properties.food(ModFoods.INK, ModFoods.INK_CONSUMABLE).usingConvertsTo(GLASS_BOTTLE).stacksTo(16).rarity(Rarity.EPIC)));
    public static final Item PERFECT_INK = registerItem("perfect_ink", properties -> new Item(properties.food(ModFoods.INK, ModFoods.INK_CONSUMABLE).usingConvertsTo(GLASS_BOTTLE).stacksTo(16).rarity(Rarity.EPIC)));

    public static final Item GLOW_LEAF = registerItem("glow_leaf", properties -> new Item(properties.food(ModFoods.GLOW_LEAF, ModFoods.GLOW_LEAF_CONSUMABLE)));
    public static final Item SPLENDOR_BERRIES = registerItem("splendor_berries", properties -> new Item(properties.food(ModFoods.SPLENDOR_BERRIES)));
    public static final Item TOMATO = registerItem("tomato", properties -> new Item(properties.food(ModFoods.TOMATO)));
    public static final Item ROTTEN_TOMATO = registerItem("rotten_tomato", properties -> new Item(properties.food(ModFoods.TOMATO, ModFoods.ROTTEN_TOMATO_CONSUMABLE)));
    public static final Item TOMATO_SEEDS = registerItem("tomato_seeds", properties -> new BlockItem(ModBlocks.TOMATO_CROP, properties.useItemDescriptionPrefix()));
    public static final Item TOMATO_SOUP = registerItem("tomato_soup", properties -> new Item(properties.stacksTo(1).usingConvertsTo(Items.BOWL).food(ModFoods.TOMATO_SOUP, ModFoods.TOMATO_SOUP_CONSUMABLE)));

    public static final Item TEST_ITEM = registerItem("test_item", properties -> new TestItem(properties.stacksTo(1)));

    public static final Item WARP_COMPASS = registerItem("warp_compass", properties -> new WarpCompass(properties.stacksTo(1).useCooldown(5)));

    public static final Item DISTANT_LIGHT_MUSIC_DISC = registerItem("music_disc_distant_light", properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongsProvider.DISTANT_LIGHT_KEY).stacksTo(1).rarity(Rarity.RARE)));
    public static final Item WANDERING_FOR_DAYS_MUSIC_DISC = registerItem("music_disc_wandering_for_days", properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongsProvider.WANDERING_FOR_DAYS_KEY).stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final Item SNOW_FIELD_MUSIC_DISC = registerItem("music_disc_snow_field", properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongsProvider.SNOW_FIELD_KEY).stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final Item BEGINNING_MUSIC_DISC = registerItem("music_disc_beginning", properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongsProvider.BEGINNING_KEY).stacksTo(1).rarity(Rarity.EPIC)));
    public static final Item GILDED_MUSIC_DISC = registerItem("music_disc_gilded", properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongsProvider.GILDED_KEY).stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final Item LILY_PAD_MUSIC_DISC = registerItem("music_disc_lily_pad", properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongsProvider.LILY_PAD_KEY).stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final Item ANCIENT_MUSIC_DISC = registerItem("music_disc_ancient", properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongsProvider.ANCIENT_KEY).stacksTo(1).rarity(Rarity.EPIC)));
    public static final Item WITHERED_MUSIC_DISC = registerItem("music_disc_withered", properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongsProvider.WITHERED_KEY).stacksTo(1).rarity(Rarity.EPIC)));
    public static final Item MELTING_MUSIC_DISC = registerItem("music_disc_melting", properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongsProvider.MELTING_KEY).stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final Item BOUND_MUSIC_DISC = registerItem("music_disc_bound", properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongsProvider.BOUND_KEY).stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final Item VOID_MUSIC_DISC = registerItem("music_disc_void", properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongsProvider.VOID_KEY).stacksTo(1).rarity(Rarity.RARE)));
    public static final Item CLAWS_MUSIC_DISC = registerItem("music_disc_claws", properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongsProvider.CLAWS_KEY).stacksTo(1).rarity(Rarity.EPIC)));

    public static ResourceKey<Item> getRK(Item item){
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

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
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(GLOW_LEAF);
        } );
    }
}
