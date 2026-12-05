package net.nebular.nebulosacraft.worldgen;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.OrePlacements;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.*;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.block.ModBlocks;

import java.util.List;

public class ModPlacedFeature {
    public static final ResourceKey<PlacedFeature> OVERWORLD_CHROMERITE_ORE_PLACED_KEY = registerKey("overworld_chromerite_ore_placed");
    public static final ResourceKey<PlacedFeature> ECHO_ECHORITE_ORE_PLACED_KEY = registerKey("echo_echorite_ore_placed");
    public static final ResourceKey<PlacedFeature> VOID_CRYSTAL_PLACED_KEY = registerKey("void_crystal_placed");

    public static final ResourceKey<PlacedFeature> ARCANE_TREE_PLACED_KEY = registerKey("arcane_tree_placed");
    public static final ResourceKey<PlacedFeature> MEGA_ARCANE_TREE_PLACED_KEY = registerKey("mega_arcane_tree_placed");

    public static final ResourceKey<PlacedFeature>  WILD_CROP_PLACED_KEY = registerKey("wild_crop_placed");
    public static final ResourceKey<PlacedFeature>  WEAK_ICE_PLACED_KEY = registerKey("weak_ice_placed");
    public static final ResourceKey<PlacedFeature> QUICKSAND_PLACED_KEY = registerKey("quicksand_placed");

    public static final ResourceKey<PlacedFeature> STONE_PLACED_KEY = registerKey("stone_placed");

    public static final ResourceKey<PlacedFeature> VOID_SPIKE_PLACED_KEY = registerKey("void_spike_placed");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.FEATURE);

        register(context, OVERWORLD_CHROMERITE_ORE_PLACED_KEY, configuredFeatures.getOrThrow(ModFeatures.OVERWORLD_CHROMERITE_ORE_KEY),
                OrePlacements.commonOrePlacement(20,
                        HeightRangePlacement.triangle(VerticalAnchor.absolute(-48), VerticalAnchor.absolute(132))));
        register(context, ECHO_ECHORITE_ORE_PLACED_KEY, configuredFeatures.getOrThrow(ModFeatures.ECHO_ECHORITE_ORE_KEY),
                OrePlacements.commonOrePlacement(10,
                        HeightRangePlacement.triangle(VerticalAnchor.absolute(-200), VerticalAnchor.absolute(400))));
        register(context, VOID_CRYSTAL_PLACED_KEY, configuredFeatures.getOrThrow(ModFeatures.VOID_CRYSTAL_KEY),
                OrePlacements.commonOrePlacement(10,
                        HeightRangePlacement.triangle(VerticalAnchor.absolute(-48), VerticalAnchor.absolute(132))));

        register(context, ARCANE_TREE_PLACED_KEY, configuredFeatures.getOrThrow(ModFeatures.ARCANE_TREE_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(4, 0.2f, 2),
                        ModBlocks.ARCANE_SAPLING));
        register(context, MEGA_ARCANE_TREE_PLACED_KEY, configuredFeatures.getOrThrow(ModFeatures.MEGA_ARCANE_TREE_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1f, 2),
                        ModBlocks.ARCANE_SAPLING));

        register(context, WILD_CROP_PLACED_KEY, configuredFeatures.getOrThrow(ModFeatures.WILD_CROP_KEY),
                List.of(RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
        register(context, WEAK_ICE_PLACED_KEY, configuredFeatures.getOrThrow(ModFeatures.WEAK_ICE_KEY),
                List.of(new PlacementModifier[]{CountPlacement.of(2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, OffsetPlacement.vertical(ConstantInt.of(-1)), BiomeFilter.biome()}));
        register(context, QUICKSAND_PLACED_KEY, configuredFeatures.getOrThrow(ModFeatures.QUICKSAND_KEY),
                List.of(RarityFilter.onAverageOnceEvery(25), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, OffsetPlacement.vertical(ConstantInt.of(-1)), BiomeFilter.biome()));

        register(context, STONE_PLACED_KEY, configuredFeatures.getOrThrow(ModFeatures.STONE_KEY),
                List.of(RarityFilter.onAverageOnceEvery(10), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));

        register(context, VOID_SPIKE_PLACED_KEY, configuredFeatures.getOrThrow(ModFeatures.VOID_SPIKE_KEY),
                List.of(CountPlacement.of(2), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key,
                                 Holder<Feature> configuration, List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
