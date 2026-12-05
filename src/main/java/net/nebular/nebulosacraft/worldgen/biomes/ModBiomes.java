package net.nebular.nebulosacraft.worldgen.biomes;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.worldgen.biomes.region.NetherRegion;
import terrablender.api.EndBiomeRegistry;
import terrablender.api.Regions;

public class ModBiomes {
    public static final ResourceKey<Biome> SULFUR_WASTES = registerBiomeKey("sulfur_wastes");
    public static final ResourceKey<Biome> DRAGON_DESERT = registerBiomeKey("dragon_desert");
    public static final ResourceKey<Biome> PRISMARINE_PLAINS = registerBiomeKey("prismarine_plains");
    public static final ResourceKey<Biome> GLOWING_FOREST = registerBiomeKey("glowing_forest");
    public static final ResourceKey<Biome> VOID_STRIPES = registerBiomeKey("void_stripes");
    public static final ResourceKey<Biome> DEEPEST_OCEAN = registerBiomeKey("deepest_ocean");

    public static void registerBiomes() {
        Regions.register(new NetherRegion(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "nebulosa_nether"), 20));

        EndBiomeRegistry.registerHighlandsBiome(DRAGON_DESERT, 20);

    }

    public static void bootstrap(BootstrapContext<Biome> context) {
        var carvers = context.lookup(Registries.CARVER);
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);

        register(context, SULFUR_WASTES, ModNetherBiomes.sulfurWastes(placedFeatures, carvers));
        register(context, DRAGON_DESERT, ModEndBiomes.dragonDesert(placedFeatures, carvers));
        register(context, PRISMARINE_PLAINS, ModEchoBiomes.prismarinePlains(placedFeatures, carvers));
        register(context, GLOWING_FOREST, ModEchoBiomes.glowingForest(placedFeatures, carvers));
        register(context, VOID_STRIPES, ModEchoBiomes.voidStripes(placedFeatures, carvers));
        register(context, DEEPEST_OCEAN, ModEchoBiomes.deepestOcean(placedFeatures, carvers));
    }

    private static void register(BootstrapContext<Biome> context, ResourceKey<Biome> key, Biome biome) {
        context.register(key, biome);
    }

    private static ResourceKey<Biome> registerBiomeKey(String name) {
        return ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name));
    }
}
