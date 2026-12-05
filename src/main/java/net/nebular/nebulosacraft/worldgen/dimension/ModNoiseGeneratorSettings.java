package net.nebular.nebulosacraft.worldgen.dimension;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.worldgen.biomes.ModMaterialRules;

import java.util.List;
import java.util.Optional;

import static net.minecraft.data.worldgen.Pools.createKey;

public record ModNoiseGeneratorSettings(NoiseSettings noiseSettings, BlockState defaultBlock, BlockState defaultFluid, NoiseRouter noiseRouter, Holder<MaterialRule> materialRule, List<Climate.ParameterPoint> spawnTarget, int seaLevel, boolean disableMobGeneration, boolean aquifersEnabled, boolean oreVeinsEnabled, boolean useLegacyRandomSource) {
    public static final ResourceKey<net.minecraft.world.level.levelgen.NoiseGeneratorSettings> ECHO = ResourceKey.create(Registries.NOISE_SETTINGS,Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID,"echo"));

    public static void bootstrap(final BootstrapContext<NoiseGeneratorSettings> context) {
        context.register(ECHO, echo(context));
    }

    public static NoiseGeneratorSettings echo(final BootstrapContext<NoiseGeneratorSettings> context){
        OverworldFunctionSet<ResourceKey<DensityFunction>> functionNames = NoiseRouterData.AMPLIFIED_OVERWORLD_FUNCTIONS;
        NoiseRouter router = NoiseRouterData.overworld(context.lookup(Registries.DENSITY_FUNCTION), functionNames);

        HolderGetter<DensityFunction> functions = context.lookup(Registries.DENSITY_FUNCTION);
        HolderGetter<NormalNoise> noises = context.lookup(Registries.NOISE);

        return new NoiseGeneratorSettings(NoiseSettings.create(-256,512), Blocks.STONE.defaultBlockState(), Blocks.WATER.defaultBlockState(), router, context.lookup(Registries.MATERIAL_RULE).getOrThrow(ModMaterialRules.ECHO), List.of(), 64, false, Optional.of(NoiseRouterData.overworldAquifers(functions, noises, functionNames)), true, new NoiseGeneratorSettings.DebugFunctions(List.of(new NoiseGeneratorSettings.DebugFunctionEntry("N", router.finalDensity()))));
    }
}
