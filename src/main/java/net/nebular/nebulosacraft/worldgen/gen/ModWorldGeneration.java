package net.nebular.nebulosacraft.worldgen.gen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.nebular.nebulosacraft.entity.ModEntities;
import net.nebular.nebulosacraft.worldgen.ModPlacedFeature;

public class ModWorldGeneration{
    public static void generateModWorldGen() {
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeature.OVERWORLD_CHROMERITE_ORE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeature.VOID_CRYSTAL_PLACED_KEY);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.SUNFLOWER_PLAINS, Biomes.MEADOW, Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.FLOWER_FOREST, Biomes.WINDSWEPT_FOREST),
                GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeature.WILD_CROP_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.ICE_SPIKES, Biomes.FROZEN_OCEAN, Biomes.FROZEN_RIVER, Biomes.DEEP_FROZEN_OCEAN),
                GenerationStep.Decoration.RAW_GENERATION, ModPlacedFeature.WEAK_ICE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DESERT, Biomes.BEACH),
                GenerationStep.Decoration.RAW_GENERATION, ModPlacedFeature.QUICKSAND_PLACED_KEY);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.PLAINS,Biomes.SUNFLOWER_PLAINS, Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.FLOWER_FOREST, Biomes.WINDSWEPT_FOREST),
                GenerationStep.Decoration.TOP_LAYER_MODIFICATION, ModPlacedFeature.STONE_PLACED_KEY);

        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld().and(BiomeSelectors.tag(BiomeTags.IS_OCEAN).negate()), MobCategory.CREATURE,
                ModEntities.LEVABO, 15, 3, 5);
    }
}
