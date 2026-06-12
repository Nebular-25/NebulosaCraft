package net.nebular.survivalmod.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.nebular.survivalmod.item.ModItems;

import static net.minecraft.client.data.models.model.TextureMapping.getBlockTexture;
import static net.nebular.survivalmod.block.ModBlocks.*;

public class ModModelProvider extends FabricModelProvider {

    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }
    public static TextureMapping MultiTextureBlock(final Block block){
        return (new TextureMapping()).put(TextureSlot.PARTICLE, getBlockTexture(block, "_front")).put(TextureSlot.DOWN, getBlockTexture(block, "_bottom")).put(TextureSlot.UP, getBlockTexture(block, "_top"))
                .put(TextureSlot.NORTH, getBlockTexture(block, "_front")).put(TextureSlot.SOUTH, getBlockTexture(block, "_front"))
                .put(TextureSlot.EAST, getBlockTexture(block, "_side")).put(TextureSlot.WEST, getBlockTexture(block, "_side"));
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(CHROMERITE_ORE);
        blockModelGenerators.createTrivialCube(CHROMERITE_DEEPSLATE_ORE);
        blockModelGenerators.createTrivialCube(CHROMERITE_BLOCK);
        blockModelGenerators.createTrivialCube(RAW_CHROMERITE_BLOCK);
        blockModelGenerators.createTrivialCube(CHROMERITE_BRICKS);
        blockModelGenerators.createTrivialBlock(CHROMERITE_PILLAR, TexturedModel.COLUMN_ALT);

        blockModelGenerators.createCrossBlock(STAR_BERRY_BUSH, BlockModelGenerators.PlantType.NOT_TINTED, BlockStateProperties.AGE_3, 0, 1, 2, 3);

        blockModelGenerators.createTrivialBlock(ARCANE_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.woodProvider(ARCANE_LOG).logWithHorizontal(ARCANE_LOG).wood(ARCANE_WOOD);
        blockModelGenerators.woodProvider(STRIPPED_ARCANE_LOG).logWithHorizontal(STRIPPED_ARCANE_LOG).wood(STRIPPED_ARCANE_WOOD);
        blockModelGenerators.family(ARCANE_PLANKS)
                .stairs(ARCANE_STAIRS)
                .slab(ARCANE_SLAB)
                .button(ARCANE_BUTTON)
                .pressurePlate(ARCANE_PRESSURE_PLATE)
                .fence(ARCANE_FENCE)
                .fenceGate(ARCANE_FENCE_GATE);
        blockModelGenerators.createDoor(ARCANE_DOOR);
        blockModelGenerators.createTrapdoor(ARCANE_TRAPDOOR);

        blockModelGenerators.createTrivialCube(QUICKSAND);
        blockModelGenerators.createTrivialCube(SUSPICIOUS_ICE);

        blockModelGenerators.createTrivialCube(IRON_COPPER_CASING);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.CHROMERITE_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CHROMERITE_DUST, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.IRON_AND_COPPER_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.IRON_COPPER_ALLOY, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOLD_SHEET, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COPPER_SHEET, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.BASIC_INK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.UNCOMMEN_INK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GLOW_INK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.EPIC_INK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PERFECT_INK, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.STAR_BERRY, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STAR_BERRY_SEEDS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GLOW_LEAF, ModelTemplates.FLAT_ITEM);
    }
}
