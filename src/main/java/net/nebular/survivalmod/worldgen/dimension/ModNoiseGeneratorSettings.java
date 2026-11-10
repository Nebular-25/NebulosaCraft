package net.nebular.survivalmod.worldgen.dimension;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.material.OverworldMaterialRules;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.OverworldBiomeBuilder;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.material.MaterialRules;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

import java.util.List;
import java.util.Optional;

public record ModNoiseGeneratorSettings(NoiseSettings noiseSettings, BlockState defaultBlock, BlockState defaultFluid, NoiseRouter noiseRouter, Holder<MaterialRule> materialRule, List<Climate.ParameterPoint> spawnTarget, int seaLevel, boolean disableMobGeneration, boolean aquifersEnabled, boolean oreVeinsEnabled, boolean useLegacyRandomSource) {
    public static final ResourceKey<net.minecraft.world.level.levelgen.NoiseGeneratorSettings> ECHO;

    public static void bootstrap(final BootstrapContext<NoiseGeneratorSettings> context) {
        HolderGetter<DensityFunction> functions = context.lookup(Registries.DENSITY_FUNCTION);
        HolderGetter<NormalNoise> noises = context.lookup(Registries.NOISE);

        OverworldFunctionSet<ResourceKey<DensityFunction>> functionNames = NoiseRouterData.OVERWORLD_FUNCTIONS;
        Holder<DensityFunction> weirdness = functions.getOrThrow(NoiseRouterData.RIDGES);
        NoiseRouter router = NoiseRouterData.overworld(functions, functionNames);

        context.register(ECHO, new NoiseGeneratorSettings(
                NoiseSettings.create(-256, 512), Blocks.COBBLESTONE.defaultBlockState(), Blocks.AIR.defaultBlockState(),
                NoiseRouterData.end(context.lookup(Registries.DENSITY_FUNCTION)), context.lookup(Registries.MATERIAL_RULE).getOrThrow(OverworldMaterialRules.OVERWORLD),
                (new OverworldBiomeBuilder()).spawnTarget(functionNames.map(functions::getOrThrow), weirdness), 60, false, Optional.of(NoiseRouterData.overworldAquifers(functions, noises, functionNames)), true, new NoiseGeneratorSettings.DebugFunctions(List.of(new NoiseGeneratorSettings.DebugFunctionEntry("N", router.finalDensity()), new NoiseGeneratorSettings.DebugFunctionEntry("T", router.temperature()), new NoiseGeneratorSettings.DebugFunctionEntry("V", router.vegetation())))));
    }

    static {
        ECHO = ResourceKey.create(Registries.NOISE_SETTINGS, Identifier.withDefaultNamespace("echo"));
    }
}
