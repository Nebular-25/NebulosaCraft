package net.nebular.nebulosacraft.worldgen.biomes;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.data.worldgen.placement.MiscOverworldPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.ARGB;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.attribute.*;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.nebular.nebulosacraft.worldgen.ModPlacedFeature;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ModEchoBiomes {
    public static List<ResourceKey<Biome>> echo_biomes = new ArrayList<>();

    public static Biome prismarinePlains(HolderGetter<PlacedFeature> placedFeatureGetter, HolderGetter<WorldCarver> carverGetter) {
        // Mob spawns
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        spawnBuilder.addSpawn(EntityTypes.GUARDIAN, 3, UniformInt.of(1, 3));
        spawnBuilder.addSpawn(EntityTypes.POLAR_BEAR, 10, UniformInt.of(1, 2));

        // Biome features
        BiomeGenerationSettings.Builder biomeBuilder = new BiomeGenerationSettings.Builder(placedFeatureGetter, carverGetter)
                .addFeature(GenerationStep.Decoration.FLUID_SPRINGS, MiscOverworldPlacements.SPRING_WATER)
                .addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeature.ECHO_ECHORITE_ORE_PLACED_KEY);

        echo_biomes.add(ModBiomes.PRISMARINE_PLAINS);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(false).temperature(-2.0F).downfall(5.0F)
                .specialEffects((new BiomeSpecialEffects.Builder().waterColor(0x7389695)).build())
                .mobSpawnSettings(spawnBuilder.build()).generationSettings(biomeBuilder.build())
                .setAttribute(EnvironmentAttributes.FOG_COLOR, ARGB.vector3fFromRGB24(2649173))
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_UNDER_WATER))
                .setAttribute(EnvironmentAttributes.AMBIENT_PARTICLES, AmbientParticle.of(ParticleTypes.UNDERWATER, 0.0065f))
                .build();
    }

    public static Biome glowingForest(HolderGetter<PlacedFeature> placedFeatureGetter, HolderGetter<WorldCarver> carverGetter) {
        // Mob spawns
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        spawnBuilder.addSpawn(EntityTypes.GLOW_SQUID, 2, UniformInt.of(1, 3));

        // Biome features
        BiomeGenerationSettings.Builder biomeBuilder = new BiomeGenerationSettings.Builder(placedFeatureGetter, carverGetter)
                .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeature.ARCANE_TREE_PLACED_KEY)
                .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeature.MEGA_ARCANE_TREE_PLACED_KEY)
                .addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeature.ECHO_ECHORITE_ORE_PLACED_KEY);

        echo_biomes.add(ModBiomes.GLOWING_FOREST);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(false).temperature(2.0F).downfall(1.0F)
                .specialEffects((new BiomeSpecialEffects.Builder().waterColor(0x4544658)).grassColorOverride(0x5627262).build())
                .mobSpawnSettings(spawnBuilder.build()).generationSettings(biomeBuilder.build())
                .setAttribute(EnvironmentAttributes.FOG_COLOR, ARGB.vector3fFromRGB24(9226910))
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_BIOME_FOREST))
                .setAttribute(EnvironmentAttributes.AMBIENT_PARTICLES, AmbientParticle.of(ParticleTypes.GLOW, 0.0025f))
                .build();
    }

    public static Biome voidStripes(HolderGetter<PlacedFeature> placedFeatureGetter, HolderGetter<WorldCarver> carverGetter) {
        // Mob spawns
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        // Biome features
        BiomeGenerationSettings.Builder biomeBuilder = new BiomeGenerationSettings.Builder(placedFeatureGetter, carverGetter)
                .addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeature.ECHO_ECHORITE_ORE_PLACED_KEY);

        echo_biomes.add(ModBiomes.VOID_STRIPES);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(false).temperature(-3.0F).downfall(0.0F)
                .specialEffects((new BiomeSpecialEffects.Builder().waterColor(0x3156280)).grassColorOverride(0x3156280).build())
                .mobSpawnSettings(spawnBuilder.build()).generationSettings(biomeBuilder.build())
                .setAttribute(EnvironmentAttributes.FOG_COLOR, ARGB.vector3fFromRGB24(3156280))
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_BIOME_DRIPSTONE_CAVES))
                .setAttribute(EnvironmentAttributes.AMBIENT_PARTICLES, AmbientParticle.of(ParticleTypes.ASH, 0.0025f))
                .setAttribute(EnvironmentAttributes.AMBIENT_SOUNDS, new AmbientSounds(Optional.of(SoundEvents.AMBIENT_BASALT_DELTAS_LOOP), Optional.of(new AmbientMoodSettings(SoundEvents.AMBIENT_CAVE, 75000, 7, 2.0D)), List.of()))
                .build();
    }

    public static Biome deepestOcean(HolderGetter<PlacedFeature> placedFeatureGetter, HolderGetter<WorldCarver> carverGetter) {
        // Mob spawns
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
            spawnBuilder.addSpawn(EntityTypes.GUARDIAN, 3, UniformInt.of(1, 3));
            spawnBuilder.addSpawn(EntityTypes.PUFFERFISH, 5, UniformInt.of(1, 5));
        // Biome features
        BiomeGenerationSettings.Builder biomeBuilder = new BiomeGenerationSettings.Builder(placedFeatureGetter, carverGetter)
                .addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeature.ECHO_ECHORITE_ORE_PLACED_KEY);

        echo_biomes.add(ModBiomes.DEEPEST_OCEAN);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(false).temperature(0.0F).downfall(3.0F)
                .specialEffects((new BiomeSpecialEffects.Builder().waterColor(0x2250641)).build())
                .mobSpawnSettings(spawnBuilder.build()).generationSettings(biomeBuilder.build())
                .setAttribute(EnvironmentAttributes.FOG_COLOR, ARGB.vector3fFromRGB24(2250641))
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_UNDER_WATER))
                .setAttribute(EnvironmentAttributes.AMBIENT_SOUNDS, new AmbientSounds(Optional.of(SoundEvents.AMBIENT_WARPED_FOREST_LOOP), Optional.of(new AmbientMoodSettings(SoundEvents.AMBIENT_WARPED_FOREST_MOOD, 75000, 7, 2.0D)), List.of()))
                .build();
    }
}
