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
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.block.custom.CalibratedRedstoneLamp;
import net.nebular.survivalmod.block.custom.magic_blocks.CopperConnector;
import net.nebular.survivalmod.block.custom.natural_blocks.ArcaneLeaves;
import net.nebular.survivalmod.block.custom.natural_blocks.TomatoCropBlock;
import net.nebular.survivalmod.item.ModArmorMaterial;
import net.nebular.survivalmod.item.ModItems;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;

import static net.minecraft.client.data.models.BlockModelGenerators.*;
import static net.minecraft.client.data.models.model.TextureMapping.getBlockTexture;
import static net.nebular.survivalmod.block.ModBlocks.*;

public class ModModelProvider extends FabricModelProvider {
    private final Map<ModelTemplate, Identifier> models = new HashMap<>();
    private static final Map<Block, BlockStateGeneratorSupplier> FULL_BLOCK_MODEL_CUSTOM_GENERATORS = Map.of(Blocks.STONE, BlockModelGenerators::createMirroredCubeGenerator, Blocks.DEEPSLATE, BlockModelGenerators::createMirroredColumnGenerator, Blocks.MUD_BRICKS, BlockModelGenerators::createNorthWestMirroredCubeGenerator);
    private @Nullable Variant fullBlock;
    private static final PropertyDispatch<VariantMutator> ROTATIONS_COLUMN_WITH_FACING = PropertyDispatch.modify(BlockStateProperties.FACING).select(Direction.DOWN, X_ROT_180).select(Direction.UP, NOP).select(Direction.NORTH, X_ROT_90).select(Direction.SOUTH, X_ROT_90.then(Y_ROT_180)).select(Direction.WEST, X_ROT_90.then(Y_ROT_270)).select(Direction.EAST, X_ROT_90.then(Y_ROT_90));

    public ModModelProvider(FabricPackOutput output) {
        super(output);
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

    public static TextureMapping cubeWithSuffix(Block block, String suffix){
        return new TextureMapping()
                .put(TextureSlot.ALL, getBlockTexture(block, suffix))
                .put(TextureSlot.UP, getBlockTexture(block, suffix))
                .put(TextureSlot.DOWN, getBlockTexture(block, suffix));
    }

    public final void createCalibratedRedstoneLamp(BlockModelGenerators blockModelGenerators, Block block) {
        Function<Integer, Identifier> createModel = (signal) -> {
            String var10000;
            switch (signal) {
                case 1 -> var10000 = "_1"; case 2 -> var10000 = "_2";
                case 3 -> var10000 = "_3"; case 4 -> var10000 = "_4";
                case 5 -> var10000 = "_5"; case 6 -> var10000 = "_6";
                case 7 -> var10000 = "_7"; case 8 -> var10000 = "_8";
                case 9 -> var10000 = "_9"; case 10 -> var10000 = "_10";
                case 11 -> var10000 = "_11"; case 12 -> var10000 = "_12";
                case 13 -> var10000 = "_13"; case 14 -> var10000 = "_14";
                case 15 -> var10000 = "_15";
                default -> var10000 = "_0";
            }

            String suffix = var10000;
            TextureMapping texture = cubeWithSuffix(block, suffix);
            return ModelTemplates.CUBE.createWithSuffix(block, suffix, texture, blockModelGenerators.modelOutput);
        };
        Identifier model = ModelTemplates.CUBE.create(block, cubeWithSuffix(block, "_0"), blockModelGenerators.modelOutput);
        blockModelGenerators.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(PropertyDispatch.initial(CalibratedRedstoneLamp.SIGNAL).generate((signal) -> plainVariant(createModel.apply(signal)))));
        blockModelGenerators.itemModelOutput.accept(block.asItem(), ItemModelUtils.plainModel(model));
    }

    public final void createRedstoneBooster(BlockModelGenerators blockModelGenerators, Block block) {
        Identifier model = TexturedModel.CUBE_TOP_BOTTOM.create(block, blockModelGenerators.modelOutput);
        blockModelGenerators.itemModelOutput.accept(block.asItem(), ItemModelUtils.plainModel(model));
        blockModelGenerators.blockStateOutput.accept(MultiVariantGenerator.dispatch(block, plainVariant(model)).with(ROTATIONS_COLUMN_WITH_FACING));
    }

    public final void createConnector(BlockModelGenerators blockModelGenerators, Block block) {
        MultiVariant on = plainVariant(TexturedModel.CUBE.create(block, blockModelGenerators.modelOutput));
        MultiVariant off = plainVariant(blockModelGenerators.createSuffixedVariant(block, "_off", ModelTemplates.CUBE_ALL, TextureMapping::cube));
        blockModelGenerators.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(createBooleanModelDispatch(CopperConnector.POWERED, on, off)));
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

        blockModelGenerators.createTrivialCube(CHROMERITE_ORE);
        blockModelGenerators.createTrivialCube(CHROMERITE_DEEPSLATE_ORE);
        blockModelGenerators.createTrivialCube(CHROMERITE_BLOCK);
        blockModelGenerators.createTrivialCube(CHROMERITE_BRICKS);

        Identifier noBerriesLeavesIdentifier = TexturedModel.LEAVES.create(ARCANE_LEAVES, blockModelGenerators.modelOutput);
        Identifier berriesLeavesIdentifier = blockModelGenerators.createSuffixedVariant(ARCANE_LEAVES, "_splendor_berries", ModelTemplates.LEAVES, TextureMapping::cube);
        blockModelGenerators.blockStateOutput.accept(MultiVariantGenerator.dispatch(ARCANE_LEAVES)
                .with(createBooleanModelDispatch(ArcaneLeaves.HAS_BERRIES,
                        new MultiVariant(WeightedList.<Variant>builder().add(new Variant(berriesLeavesIdentifier)).build()),
                        new MultiVariant(WeightedList.<Variant>builder().add(new Variant(noBerriesLeavesIdentifier)).build()))));
        blockModelGenerators.createPlantWithDefaultItem(ARCANE_SAPLING, POTTED_ARCANE_SAPLING, PlantType.NOT_TINTED);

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

        createCalibratedRedstoneLamp(blockModelGenerators, CALIBRATED_REDSTONE_LAMP);
        createRedstoneBooster(blockModelGenerators, REDSTONE_LAUNCHER);

        blockModelGenerators.createNonTemplateModelBlock(BREWING_CAULDRON);

        createConnector(blockModelGenerators, COPPER_CONNECTOR);
        blockModelGenerators.createTrivialBlock(MANA_CONDENSER, TexturedModel.COLUMN_ALT);
        blockModelGenerators.createTrivialBlock(MANA_TURBINE, TexturedModel.COLUMN_ALT);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.CHROMERITE_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CHROMERITE_DUST, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.ENDER_DRAGON_SCALE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ENDER_DRAGON_TOOTH, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ENDER_DRAGON_WING, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateTrimmableItem(ModItems.ENDER_DRAGON_HELMET, ModArmorMaterial.ENDER_DRAGON_KEY,
                ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModelGenerators.generateTrimmableItem(ModItems.ENDER_DRAGON_CHESTPLATE, ModArmorMaterial.ENDER_DRAGON_KEY,
                ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModelGenerators.generateTrimmableItem(ModItems.ENDER_DRAGON_LEGGINGS, ModArmorMaterial.ENDER_DRAGON_KEY,
                ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModelGenerators.generateTrimmableItem(ModItems.ENDER_DRAGON_BOOTS, ModArmorMaterial.ENDER_DRAGON_KEY,
                ItemModelGenerators.TRIM_PREFIX_BOOTS, false);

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
        itemModelGenerators.generateFlatItem(WILD_CROP.asItem(), ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.CHROMERITE_DUSTED_STICK, ModelTemplates.FLAT_HANDHELD_ITEM);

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
