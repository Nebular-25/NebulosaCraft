package net.nebular.nebulosacraft.worldgen.biomes.region;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.worldgen.biomes.ModBiomes;
import terrablender.api.Region;
import terrablender.api.RegionType;

import java.util.function.Consumer;

public class EchoRegion extends Region{
    public EchoRegion(String name, RegionType type, int weight) {
        super(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name), type, weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        // Add our custom biome to the region
        this.addBiome(mapper,
                Climate.Parameter.point(-0.1f),
                Climate.Parameter.point(0.15f),
                Climate.Parameter.point(0f),
                Climate.Parameter.point(0f),
                Climate.Parameter.point(0f),
                Climate.Parameter.point(0.1f),
                0f, ModBiomes.PRISMARINE_PLAINS);

        this.addBiome(mapper,
                Climate.Parameter.point(0.2f),
                Climate.Parameter.point(0.1f),
                Climate.Parameter.point(0f),
                Climate.Parameter.point(0f),
                Climate.Parameter.point(0f),
                Climate.Parameter.point(0f),
                0f, ModBiomes.GLOWING_FOREST);

        this.addBiome(mapper,
                Climate.Parameter.point(-0.2f),
                Climate.Parameter.point(0.0f),
                Climate.Parameter.point(0f),
                Climate.Parameter.point(0f),
                Climate.Parameter.point(0f),
                Climate.Parameter.point(0.1f),
                0f, ModBiomes.VOID_STRIPES);

        this.addBiome(mapper,
                Climate.Parameter.point(0.0f),
                Climate.Parameter.point(0.15f),
                Climate.Parameter.point(0f),
                Climate.Parameter.point(0f),
                Climate.Parameter.point(0f),
                Climate.Parameter.point(0.1f),
                0f, ModBiomes.DEEPEST_OCEAN);
    }
}
