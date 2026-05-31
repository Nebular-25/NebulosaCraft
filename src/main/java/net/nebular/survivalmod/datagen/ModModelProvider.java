package net.nebular.survivalmod.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.*;
import net.minecraft.world.level.block.Block;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.item.ModItems;

import static net.minecraft.client.data.models.model.TextureMapping.getBlockTexture;
import static net.nebular.survivalmod.block.ModBlocks.*;

public class ModModelProvider extends FabricModelProvider {

    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }
    public static TextureMapping craftingBlock(final Block block){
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

        blockModelGenerators.createTrivialCube(STAR_BERRY_BUSH);

        blockModelGenerators.woodProvider(ARCANE_LOG).logWithHorizontal(ARCANE_LOG).wood(ARCANE_WOOD);
        blockModelGenerators.woodProvider(STRIPPED_ARCANE_LOG).logWithHorizontal(STRIPPED_ARCANE_LOG).wood(STRIPPED_ARCANE_WOOD);
        //blockModelGenerators.createTrivialCube(ARCANE_PLANKS);
        blockModelGenerators.createTrivialBlock(MAGIC_SCROLL_TABLE, TexturedModel.createDefault(ModModelProvider::craftingBlock, ModelTemplates.CUBE));
        blockModelGenerators.family(ARCANE_PLANKS)
                .stairs(ARCANE_STAIRS)
                .slab(ARCANE_SLAB);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.CHROMERITE_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RAW_CHROMERITE, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.MAGIC_SCROLL, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.STAR_BERRY, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STAR_BERRY_SEEDS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GLOW_LEAF, ModelTemplates.FLAT_ITEM);
    }
}
