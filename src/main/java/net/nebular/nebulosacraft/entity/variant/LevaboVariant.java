package net.nebular.nebulosacraft.entity.variant;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;

public enum LevaboVariant {

    SAND(0),
    SNOW(1),
    FOREST(2),
    STONE(3),
    CHERRY_BLOSSOM(4);

    public static int getVariantforBiome(ResourceKey<Biome> biome){
        if(variantMap.containsKey(biome)){
            return variantMap.get(biome);
        }
        return 0;
    }

    public static Map<ResourceKey<Biome>, Integer> variantMap = Map.ofEntries(
            Map.entry(Biomes.BADLANDS, 0),
            Map.entry(Biomes.ERODED_BADLANDS, 0),
            Map.entry(Biomes.WOODED_BADLANDS, 0),

            Map.entry(Biomes.BIRCH_FOREST, 2),
            Map.entry(Biomes.OLD_GROWTH_BIRCH_FOREST, 2),

            Map.entry(Biomes.BEACH, 0),
            Map.entry(Biomes.SNOWY_BEACH, 1),

            Map.entry(Biomes.BAMBOO_JUNGLE, 2),
            Map.entry(Biomes.JUNGLE, 2),
            Map.entry(Biomes.SPARSE_JUNGLE, 2),

            Map.entry(Biomes.CHERRY_GROVE, 4),

            Map.entry(Biomes.DESERT, 0),

            Map.entry(Biomes.DARK_FOREST, 2),

            Map.entry(Biomes.DAPPLED_FOREST, 2),

            Map.entry(Biomes.FOREST, 2),
            Map.entry(Biomes.FLOWER_FOREST, 2),
            Map.entry(Biomes.WINDSWEPT_FOREST, 2),

            Map.entry(Biomes.FROZEN_PEAKS, 1),
            Map.entry(Biomes.STONY_PEAKS, 3),
            Map.entry(Biomes.JAGGED_PEAKS, 1),

            Map.entry(Biomes.GROVE, 2),

            Map.entry(Biomes.ICE_SPIKES, 1),

            Map.entry(Biomes.MANGROVE_SWAMP, 2),
            Map.entry(Biomes.SWAMP, 2),

            Map.entry(Biomes.MEADOW, 2),

            Map.entry(Biomes.MUSHROOM_FIELDS, 2),

            Map.entry(Biomes.OLD_GROWTH_PINE_TAIGA, 2),
            Map.entry(Biomes.OLD_GROWTH_SPRUCE_TAIGA, 2),
            Map.entry(Biomes.TAIGA, 2),
            Map.entry(Biomes.SNOWY_TAIGA, 1),

            Map.entry(Biomes.PALE_GARDEN, 3),

            Map.entry(Biomes.PLAINS, 2),
            Map.entry(Biomes.SNOWY_PLAINS, 1),
            Map.entry(Biomes.SUNFLOWER_PLAINS, 2),

            Map.entry(Biomes.STONY_SHORE, 3),

            Map.entry(Biomes.SAVANNA, 0),
            Map.entry(Biomes.SAVANNA_PLATEAU, 0),
            Map.entry(Biomes.WINDSWEPT_SAVANNA, 0),

            Map.entry(Biomes.SNOWY_SLOPES, 1),

            Map.entry(Biomes.WINDSWEPT_GRAVELLY_HILLS, 3),
            Map.entry(Biomes.WINDSWEPT_HILLS, 3)
    );

    private static final LevaboVariant[] BY_ID = Arrays.stream(values()).sorted(Comparator.comparingInt(
            LevaboVariant::getId)).toArray(LevaboVariant[]::new);
    private final int id;

    LevaboVariant(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public static LevaboVariant byId(int id) {
        return BY_ID[id % BY_ID.length];
    }
}
