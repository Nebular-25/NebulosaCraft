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
                                output.accept(ModItems.RAW_CHROMERITE);
                    })

                    .build());

    private static final CreativeModeTab CHROMERITE_FOODS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "chromerite_foods"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.STAR_BERRY))
                    .title(Component.translatable("creativemodetab.survival-mod.chromerite_foods"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.STAR_BERRY);
                        output.accept(ModItems.STAR_BERRY_SEEDS);
                        output.accept(ModItems.GLOW_LEAF);
                    })

                    .build());

    private static final CreativeModeTab CHROMERITE_BLOCKS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "chromerite_blocks"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.CHROMERITE_BLOCK))
                    .title(Component.translatable("creativemodetab.survival-mod.chromerite_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.CHROMERITE_ORE);
                        output.accept(ModBlocks.CHROMERITE_DEEPSLATE_ORE);
                        output.accept(ModBlocks.RAW_CHROMERITE_BLOCK);
                        output.accept(ModBlocks.CHROMERITE_BLOCK);
                        output.accept(ModBlocks.CHROMERITE_BRICKS);
                        output.accept(ModBlocks.CHROMERITE_PILLAR);
                        output.accept(ModBlocks.ARCANE_LOG);
                        output.accept(ModBlocks.ARCANE_WOOD);
                        output.accept(ModBlocks.STRIPPED_ARCANE_LOG);
                        output.accept(ModBlocks.STRIPPED_ARCANE_WOOD);
                        output.accept(ModBlocks.ARCANE_PLANKS);
                        output.accept(ModBlocks.ARCANE_STAIRS);
                        output.accept(ModBlocks.ARCANE_SLAB);
                    })

                    .build());

    public static void registerModCreativeModeTabs() {
        SurvivalMod.LOGGER.info("Registering Creative Mode Tabs for " + SurvivalMod.MOD_ID);
    }
}