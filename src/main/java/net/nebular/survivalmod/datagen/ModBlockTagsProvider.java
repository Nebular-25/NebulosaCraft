package net.nebular.survivalmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.nebular.survivalmod.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {


    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRK(ModBlocks.CHROMERITE_ORE))
                .add(ModBlocks.getRK(ModBlocks.CHROMERITE_DEEPSLATE_ORE))
                .add(ModBlocks.getRK(ModBlocks.CHROMERITE_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.RAW_CHROMERITE_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.CHROMERITE_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SANDSTONE))
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SANDSTONE_STAIR))
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SANDSTONE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_DRAGON_SANDSTONE))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_DRAGON_SANDSTONE_STAIR))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_DRAGON_SANDSTONE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.CUT_DRAGON_SANDSTONE))
                .add(ModBlocks.getRK(ModBlocks.CUT_DRAGON_SANDSTONE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.CHISELED_DRAGON_SANDSTONE))
                .add(ModBlocks.getRK(ModBlocks.VOID_STONE))
                .add(ModBlocks.getRK(ModBlocks.WARPSTONE));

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

        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ModBlocks.getRK(ModBlocks.QUICKSAND))
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SAND));

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.getRK(ModBlocks.WARPSTONE));

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.getRK(ModBlocks.CHROMERITE_ORE))
                .add(ModBlocks.getRK(ModBlocks.CHROMERITE_DEEPSLATE_ORE))
                .add(ModBlocks.getRK(ModBlocks.CHROMERITE_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.RAW_CHROMERITE_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.CHROMERITE_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.CHROMERITE_BRICKS));

        tag(BlockTags.LOGS)
                .add(ModBlocks.getRK(ModBlocks.ARCANE_LOG))
                .add(ModBlocks.getRK(ModBlocks.ARCANE_WOOD))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_ARCANE_LOG))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_ARCANE_WOOD));
        tag(BlockTags.PLANKS)
                .add(ModBlocks.getRK(ModBlocks.ARCANE_PLANKS));
        tag(BlockTags.WOODEN_STAIRS)
                .add(ModBlocks.getRK(ModBlocks.ARCANE_STAIRS));
        tag(BlockTags.STAIRS)
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SANDSTONE_STAIR))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_DRAGON_SANDSTONE_STAIR));
        tag(BlockTags.WOODEN_SLABS)
                .add(ModBlocks.getRK(ModBlocks.ARCANE_SLAB));
        tag(BlockTags.SLABS)
                .add(ModBlocks.getRK(ModBlocks.DRAGON_SANDSTONE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_DRAGON_SANDSTONE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.CUT_DRAGON_SANDSTONE_SLAB));
        tag(BlockTags.WOODEN_BUTTONS)
                .add(ModBlocks.getRK(ModBlocks.ARCANE_BUTTON));
        tag(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(ModBlocks.getRK(ModBlocks.ARCANE_PRESSURE_PLATE));
        tag(BlockTags.WOODEN_FENCES)
                .add(ModBlocks.getRK(ModBlocks.ARCANE_FENCE));
        tag(BlockTags.FENCE_GATES)
                .add(ModBlocks.getRK(ModBlocks.ARCANE_FENCE_GATE));
        tag(BlockTags.WOODEN_DOORS)
                .add(ModBlocks.getRK(ModBlocks.ARCANE_DOOR));
        tag(BlockTags.WOODEN_TRAPDOORS)
                .add(ModBlocks.getRK(ModBlocks.ARCANE_TRAPDOOR));

        tag(BlockTags.LEAVES)
                .add(ModBlocks.getRK(ModBlocks.ARCANE_LEAVES));

        tag(BlockTags.CROPS)
                .add(ModBlocks.getRK(ModBlocks.TOMATO_CROP));
    }
}
