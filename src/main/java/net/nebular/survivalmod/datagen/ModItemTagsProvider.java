package net.nebular.survivalmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.item.ModItems;
import net.nebular.survivalmod.tags.ModTags;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {

    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider registries) {
        valueLookupBuilder(ModTags.Items.ARCANE_PLANK_CRAFTABLE)
                .add(Item.byBlock(ModBlocks.ARCANE_LOG))
                .add(Item.byBlock(ModBlocks.STRIPPED_ARCANE_LOG))
                .add(Item.byBlock(ModBlocks.ARCANE_WOOD))
                .add(Item.byBlock(ModBlocks.STRIPPED_ARCANE_WOOD));

        valueLookupBuilder(ItemTags.PLANKS)
                .add(Item.byBlock(ModBlocks.ARCANE_PLANKS));
        valueLookupBuilder(ItemTags.WOODEN_STAIRS)
                .add(Item.byBlock(ModBlocks.ARCANE_STAIRS));
        valueLookupBuilder(ItemTags.WOODEN_SLABS)
                .add(Item.byBlock(ModBlocks.ARCANE_SLAB));
        valueLookupBuilder(ItemTags.WOODEN_BUTTONS)
                .add(Item.byBlock(ModBlocks.ARCANE_BUTTON));
        valueLookupBuilder(ItemTags.WOODEN_PRESSURE_PLATES)
                .add(Item.byBlock(ModBlocks.ARCANE_PRESSURE_PLATE));
        valueLookupBuilder(ItemTags.WOODEN_FENCES)
                .add(Item.byBlock(ModBlocks.ARCANE_FENCE));
        valueLookupBuilder(ItemTags.FENCE_GATES)
                .add(Item.byBlock(ModBlocks.ARCANE_FENCE_GATE));
        valueLookupBuilder(ItemTags.WOODEN_DOORS)
                .add(Item.byBlock(ModBlocks.ARCANE_DOOR));
        valueLookupBuilder(ItemTags.WOODEN_TRAPDOORS)
                .add(Item.byBlock(ModBlocks.ARCANE_TRAPDOOR));

        valueLookupBuilder(ItemTags.LOGS_THAT_BURN)
                .add(Item.byBlock(ModBlocks.ARCANE_LOG))
                .add(Item.byBlock(ModBlocks.STRIPPED_ARCANE_LOG))
                .add(Item.byBlock(ModBlocks.ARCANE_WOOD))
                .add(Item.byBlock(ModBlocks.STRIPPED_ARCANE_WOOD));

        valueLookupBuilder(ModTags.Items.INK_BOTTLES)
                .add(ModItems.BASIC_INK)
                .add(ModItems.UNCOMMEN_INK)
                .add(ModItems.GLOW_INK)
                .add(ModItems.EPIC_INK)
                .add(ModItems.PERFECT_INK);

        valueLookupBuilder(ItemTags.LEAVES)
                .add(Item.byBlock(ModBlocks.ARCANE_LEAVES));

        valueLookupBuilder(ModTags.Items.SHEETS)
                .add(ModItems.COPPER_SHEET)
                .add(ModItems.GOLD_SHEET);

        valueLookupBuilder(ModTags.Items.INDUSTRIAL_ITEMS)
                .add(ModItems.COPPER_SHEET)
                .add(ModItems.GOLD_SHEET)
                .add(ModItems.IRON_AND_COPPER_INGOT)
                .add(ModItems.IRON_COPPER_ALLOY)
                .add(Item.byBlock(ModBlocks.IRON_COPPER_CASING))
                .add(ModItems.CHROMERITE_DUST);
    }
}

