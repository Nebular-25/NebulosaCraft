package net.nebular.survivalmod.datagen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.block.custom.natural_blocks.ArcaneLeaves;
import net.nebular.survivalmod.block.custom.natural_blocks.TomatoCropBlock;
import net.nebular.survivalmod.item.ModItems;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;

import static net.minecraft.client.data.models.BlockModelGenerators.*;
import static net.minecraft.client.data.models.model.TextureMapping.getBlockTexture;
import static net.nebular.survivalmod.block.ModBlocks.*;

public class ModModelProvider extends FabricModelProvider {
    private final Map<ModelTemplate, Identifier> models = new HashMap<>();
    private static final Map<Block, BlockStateGeneratorSupplier> FULL_BLOCK_MODEL_CUSTOM_GENERATORS = Map.of(Blocks.STONE, BlockModelGenerators::createMirroredCubeGenerator, Blocks.DEEPSLATE, BlockModelGenerators::createMirroredColumnGenerator, Blocks.MUD_BRICKS, BlockModelGenerators::createNorthWestMirroredCubeGenerator);
    private @Nullable Variant fullBlock;

    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    public static TextureMapping MultiTextureBlock(final Block block) {
        return (new TextureMapping()).put(TextureSlot.PARTICLE, getBlockTexture(block, "_front")).put(TextureSlot.BOTTOM, getBlockTexture(block, "_bottom")).put(TextureSlot.TOP, getBlockTexture(block, "_top"))
                .put(TextureSlot.SIDE, getBlockTexture(block, "_side")).put(TextureSlot.FRONT, getBlockTexture(block, "_front"))
                .put(TextureSlot.NORTH, getBlockTexture(block, "_front")).put(TextureSlot.SOUTH, getBlockTexture(block, "_front"))
                .put(TextureSlot.EAST, getBlockTexture(block, "_side")).put(TextureSlot.WEST, getBlockTexture(block, "_side"))
                .put(TextureSlot.UP, getBlockTexture(block, "_top")).put(TextureSlot.DOWN, getBlockTexture(block, "_bottom"));
    }

    public Identifier getOrCreateModel(final ModelTemplate modelTemplate, final Block block, TextureMapping mapping, BlockModelGenerators blockModelGenerators) {
        return models.computeIfAbsent(modelTemplate, (template) -> template.create(block, mapping, blockModelGenerators.modelOutput));
    }

    public void createTopBottomStairs(Block stair, Block block, BlockModelGenerators blockModelGenerators) {
        MultiVariant inner = blockModelGenerators.plainVariant(this.getOrCreateModel(ModelTemplates.STAIRS_INNER, stair, topBottom(block), blockModelGenerators));
        Identifier straight = this.getOrCreateModel(ModelTemplates.STAIRS_STRAIGHT, stair, topBottom(block), blockModelGenerators);
        MultiVariant outer = blockModelGenerators.plainVariant(this.getOrCreateModel(ModelTemplates.STAIRS_OUTER, stair, topBottom(block), blockModelGenerators));
        blockModelGenerators.blockStateOutput.accept(blockModelGenerators.createStairs(stair, inner, blockModelGenerators.plainVariant(straight), outer));
        blockModelGenerators.itemModelOutput.accept(stair.asItem(), ItemModelUtils.plainModel(straight));
    }

    public void createTopBottomSlab(Block slab, Block block, BlockModelGenerators blockModelGenerators) {
        Identifier bottom = ModelTemplates.SLAB_BOTTOM.create(slab, topBottom(block), blockModelGenerators.modelOutput);
        MultiVariant top = blockModelGenerators.variant(plainModel(ModelTemplates.SLAB_TOP.create(slab, topBottom(block), blockModelGenerators.modelOutput)));
        MultiVariant full = BlockModelGenerators.variant(fullBlock(block, ModelTemplates.CUBE_BOTTOM_TOP, blockModelGenerators));
        blockModelGenerators.blockStateOutput.accept(blockModelGenerators.createSlab(slab, blockModelGenerators.variant(plainModel(bottom)), top, full));
        blockModelGenerators.itemModelOutput.accept(slab.asItem(), ItemModelUtils.plainModel(bottom));
    }

    public static TextureMapping topBottom(Block block) {
        return new TextureMapping().put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block))
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(block, "_top"))
                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(block, "_bottom"));

    }

    @FunctionalInterface
    @Environment(EnvType.CLIENT)
    private interface BlockStateGeneratorSupplier {
        BlockModelDefinitionGenerator create(Block block, Variant normal, TextureMapping mapping, BiConsumer<Identifier, ModelInstance> modelOutput);
    }

    public Variant fullBlock(Block block, ModelTemplate template, BlockModelGenerators blockModelGenerators) {
        fullBlock = BlockModelGenerators.plainModel(template.create(block, topBottom(block), blockModelGenerators.modelOutput));
        if (models.containsKey(block)) {
            blockModelGenerators.blockStateOutput.accept(FULL_BLOCK_MODEL_CUSTOM_GENERATORS.get(block).create(block, fullBlock, topBottom(block), blockModelGenerators.modelOutput));
        } else {
            blockModelGenerators.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, BlockModelGenerators.variant(fullBlock)));
        }
        return fullBlock;
    }

    public static TextureMapping chromerite_tube(Block block) {
        return new TextureMapping().put(TextureSlot.ALL, TextureMapping.getBlockTexture(block, "_on"));
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

        blockModelGenerators.createTrivialCube(CHROMERITE_ORE);
        blockModelGenerators.createTrivialCube(CHROMERITE_DEEPSLATE_ORE);
        blockModelGenerators.createTrivialCube(CHROMERITE_BLOCK);
        blockModelGenerators.createTrivialCube(RAW_CHROMERITE_BLOCK);
        blockModelGenerators.createTrivialCube(CHROMERITE_BRICKS);

        blockModelGenerators.createCrossBlock(STAR_BERRY_BUSH, PlantType.NOT_TINTED, BlockStateProperties.AGE_3, 0, 1, 2, 3);

        Identifier noBerriesLeavesIdentifier = TexturedModel.LEAVES.create(ARCANE_LEAVES, blockModelGenerators.modelOutput);
        Identifier berriesLeavesIdentifier = blockModelGenerators.createSuffixedVariant(ARCANE_LEAVES, "_splendor_berries", ModelTemplates.LEAVES, TextureMapping::cube);
        blockModelGenerators.blockStateOutput.accept(MultiVariantGenerator.dispatch(ARCANE_LEAVES)
                .with(createBooleanModelDispatch(ArcaneLeaves.HAS_BERRIES,
                        new MultiVariant(WeightedList.<Variant>builder().add(new Variant(berriesLeavesIdentifier)).build()),
                        new MultiVariant(WeightedList.<Variant>builder().add(new Variant(noBerriesLeavesIdentifier)).build()))));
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

        blockModelGenerators.createCropBlock(TOMATO_CROP, TomatoCropBlock.AGE, 0, 1, 2, 3, 4, 5);

        blockModelGenerators.createTrivialCube(QUICKSAND);
        blockModelGenerators.createTrivialBlock(WEAK_ICE, TexturedModel.CUBE);
        blockModelGenerators.createTrivialCube(DRAGON_SAND);
        createTopBottomStairs(DRAGON_SANDSTONE_STAIR, DRAGON_SANDSTONE, blockModelGenerators);
        createTopBottomSlab(DRAGON_SANDSTONE_SLAB, DRAGON_SANDSTONE, blockModelGenerators);
        blockModelGenerators.family(SMOOTH_DRAGON_SANDSTONE)
                .stairs(SMOOTH_DRAGON_SANDSTONE_STAIR)
                .slab(SMOOTH_DRAGON_SANDSTONE_SLAB);
        createTopBottomSlab(CUT_DRAGON_SANDSTONE_SLAB, CUT_DRAGON_SANDSTONE, blockModelGenerators);
        blockModelGenerators.createTrivialBlock(CHISELED_DRAGON_SANDSTONE, TexturedModel.TOP_BOTTOM_WITH_WALL);
        blockModelGenerators.createTrivialCube(VOID_STONE);
        blockModelGenerators.createCrossBlock(WILD_CROP, PlantType.NOT_TINTED);

        blockModelGenerators.createTrivialBlock(WARPSTONE, TexturedModel.COLUMN_ALT);

        blockModelGenerators.createNonTemplateModelBlock(WORLD_EATER_EGG);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.CHROMERITE_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CHROMERITE_DUST, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.ENDER_DRAGON_SCALE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ENDER_DRAGON_TOOTH, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ENDER_DRAGON_WING, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.BASIC_INK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.UNCOMMEN_INK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GLOW_INK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.EPIC_INK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PERFECT_INK, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.GLOW_LEAF, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SPLENDOR_BERRIES, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.TOMATO, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ROTTEN_TOMATO, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.TOMATO_SOUP, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.TEST_ITEM, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.WARP_COMPASS, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.DISTANT_LIGHT_MUSIC_DISC, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.WANDERING_FOR_DAYS_MUSIC_DISC, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GILDED_MUSIC_DISC, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SNOW_FIELD_MUSIC_DISC, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.LILY_PAD_MUSIC_DISC, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ANCIENT_MUSIC_DISC, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BEGINNING_MUSIC_DISC, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.WITHERED_MUSIC_DISC, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MELTING_MUSIC_DISC, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BOUND_MUSIC_DISC, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.VOID_MUSIC_DISC, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CLAWS_MUSIC_DISC, ModelTemplates.FLAT_ITEM);
    }
}
