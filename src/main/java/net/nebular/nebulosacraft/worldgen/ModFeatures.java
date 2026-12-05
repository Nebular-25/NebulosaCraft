package net.nebular.nebulosacraft.worldgen;

import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.MegaPineFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.SpruceFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.GiantTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.OffsetPlacement;

import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.block.ModBlocks;
import net.nebular.nebulosacraft.tags.ModTags;

import java.util.List;

public class ModFeatures {

    public static final ResourceKey<Feature> OVERWORLD_CHROMERITE_ORE_KEY = registerKey("overworld_chromerite_ore");
    public static final ResourceKey<Feature> ECHO_ECHORITE_ORE_KEY = registerKey("echo_echorite_ore");
    public static final ResourceKey<Feature> VOID_CRYSTAL_KEY = registerKey("void_crystal");

    public static final ResourceKey<Feature> ARCANE_TREE_KEY = registerKey("arcane_tree");
    public static final ResourceKey<Feature> MEGA_ARCANE_TREE_KEY = registerKey("mega_arcane_tree");

    public static final ResourceKey<Feature> WILD_CROP_KEY = registerKey("wild_crop");
    public static final ResourceKey<Feature> WEAK_ICE_KEY = registerKey("weak_ice");
    public static final ResourceKey<Feature> QUICKSAND_KEY = registerKey("quicksand");

    public static final ResourceKey<Feature> STONE_KEY = registerKey("stone");

    public static final ResourceKey<Feature> VOID_SPIKE_KEY = registerKey("void_spike");

    public static void bootstrap(BootstrapContext<Feature> context) {
        RuleTest stoneReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceables = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);
        RuleTest echoReplaceables = new TagMatchTest(ModTags.Blocks.ECHO_BASE_BLOCKS);
        RuleTest endReplaceables = new TagMatchTest(ModTags.Blocks.END_BASE_BLOCKS);

        context.register(OVERWORLD_CHROMERITE_ORE_KEY, new OreFeature(
                List.of(BlockReplacement.replace(stoneReplaceables, ModBlocks.CHROMERITE_ORE.defaultBlockState()),
                        BlockReplacement.replace(deepslateReplaceables, ModBlocks.CHROMERITE_DEEPSLATE_ORE.defaultBlockState())),
                11));
        context.register(ECHO_ECHORITE_ORE_KEY, new ScatteredOreFeature(
                List.of(BlockReplacement.replace(echoReplaceables, ModBlocks.ECHORITE.defaultBlockState())),
                11, 0));
        context.register(VOID_CRYSTAL_KEY, new ScatteredOreFeature(
                List.of(BlockReplacement.replace(endReplaceables, ModBlocks.VOID_CRYSTAL.defaultBlockState())),
                6, 0));

        context.register(ARCANE_TREE_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(ModBlocks.ARCANE_LOG),
                new StraightTrunkPlacer(12, 3, 4),
                BlockStateProvider.of(ModBlocks.ARCANE_LEAVES),
                new SpruceFoliagePlacer(UniformInt.of(2, 3), UniformInt.of(0, 2), UniformInt.of(1, 3)),
                new TwoLayersFeatureSize(1, 0, 2),
                BlockStateProvider.holderOf(Blocks.DIRT)).build());
        context.register(MEGA_ARCANE_TREE_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(ModBlocks.ARCANE_LOG),
                new GiantTrunkPlacer(15, 3, 4),
                BlockStateProvider.of(ModBlocks.ARCANE_LEAVES),
                new MegaPineFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0), UniformInt.of(13, 17)),
                new TwoLayersFeatureSize(1, 1, 2),
                BlockStateProvider.holderOf(Blocks.DIRT)).build());

        context.register(WILD_CROP_KEY, new SimpleRandomSelectorFeature(
                        HolderSet.direct(PlacementUtils.inlinePlaced(
                                new SimpleBlockFeature(BlockStateProvider.of(ModBlocks.WILD_CROP)),
                                CountPlacement.of(32),
                                OffsetPlacement.ofTriangle(6, 3),
                                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE)))));

        context.register(WEAK_ICE_KEY, new DiskFeature(
                BlockStateProvider.holderOf(ModBlocks.WEAK_ICE),
                BlockPredicate.matchesBlocks(Blocks.ICE, Blocks.FROSTED_ICE, Blocks.PACKED_ICE, Blocks.BLUE_ICE), UniformInt.of(2, 5), 1)
        );
        context.register(QUICKSAND_KEY, new DiskFeature(
                BlockStateProvider.holderOf(ModBlocks.QUICKSAND),
                BlockPredicate.matchesBlocks(Blocks.SAND, Blocks.SANDSTONE), UniformInt.of(1, 3), 2)
        );
        context.register(STONE_KEY, new BlockBlobFeature(
                Blocks.STONE.defaultBlockState(),
                BlockPredicate.matchesTag(BlockTags.FOREST_ROCK_CAN_PLACE_ON))
        );
        context.register(VOID_SPIKE_KEY, new SpikeFeature(
                ModBlocks.VOID_STONE.defaultBlockState(),
                BlockPredicate.matchesBlocks(ModBlocks.DRAGON_SAND, ModBlocks.DRAGON_SANDSTONE, Blocks.END_STONE),
                BlockPredicate.matchesBlocks(ModBlocks.DRAGON_SAND, ModBlocks.DRAGON_SANDSTONE, Blocks.END_STONE))
        );
    }

    public static ResourceKey<Feature> registerKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name));
    }
}
