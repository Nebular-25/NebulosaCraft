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
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.CHROMERITE_ORE)
                .add(ModBlocks.CHROMERITE_DEEPSLATE_ORE)
                .add(ModBlocks.CHROMERITE_BLOCK)
                .add(ModBlocks.RAW_CHROMERITE_BLOCK)
                .add(ModBlocks.CHROMERITE_BRICKS)
                .add(ModBlocks.CHROMERITE_PILLAR);

        valueLookupBuilder(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.CHROMERITE_ORE)
                .add(ModBlocks.CHROMERITE_DEEPSLATE_ORE)
                .add(ModBlocks.CHROMERITE_BLOCK)
                .add(ModBlocks.RAW_CHROMERITE_BLOCK)
                .add(ModBlocks.CHROMERITE_BLOCK)
                .add(ModBlocks.CHROMERITE_BRICKS)
                .add(ModBlocks.CHROMERITE_PILLAR);

        valueLookupBuilder(BlockTags.LOGS)
                .add(ModBlocks.ARCANE_LOG)
                .add(ModBlocks.ARCANE_WOOD)
                .add(ModBlocks.STRIPPED_ARCANE_LOG)
                .add(ModBlocks.STRIPPED_ARCANE_WOOD);

        valueLookupBuilder(BlockTags.PLANKS)
                .add(ModBlocks.ARCANE_PLANKS)
                .add(ModBlocks.MAGIC_SCROLL_TABLE);

        valueLookupBuilder(BlockTags.WOODEN_STAIRS)
                .add(ModBlocks.ARCANE_STAIRS);

        valueLookupBuilder(BlockTags.WOODEN_SLABS)
                .add(ModBlocks.ARCANE_SLAB);
    }
}
