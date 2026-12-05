package net.nebular.nebulosacraft.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.nebular.nebulosacraft.block.ModBlocks;
import net.nebular.nebulosacraft.tags.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {


    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRK(ModBlocks.CHROMERITE_ORE)).add(ModBlocks.getRK(ModBlocks.CHROMERITE_DEEPSLATE_ORE))
                .add(ModBlocks.getRK(ModBlocks.CHROMERITE_BLOCK)).add(ModBlocks.getRK(ModBlocks.CHROMERITE_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.ECHORITE))
                .add(ModBlocks.getRK(ModBlocks.VOID_CRYSTAL))

                .add(ModBlocks.getRK(ModBlocks.DRAGON_SANDSTONE)).add(ModBlocks.getRK(ModBlocks.DRAGON_SANDSTONE_STAIR)).add(ModBlocks.getRK(ModBlocks.DRAGON_SANDSTONE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_DRAGON_SANDSTONE)).add(ModBlocks.getRK(ModBlocks.SMOOTH_DRAGON_SANDSTONE_STAIR)).add(ModBlocks.getRK(ModBlocks.SMOOTH_DRAGON_SANDSTONE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.CUT_DRAGON_SANDSTONE)).add(ModBlocks.getRK(ModBlocks.CUT_DRAGON_SANDSTONE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.CHISELED_DRAGON_SANDSTONE))
                .add(ModBlocks.getRK(ModBlocks.VOID_STONE))

                .add(ModBlocks.getRK(ModBlocks.WARPSTONE))
                .add(ModBlocks.getRK(ModBlocks.CALIBRATED_REDSTONE_LAMP))
                .add(ModBlocks.getRK(ModBlocks.REDSTONE_LAUNCHER))


                .add(ModBlocks.getRK(ModBlocks.PEDESTAL));

        tag(BlockTags.SUPPORTS_CHORUS_PLANT)
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SANDSTONE))
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SAND))
                .add(ModBlocks.getRK(ModBlocks.VOID_STONE));
        tag(BlockTags.SUPPORTS_CHORUS_FLOWER)
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SANDSTONE))
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SAND))
                .add(ModBlocks.getRK(ModBlocks.VOID_STONE));

        tag(BlockTags.DRAGON_IMMUNE)
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SANDSTONE))
                .add(ModBlocks.getRK(ModBlocks.CUT_DRAGON_SANDSTONE))
                .add(ModBlocks.getRK(ModBlocks.CHISELED_DRAGON_SANDSTONE))
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SAND))
                .add(ModBlocks.getRK(ModBlocks.VOID_STONE));

        tag(BlockTags.BASE_STONE_NETHER)
                .add(ModBlocks.getRK(Blocks.SULFUR))
                .add(ModBlocks.getRK(Blocks.CINNABAR));

        tag(ModTags.Blocks.ECHO_BASE_BLOCKS)
                .add(ModBlocks.getRK(Blocks.PRISMARINE))
                .add(ModBlocks.getRK(Blocks.SCULK))
                .add(ModBlocks.getRK(Blocks.ICE))
                .add(ModBlocks.getRK(Blocks.PACKED_ICE))
                .add(ModBlocks.getRK(Blocks.STONE))
                .add(ModBlocks.getRK(Blocks.BLACKSTONE))
                .add(ModBlocks.getRK(Blocks.TUFF))
                .add(ModBlocks.getRK(Blocks.DEEPSLATE))
                .add(ModBlocks.getRK(Blocks.CALCITE))
                .add(ModBlocks.getRK(Blocks.SMOOTH_BASALT));

        tag(ModTags.Blocks.END_BASE_BLOCKS)
                .add(ModBlocks.getRK(Blocks.END_STONE))
                .add(ModBlocks.getRK(Blocks.OBSIDIAN))
                .add(ModBlocks.getRK(ModBlocks.VOID_STONE))
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SAND))
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SANDSTONE));

        tag(ModTags.Blocks.NEEDS_ECHORITE_TOOLS)
                .add(ModBlocks.getRK(ModBlocks.VOID_CRYSTAL));

        tag(BlockTags.INCORRECT_FOR_NETHERITE_TOOL).addTag(ModTags.Blocks.NEEDS_ECHORITE_TOOLS);
        tag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL).addTag(ModTags.Blocks.NEEDS_ECHORITE_TOOLS);
        tag(BlockTags.INCORRECT_FOR_IRON_TOOL).addTag(ModTags.Blocks.NEEDS_ECHORITE_TOOLS);
        tag(BlockTags.INCORRECT_FOR_STONE_TOOL).addTag(ModTags.Blocks.NEEDS_ECHORITE_TOOLS);
        tag(BlockTags.INCORRECT_FOR_COPPER_TOOL).addTag(ModTags.Blocks.NEEDS_ECHORITE_TOOLS);
        tag(BlockTags.INCORRECT_FOR_GOLD_TOOL).addTag(ModTags.Blocks.NEEDS_ECHORITE_TOOLS);
        tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL).addTag(ModTags.Blocks.NEEDS_ECHORITE_TOOLS);

        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ModBlocks.getRK(ModBlocks.QUICKSAND))
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SAND));

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.getRK(ModBlocks.WARPSTONE));

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.getRK(ModBlocks.CHROMERITE_ORE)).add(ModBlocks.getRK(ModBlocks.CHROMERITE_DEEPSLATE_ORE))
                .add(ModBlocks.getRK(ModBlocks.CHROMERITE_BLOCK)).add(ModBlocks.getRK(ModBlocks.CHROMERITE_BRICKS));

        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.getRK(ModBlocks.ECHORITE));

        tag(ModTags.Blocks.ARCANE_LOGS)
                .add(ModBlocks.getRK(ModBlocks.ARCANE_LOG))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_ARCANE_LOG))
                .add(ModBlocks.getRK(ModBlocks.ARCANE_WOOD))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_ARCANE_LOG));

        tag(BlockTags.LOGS)
                .addTag(ModTags.Blocks.ARCANE_LOGS);

        tag(BlockTags.PLANKS).add(ModBlocks.getRK(ModBlocks.ARCANE_PLANKS));
        tag(BlockTags.WOODEN_STAIRS).add(ModBlocks.getRK(ModBlocks.ARCANE_STAIRS));
        tag(BlockTags.STAIRS)
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SANDSTONE_STAIR))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_DRAGON_SANDSTONE_STAIR));
        tag(BlockTags.WOODEN_SLABS).add(ModBlocks.getRK(ModBlocks.ARCANE_SLAB));
        tag(BlockTags.SLABS)
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SANDSTONE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_DRAGON_SANDSTONE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.CUT_DRAGON_SANDSTONE_SLAB));
        tag(BlockTags.WOODEN_BUTTONS).add(ModBlocks.getRK(ModBlocks.ARCANE_BUTTON));
        tag(BlockTags.WOODEN_PRESSURE_PLATES).add(ModBlocks.getRK(ModBlocks.ARCANE_PRESSURE_PLATE));
        tag(BlockTags.WOODEN_FENCES).add(ModBlocks.getRK(ModBlocks.ARCANE_FENCE));
        tag(BlockTags.FENCE_GATES).add(ModBlocks.getRK(ModBlocks.ARCANE_FENCE_GATE));
        tag(BlockTags.WOODEN_DOORS).add(ModBlocks.getRK(ModBlocks.ARCANE_DOOR));
        tag(BlockTags.WOODEN_TRAPDOORS).add(ModBlocks.getRK(ModBlocks.ARCANE_TRAPDOOR));

        tag(BlockTags.LEAVES).add(ModBlocks.getRK(ModBlocks.ARCANE_LEAVES));
        tag(BlockTags.FLOWER_POTS).add(ModBlocks.getRK(ModBlocks.POTTED_ARCANE_SAPLING));

        tag(BlockTags.CROPS).add(ModBlocks.getRK(ModBlocks.TOMATO_CROP));
    }
}
