package net.nebular.nebulosacraft.worldgen.dimension;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.biome.OverworldBiomes;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.Music;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TimelineTags;
import net.minecraft.util.ARGB;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.attribute.*;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.level.CardinalLighting;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.*;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.worldgen.biomes.ModBiomes;


import java.util.List;
import java.util.Optional;

public class ModDimensions {
    public static final ResourceKey<LevelStem> ECHO_DIM_KEY = ResourceKey.create(Registries.LEVEL_STEM,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "echo"));
    public static final ResourceKey<Level> ECHO_DIM_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "echo"));
    public static final ResourceKey<DimensionType> ECHO_DIM_TYPE = ResourceKey.create(Registries.DIMENSION_TYPE,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "echo_type"));

    public static void bootstrapType(BootstrapContext<DimensionType> context) {
        var timelines = context.lookup(Registries.TIMELINE);
        var clocks = context.lookup(Registries.WORLD_CLOCK);
        var blocks = context.lookup(Registries.BLOCK);

        context.register(ECHO_DIM_TYPE, new DimensionType(
                true, true, false, false,
                1.0, -256,512,512,
                blocks.getOrThrow(BlockTags.INFINIBURN_END), // infiniburn
                15.0f, // ambientLight
                new DimensionType.MonsterSettings(ConstantInt.of(0), 0),
                DimensionType.Skybox.END,
                CardinalLighting.Type.DEFAULT,
                EnvironmentAttributeMap.builder()
                        .set(EnvironmentAttributes.FOG_COLOR, ARGB.vector3fFromRGB24(1007430))
                        .set(EnvironmentAttributes.SKY_COLOR, ARGB.vector3fFromRGB24(OverworldBiomes.calculateSkyColor(2.8F)))
                        .set(EnvironmentAttributes.AMBIENT_LIGHT_COLOR, ARGB.vector3fFromRGB24(ARGB.gray(0.1f)))
                        .set(EnvironmentAttributes.CLOUD_COLOR, ARGB.vector4fFromARGB32(ARGB.red(50)))
                        .set(EnvironmentAttributes.CLOUD_HEIGHT, 256F)
                        .set(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(new Music(SoundEvents.MUSIC_CREATIVE, 10, 100, true)))
                        .set(EnvironmentAttributes.BED_RULE, BedRule.CAN_SLEEP_WHEN_DARK)
                        .set(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS, false)
                        .set(EnvironmentAttributes.NETHER_PORTAL_SPAWNS_PIGLINS, true)
                        .set(EnvironmentAttributes.AMBIENT_SOUNDS, AmbientSounds.LEGACY_CAVE_SETTINGS)
                        .build(),
                timelines.getOrThrow(TimelineTags.UNIVERSAL),
                Optional.of(clocks.getOrThrow(WorldClocks.THE_END))));
    }

    public static void bootstrapStem(BootstrapContext<LevelStem> context) {
        HolderGetter<Biome> biomeRegistry = context.lookup(Registries.BIOME);
        HolderGetter<DimensionType> dimTypes = context.lookup(Registries.DIMENSION_TYPE);
        HolderGetter<NoiseGeneratorSettings> noiseGenSettings = context.lookup(Registries.NOISE_SETTINGS);

        NoiseBasedChunkGenerator noiseBasedChunkGenerator = new NoiseBasedChunkGenerator(
                MultiNoiseBiomeSource.createFromList(
                        new Climate.ParameterList<>(List.of(
                                Pair.of(Climate.parameters(-0.1F, 0.15F, 0.0F, 0.0F, 0.0F, 0.1F, 0.0F), biomeRegistry.getOrThrow(ModBiomes.PRISMARINE_PLAINS)),
                                Pair.of(Climate.parameters(0.1F, 0.1F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), biomeRegistry.getOrThrow(ModBiomes.GLOWING_FOREST)),
                                Pair.of(Climate.parameters(-0.2F, 0.0F, 0.15F, 0.0F, 0.0F, 0.1F, 0.0F), biomeRegistry.getOrThrow(ModBiomes.VOID_STRIPES)),
                                Pair.of(Climate.parameters(0.0F, 0.15F, -0.15F, 0.0F, 0.0F, 0.1F, 0.0F), biomeRegistry.getOrThrow(ModBiomes.DEEPEST_OCEAN))
                        ))),
                noiseGenSettings.getOrThrow(ModNoiseGeneratorSettings.ECHO));

        LevelStem stem = new LevelStem(dimTypes.getOrThrow(ModDimensions.ECHO_DIM_TYPE), noiseBasedChunkGenerator);
        context.register(ECHO_DIM_KEY, stem);
    }
}
