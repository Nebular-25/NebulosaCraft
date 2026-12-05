package net.nebular.nebulosacraft.worldgen.biomes;

import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.material.VanillaMaterialConditions;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.material.MaterialRules;
import net.minecraft.world.level.levelgen.material.condition.MaterialCondition;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.block.ModBlocks;

import static net.minecraft.data.worldgen.Pools.createKey;

public class ModMaterialRules {
    private static final MaterialRule DRAGON_SAND = makeStateRule(ModBlocks.DRAGON_SAND);
    private static final MaterialRule DRAGON_SANDSTONE = makeStateRule(ModBlocks.DRAGON_SANDSTONE);
    private static final MaterialRule VOID_STONE = makeStateRule(ModBlocks.VOID_STONE);

    private static final MaterialRule SULFUR = makeStateRule(Blocks.SULFUR);
    private static final MaterialRule CINNABAR = makeStateRule(Blocks.CINNABAR);
    private static final MaterialRule BLACKSTONE = makeStateRule(Blocks.BLACKSTONE);
    private static final MaterialRule BASALT = makeStateRule(Blocks.BASALT);
    private static final MaterialRule BEDROCK = makeStateRule(Blocks.BEDROCK);

    private static final MaterialCondition UNDER_CEILING = MaterialRules.stoneDepthCheck(0, true, CaveSurface.CEILING);
    private static final MaterialCondition ON_FLOOR = MaterialRules.stoneDepthCheck(0, false, CaveSurface.FLOOR);
    private static final MaterialCondition UNDER_FLOOR = MaterialRules.stoneDepthCheck(0, true, CaveSurface.FLOOR);
    private static final MaterialCondition DEEP_UNDER_FLOOR = MaterialRules.stoneDepthCheck(0, true, 40, CaveSurface.FLOOR);
    private static final MaterialCondition DEEPER_UNDER_FLOOR = MaterialRules.stoneDepthCheck(0, true, 100, CaveSurface.FLOOR);

    public static final ResourceKey<MaterialRule> ECHO = createKey("echo");

    private static ResourceKey<MaterialRule> createKey(final String name) {
        return ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name));
    }

    public static void bootstrap(final BootstrapContext<MaterialRule> context) {
        context.register(ECHO, makeModEchoRules(context));
    }

    public static MaterialRule makeModNetherRules(RegistryAccess registryAccess) {

        return MaterialRules.sequence(
                MaterialRules.ifTrue(MaterialRules.verticalGradient("bedrock_floor", VerticalAnchor.bottom(), VerticalAnchor.aboveBottom(5)), BEDROCK),
                MaterialRules.ifTrue(MaterialRules.not(MaterialRules.verticalGradient("bedrock_roof", VerticalAnchor.belowTop(5), VerticalAnchor.top())), BEDROCK),

                // Then apply biome-specific rules
                MaterialRules.ifTrue(
                        MaterialRules.isBiome(registryAccess.lookupOrThrow(Registries.BIOME), ModBiomes.SULFUR_WASTES),
                        MaterialRules.sequence(
                                // the undersides of ceilings
                                MaterialRules.ifTrue(UNDER_CEILING, CINNABAR),
                                // the undersides of floors
                                MaterialRules.ifTrue(UNDER_FLOOR, MaterialRules.sequence(makeBlockPatch(Blocks.LAVA, 0.54D), makeBlockPatch(Blocks.CINNABAR, -0.01D), SULFUR)),
                                MaterialRules.ifTrue(DEEP_UNDER_FLOOR, MaterialRules.sequence(makeBlockPatch(Blocks.MAGMA_BLOCK, -0.012D), makeBlockPatch(Blocks.NETHERRACK, 0.54D), BASALT)),
                                // Default if not under a ceiling or floor
                                MaterialRules.sequence(makeBlockPatch(Blocks.CINNABAR, -0.012D), BLACKSTONE)))
        );
    }

    public static MaterialRule makeModEndRules(RegistryAccess registryAccess) {
        return MaterialRules.sequence(
                MaterialRules.ifTrue(MaterialRules.isBiome(registryAccess.lookupOrThrow(Registries.BIOME), ModBiomes.DRAGON_DESERT), MaterialRules.sequence(
                        MaterialRules.ifTrue(ON_FLOOR, DRAGON_SAND),
                        MaterialRules.ifTrue(UNDER_FLOOR, DRAGON_SANDSTONE),
                        MaterialRules.ifTrue(DEEP_UNDER_FLOOR, VOID_STONE),
                        makeStateRule(Blocks.OBSIDIAN))
        ));
    }

    public static MaterialRule makeModEchoRules(final BootstrapContext<MaterialRule> context) {

        return MaterialRules.sequence(

                // Then apply biome-specific rules
                MaterialRules.ifTrue(
                        MaterialRules.isBiome(context.lookup(Registries.BIOME), ModBiomes.PRISMARINE_PLAINS),
                        MaterialRules.sequence(

                                MaterialRules.ifTrue(MaterialRules.verticalGradient("bedrock_floor", VerticalAnchor.bottom(), VerticalAnchor.aboveBottom(5)), BEDROCK),

                                MaterialRules.ifTrue(ON_FLOOR, MaterialRules.sequence(makeBlockPatch(Blocks.PRISMARINE, 0.54D), makeBlockPatch(Blocks.SMOOTH_BASALT, -0.01D), makeBlockPatch(Blocks.SCULK, -0.02D),makeStateRule(Blocks.ICE))),
                                MaterialRules.ifTrue(UNDER_FLOOR, MaterialRules.sequence(makeBlockPatch(Blocks.PRISMARINE, -0.012D), makeBlockPatch(Blocks.PACKED_ICE, 0.54D), makeBlockPatch(Blocks.SCULK, -0.02D), makeStateRule(Blocks.CLAY))),

                                MaterialRules.ifTrue(DEEPER_UNDER_FLOOR, MaterialRules.sequence(makeBlockPatch(Blocks.SCULK, 0.54D), makeBlockPatch(Blocks.SMOOTH_BASALT, -0.1D), makeStateRule(Blocks.BLACKSTONE))),
                                // Default if not under a ceiling or floor
                                MaterialRules.sequence(makeBlockPatch(Blocks.SCULK, 0.54D), makeBlockPatch(Blocks.CALCITE, -0.01D), makeStateRule(Blocks.DEEPSLATE)))),

                MaterialRules.ifTrue(
                        MaterialRules.isBiome(context.lookup(Registries.BIOME), ModBiomes.GLOWING_FOREST),
                        MaterialRules.sequence(

                                MaterialRules.ifTrue(MaterialRules.verticalGradient("bedrock_floor", VerticalAnchor.bottom(), VerticalAnchor.aboveBottom(5)), BEDROCK),

                                MaterialRules.ifTrue(ON_FLOOR, MaterialRules.ifTrue(
                                        MaterialRules.getCondition(context.lookup(Registries.MATERIAL_CONDITION), VanillaMaterialConditions.NOT_UNDERWATER),
                                                MaterialRules.sequence(makeBlockPatch(Blocks.SCULK, 0.54D), makeStateRule(Blocks.GRASS_BLOCK)))),
                                MaterialRules.ifTrue(UNDER_FLOOR, MaterialRules.ifTrue(
                                                MaterialRules.getCondition(context.lookup(Registries.MATERIAL_CONDITION), VanillaMaterialConditions.NOT_UNDER_DEEP_WATER),
                                                MaterialRules.sequence(makeBlockPatch(Blocks.SCULK, 0.54D), makeBlockPatch(Blocks.COARSE_DIRT, -0.012D), makeStateRule(Blocks.DIRT)))),
                                MaterialRules.ifTrue(DEEP_UNDER_FLOOR, MaterialRules.sequence(makeBlockPatch(Blocks.SCULK, 0.54D), makeBlockPatch(Blocks.TUFF, -0.1D), makeStateRule(Blocks.STONE))),

                                MaterialRules.ifTrue(DEEPER_UNDER_FLOOR, MaterialRules.sequence(makeBlockPatch(Blocks.SCULK, 0.54D), makeBlockPatch(Blocks.SMOOTH_BASALT, -0.1D), makeStateRule(Blocks.BLACKSTONE))),

                                // Default if not under a ceiling or floor
                                MaterialRules.sequence(makeBlockPatch(Blocks.SCULK, 0.54D), makeBlockPatch(Blocks.CALCITE, -0.01D), makeStateRule(Blocks.DEEPSLATE)))),

                MaterialRules.ifTrue(
                        MaterialRules.isBiome(context.lookup(Registries.BIOME), ModBiomes.VOID_STRIPES),
                        MaterialRules.sequence(

                                MaterialRules.ifTrue(ON_FLOOR, MaterialRules.ifTrue(
                                        MaterialRules.getCondition(context.lookup(Registries.MATERIAL_CONDITION), VanillaMaterialConditions.NOT_UNDERWATER),
                                        MaterialRules.sequence(makeBlockPatch(Blocks.AIR, -0.02D), makeStateRule(Blocks.GRASS_BLOCK)))),
                                MaterialRules.ifTrue(UNDER_FLOOR, MaterialRules.ifTrue(
                                        MaterialRules.getCondition(context.lookup(Registries.MATERIAL_CONDITION), VanillaMaterialConditions.NOT_UNDER_DEEP_WATER),
                                        MaterialRules.sequence(makeBlockPatch(Blocks.AIR, -0.02D), makeBlockPatch(Blocks.COARSE_DIRT, -0.012D), makeStateRule(Blocks.DIRT)))),
                                MaterialRules.ifTrue(DEEP_UNDER_FLOOR, MaterialRules.sequence(makeBlockPatch(Blocks.AIR, -0.02D), makeBlockPatch(Blocks.TUFF, 0.1D), makeStateRule(Blocks.DEEPSLATE))),

                                MaterialRules.ifTrue(DEEPER_UNDER_FLOOR, MaterialRules.sequence(makeBlockPatch(Blocks.AIR, -0.02D), makeBlockPatch(Blocks.SMOOTH_BASALT, 0.1D), makeStateRule(Blocks.DEEPSLATE))),

                                // Default if not under a ceiling or floor
                                MaterialRules.sequence(makeBlockPatch(Blocks.AIR, -0.02D), makeBlockPatch(Blocks.SMOOTH_BASALT, 0.015D), makeStateRule(Blocks.BLACKSTONE)))),

                MaterialRules.ifTrue(
                        MaterialRules.isBiome(context.lookup(Registries.BIOME), ModBiomes.DEEPEST_OCEAN),
                        MaterialRules.sequence(

                                MaterialRules.ifTrue(MaterialRules.verticalGradient("bedrock_floor", VerticalAnchor.bottom(), VerticalAnchor.aboveBottom(5)), BEDROCK),

                                MaterialRules.ifTrue(UNDER_FLOOR ,MaterialRules.sequence(makeBlockPatch(Blocks.WATER, 0.5D), makeStateRule(Blocks.SAND))),
                                MaterialRules.ifTrue(DEEP_UNDER_FLOOR ,MaterialRules.sequence(makeBlockPatch(Blocks.WATER, 0.5D), makeStateRule(Blocks.CALCITE))),
                                MaterialRules.ifTrue(DEEPER_UNDER_FLOOR, MaterialRules.sequence(makeBlockPatch(Blocks.WATER, 0.1D), makeStateRule(Blocks.SMOOTH_BASALT))),

                // Default if not under a ceiling or floor
                                MaterialRules.sequence(makeBlockPatch(Blocks.WATER, -0.02D), makeStateRule(Blocks.BLACKSTONE))))
        );
    }

    public static MaterialRule makeBlockPatch(Block block, double noise){
        MaterialCondition isSuitablePatchNoise = MaterialRules.noiseCondition2d(Noises.PATCH, noise);

        return MaterialRules.ifTrue(isSuitablePatchNoise, makeStateRule(block));
    }

    private static MaterialRule makeStateRule(Block block) {
        return MaterialRules.state(block.defaultBlockState());
    }

}
