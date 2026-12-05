package net.nebular.nebulosacraft.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.*;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.block.ModBlocks;
import net.nebular.nebulosacraft.entity.ModEntities;
import net.nebular.nebulosacraft.food.ModFoods;
import net.nebular.nebulosacraft.item.custom.RottenTomato;
import net.nebular.nebulosacraft.item.custom.WarpCompass;
import net.nebular.nebulosacraft.sound.ModJukeboxSongsProvider;

import java.util.function.Function;

import static net.minecraft.world.item.Items.GLASS_BOTTLE;

public class ModItems {
    public static final Item CHROMERITE_INGOT = registerItem("chromerite_ingot", Item::new);
    public static final Item CHROMERITE_DUST = registerItem("chromerite_dust", Item::new);
    public static final Item AMETHYST_DUST = registerItem("amethyst_dust", properties -> new Item(properties.food(ModFoods.AMETHYST_DUST, ModFoods.AMETHYST_DUST_CONSUMABLE)));
    public static final Item ECHORTIE_SCRAP = registerItem("echorite_scrap", properties -> new Item(properties.fireResistant()));
    public static final Item ECHO_DIAMOND = registerItem("echo_diamond", properties -> new Item(properties.fireResistant()));

    public static final Item ECHORITE_HELMET = registerItem("echorite_helmet", properties -> new Item(
            properties.humanoidArmor(ModArmorMaterial.ECHORITE_ARMOR_MATERIAL, ArmorType.HELMET).fireResistant()));
    public static final Item ECHORITE_CHESTPLATE = registerItem("echorite_chestplate", properties -> new Item(
            properties.humanoidArmor(ModArmorMaterial.ECHORITE_ARMOR_MATERIAL, ArmorType.CHESTPLATE).fireResistant()));
    public static final Item ECHORITE_LEGGINGS = registerItem("echorite_leggings", properties -> new Item(
            properties.humanoidArmor(ModArmorMaterial.ECHORITE_ARMOR_MATERIAL, ArmorType.LEGGINGS).fireResistant()));
    public static final Item ECHORITE_BOOTS = registerItem("echorite_boots", properties -> new Item(
            properties.humanoidArmor(ModArmorMaterial.ECHORITE_ARMOR_MATERIAL, ArmorType.BOOTS).fireResistant()));

    public static final Item ECHORITE_AXE = registerItem("echorite_axe", properties -> new Item(
            properties.axe(ModToolMaterial.ECHORITE, 6, -2).fireResistant()));
    public static final Item ECHORITE_HOE = registerItem("echorite_hoe", properties -> new Item(
            properties.hoe(ModToolMaterial.ECHORITE, -4, 0).fireResistant()));
    public static final Item ECHORITE_SHOVEL = registerItem("echorite_shovel", properties -> new Item(
            properties.shovel(ModToolMaterial.ECHORITE, 2, -2).fireResistant()));
    public static final Item ECHORITE_PICKAXE = registerItem("echorite_pickaxe", properties -> new Item(
            properties.pickaxe(ModToolMaterial.ECHORITE, 2, -2).fireResistant()));
    public static final Item ECHORITE_SPEAR = registerItem("echorite_spear", properties -> new Item(
            properties.spear(ModToolMaterial.ECHORITE, 1.15F, 1.5F, 0.2F, 5F,
                    13F, 5F, 5.5F, 8F, 4.6F).fireResistant()));
    public static final Item ECHORITE_SWORD = registerItem("echorite_sword", properties -> new Item(
            properties.sword(ModToolMaterial.ECHORITE, 4, -2).fireResistant()));


    public static final Item BASIC_INK = registerItem("basic_ink", properties -> new Item(properties.food(ModFoods.INK, ModFoods.INK_CONSUMABLE).usingConvertsTo(GLASS_BOTTLE).stacksTo(16).rarity(Rarity.COMMON)));
    public static final Item UNCOMMEN_INK = registerItem("uncommen_ink", properties -> new Item(properties.food(ModFoods.INK, ModFoods.INK_CONSUMABLE).usingConvertsTo(GLASS_BOTTLE).stacksTo(16).rarity(Rarity.UNCOMMON)));
    public static final Item GLOW_INK = registerItem("glow_ink", properties -> new Item(properties.food(ModFoods.INK, ModFoods.INK_CONSUMABLE).usingConvertsTo(GLASS_BOTTLE).stacksTo(16).rarity(Rarity.RARE)));
    public static final Item EPIC_INK = registerItem("epic_ink", properties -> new Item(properties.food(ModFoods.INK, ModFoods.INK_CONSUMABLE).usingConvertsTo(GLASS_BOTTLE).stacksTo(16).rarity(Rarity.EPIC)));
    public static final Item PERFECT_INK = registerItem("perfect_ink", properties -> new Item(properties.food(ModFoods.INK, ModFoods.INK_CONSUMABLE).usingConvertsTo(GLASS_BOTTLE).stacksTo(16).rarity(Rarity.EPIC)));

    public static final Item GLOW_LEAF = registerItem("glow_leaf", properties -> new Item(properties.food(ModFoods.GLOW_LEAF, ModFoods.GLOW_LEAF_CONSUMABLE).compostable(ContextIntProviders.COMPOSTABLE_LOW).cookingFuel(ContextIntProviders.COOKING_TIME_ROOTS)));
    public static final Item SPLENDOR_BERRIES = registerItem("splendor_berries", properties -> new Item(properties.food(ModFoods.SPLENDOR_BERRIES).compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM)));
    public static final Item TOMATO = registerItem("tomato", properties -> new Item(properties.food(ModFoods.TOMATO).compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)));
    public static final Item ROTTEN_TOMATO = registerItem("rotten_tomato", properties -> new RottenTomato(properties.compostable(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH)));
    public static final Item TOMATO_SEEDS = registerItem("tomato_seeds", properties -> new BlockItem(ModBlocks.TOMATO_CROP, properties.useItemDescriptionPrefix().compostable(ContextIntProviders.COMPOSTABLE_LOW)));
    public static final Item TOMATO_SOUP = registerItem("tomato_soup", properties -> new Item(properties.stacksTo(1).usingConvertsTo(Items.BOWL).food(ModFoods.TOMATO_SOUP, ModFoods.TOMATO_SOUP_CONSUMABLE)));
    public static final Item ECHORITE_APPLE = registerItem("echorite_apple", properties -> new Item(properties.food(Foods.ENCHANTED_GOLDEN_APPLE, ModFoods.ECHORITE_APPLE_CONSUMABLE)));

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
    public static final Item SKY_MUSIC_DISC = registerItem("music_disc_sky", properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongsProvider.SKY_KEY).stacksTo(1).rarity(Rarity.UNCOMMON)));

    public static final Item LEVABO_SPAWN_EGG = registerItem("levabo_spawn_egg",
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.LEVABO)));

    public static ResourceKey<Item> getRK(Item item){
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
            return Registry.register(BuiltInRegistries.ITEM,
                    Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name),
                    function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name)))));
    }
}
