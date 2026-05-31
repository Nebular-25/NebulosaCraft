package net.nebular.survivalmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.tags.ModTags;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {

    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider registries) {
        valueLookupBuilder(ItemTags.PLANKS)
                .add(Item.byBlock(ModBlocks.ARCANE_PLANKS));

        valueLookupBuilder(ModTags.Items.ARCANE_PLANK_CRAFTABLE)
                .add(Item.byBlock(ModBlocks.ARCANE_LOG))
                .add(Item.byBlock(ModBlocks.STRIPPED_ARCANE_LOG))
                .add(Item.byBlock(ModBlocks.ARCANE_WOOD))
                .add(Item.byBlock(ModBlocks.STRIPPED_ARCANE_WOOD));

        valueLookupBuilder(ItemTags.WOODEN_STAIRS)
                .add(Item.byBlock(ModBlocks.ARCANE_STAIRS));

        valueLookupBuilder(ItemTags.WOODEN_SLABS)
                .add(Item.byBlock(ModBlocks.ARCANE_SLAB));

        valueLookupBuilder(ItemTags.LOGS_THAT_BURN)
                .add(Item.byBlock(ModBlocks.ARCANE_LOG))
                .add(Item.byBlock(ModBlocks.STRIPPED_ARCANE_LOG))
                .add(Item.byBlock(ModBlocks.ARCANE_WOOD))
                .add(Item.byBlock(ModBlocks.STRIPPED_ARCANE_WOOD));
    }
}

