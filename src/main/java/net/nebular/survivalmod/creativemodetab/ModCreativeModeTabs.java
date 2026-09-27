package net.nebular.survivalmod.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.item.ModItems;

public class ModCreativeModeTabs {

    private static final CreativeModeTab CHROMERITE_ITEMS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "chromerite_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.CHROMERITE_INGOT))
                    .title(Component.translatable("creativemodetab.survival-mod.chromerite_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.CHROMERITE_INGOT);
                        output.accept(ModItems.CHROMERITE_DUST);

                        output.accept(ModItems.ENDER_DRAGON_SCALE);
                        output.accept(ModItems.ENDER_DRAGON_TOOTH);
                        output.accept(ModItems.ENDER_DRAGON_WING);

                        output.accept(ModItems.ENDER_DRAGON_HELMET);
                        output.accept(ModItems.ENDER_DRAGON_CHESTPLATE);
                        output.accept(ModItems.ENDER_DRAGON_LEGGINGS);
                        output.accept(ModItems.ENDER_DRAGON_BOOTS);

                        output.accept(ModItems.BASIC_INK);
                        output.accept(ModItems.UNCOMMEN_INK);
                        output.accept(ModItems.GLOW_INK);
                        output.accept(ModItems.EPIC_INK);
                        output.accept(ModItems.PERFECT_INK);

                        output.accept(ModItems.CHROMERITE_DUSTED_STICK);

                        output.accept(ModItems.WARP_COMPASS);

                        output.accept(ModItems.WANDERING_FOR_DAYS_MUSIC_DISC);
                        output.accept(ModItems.SNOW_FIELD_MUSIC_DISC);
                        output.accept(ModItems.LILY_PAD_MUSIC_DISC);
                        output.accept(ModItems.ANCIENT_MUSIC_DISC);
                        output.accept(ModItems.GILDED_MUSIC_DISC);
                        output.accept(ModItems.WITHERED_MUSIC_DISC);
                        output.accept(ModItems.MELTING_MUSIC_DISC);
                        output.accept(ModItems.BOUND_MUSIC_DISC);
                        output.accept(ModItems.DISTANT_LIGHT_MUSIC_DISC);
                        output.accept(ModItems.BEGINNING_MUSIC_DISC);
                        output.accept(ModItems.VOID_MUSIC_DISC);
                        output.accept(ModItems.CLAWS_MUSIC_DISC);
                    })

                    .build());

    private static final CreativeModeTab CHROMERITE_FOODS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "chromerite_foods"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.SPLENDOR_BERRIES))
                    .title(Component.translatable("creativemodetab.survival-mod.chromerite_foods"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.WILD_CROP);
                        output.accept(ModItems.GLOW_LEAF);
                        output.accept(ModItems.SPLENDOR_BERRIES);
                        output.accept(ModItems.TOMATO_SEEDS);
                        output.accept(ModItems.TOMATO);
                        output.accept(ModItems.ROTTEN_TOMATO);
                        output.accept(ModItems.TOMATO_SOUP);
                    })

                    .build());

    private static final CreativeModeTab CHROMERITE_BLOCKS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "chromerite_blocks"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.CHISELED_DRAGON_SANDSTONE))
                    .title(Component.translatable("creativemodetab.survival-mod.chromerite_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.CHROMERITE_ORE);
                        output.accept(ModBlocks.CHROMERITE_DEEPSLATE_ORE);
                        output.accept(ModBlocks.CHROMERITE_BLOCK);
                        output.accept(ModBlocks.CHROMERITE_BRICKS);

                        output.accept(ModBlocks.ARCANE_LEAVES);
                        output.accept(ModBlocks.ARCANE_SAPLING);
                        output.accept(ModBlocks.ARCANE_LOG);
                        output.accept(ModBlocks.ARCANE_WOOD);
                        output.accept(ModBlocks.STRIPPED_ARCANE_LOG);
                        output.accept(ModBlocks.STRIPPED_ARCANE_WOOD);
                        output.accept(ModBlocks.ARCANE_PLANKS);
                        output.accept(ModBlocks.ARCANE_STAIRS);
                        output.accept(ModBlocks.ARCANE_SLAB);
                        output.accept(ModBlocks.ARCANE_BUTTON);
                        output.accept(ModBlocks.ARCANE_PRESSURE_PLATE);
                        output.accept(ModBlocks.ARCANE_FENCE);
                        output.accept(ModBlocks.ARCANE_FENCE_GATE);
                        output.accept(ModBlocks.ARCANE_DOOR);
                        output.accept(ModBlocks.ARCANE_TRAPDOOR);

                        output.accept(ModBlocks.QUICKSAND);
                        output.accept(ModBlocks.WEAK_ICE);

                        output.accept(ModBlocks.DRAGON_SAND);
                        output.accept(ModBlocks.DRAGON_SANDSTONE);
                        output.accept(ModBlocks.DRAGON_SANDSTONE_STAIR);
                        output.accept(ModBlocks.DRAGON_SANDSTONE_SLAB);
                        output.accept(ModBlocks.SMOOTH_DRAGON_SANDSTONE);
                        output.accept(ModBlocks.SMOOTH_DRAGON_SANDSTONE_STAIR);
                        output.accept(ModBlocks.SMOOTH_DRAGON_SANDSTONE_SLAB);
                        output.accept(ModBlocks.CUT_DRAGON_SANDSTONE);
                        output.accept(ModBlocks.CUT_DRAGON_SANDSTONE_SLAB);
                        output.accept(ModBlocks.CHISELED_DRAGON_SANDSTONE);
                        output.accept(ModBlocks.VOID_STONE);

                        output.accept(ModBlocks.WORLD_EATER_EGG);

                        output.accept(ModBlocks.COPPER_CONNECTOR);
                        output.accept(ModBlocks.MANA_CONDENSER);
                        output.accept(ModBlocks.MANA_TURBINE);
                        output.accept(ModBlocks.WARPSTONE);

                        output.accept(ModBlocks.CALIBRATED_REDSTONE_LAMP);
                        output.accept(ModBlocks.REDSTONE_LAUNCHER);

                        output.accept(ModBlocks.BREWING_CAULDRON);
                    })

                    .build());

    public static void registerModCreativeModeTabs() {
        SurvivalMod.LOGGER.info("Registering Creative Mode Tabs for " + SurvivalMod.MOD_ID);
    }
}