package net.nebular.survivalmod.entity.variant;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;

public enum LevaboVariant {
    SAND(0),
    SNOW(1),
    FORREST(2),
    STONE(3);

    public static Map<ResourceKey<Biome>, Integer> variantMap = Map.ofEntries(
            Map.entry(Biomes.DESERT, 0),
            Map.entry(Biomes.BADLANDS, 0),
            Map.entry(Biomes.SNOWY_TAIGA, 1),
            Map.entry(Biomes.SNOWY_PLAINS, 1),
            Map.entry(Biomes.SNOWY_SLOPES, 1),
            Map.entry(Biomes.FROZEN_PEAKS, 1),
            Map.entry(Biomes.FOREST, 2),
            Map.entry(Biomes.FLOWER_FOREST, 2),
            Map.entry(Biomes.WINDSWEPT_FOREST, 2),
            Map.entry(Biomes.DARK_FOREST, 2),
            Map.entry(Biomes.JUNGLE, 2),
            Map.entry(Biomes.SPARSE_JUNGLE, 2)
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
