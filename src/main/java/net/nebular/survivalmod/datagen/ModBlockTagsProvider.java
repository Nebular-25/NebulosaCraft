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

        valueLookupBuilder(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ModBlocks.QUICKSAND);

        valueLookupBuilder(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.IRON_COPPER_CASING);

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
                .add(ModBlocks.ARCANE_PLANKS);
        valueLookupBuilder(BlockTags.WOODEN_STAIRS)
                .add(ModBlocks.ARCANE_STAIRS);
        valueLookupBuilder(BlockTags.WOODEN_SLABS)
                .add(ModBlocks.ARCANE_SLAB);
        valueLookupBuilder(BlockTags.WOODEN_BUTTONS)
                .add(ModBlocks.ARCANE_BUTTON);
        valueLookupBuilder(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(ModBlocks.ARCANE_PRESSURE_PLATE);
        valueLookupBuilder(BlockTags.WOODEN_FENCES)
                .add(ModBlocks.ARCANE_FENCE);
        valueLookupBuilder(BlockTags.FENCE_GATES)
                .add(ModBlocks.ARCANE_FENCE_GATE);
        valueLookupBuilder(BlockTags.WOODEN_DOORS)
                .add(ModBlocks.ARCANE_DOOR);
        valueLookupBuilder(BlockTags.WOODEN_TRAPDOORS)
                .add(ModBlocks.ARCANE_TRAPDOOR);

        valueLookupBuilder(BlockTags.ICE_SPIKE_REPLACEABLE)
                .add(ModBlocks.SUSPICIOUS_ICE);
        valueLookupBuilder(BlockTags.LEAVES)
                .add(ModBlocks.ARCANE_LEAVES);
    }
}
