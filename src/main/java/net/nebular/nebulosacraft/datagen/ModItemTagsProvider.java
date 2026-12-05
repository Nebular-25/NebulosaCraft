package net.nebular.nebulosacraft.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.nebular.nebulosacraft.block.ModBlocks;
import net.nebular.nebulosacraft.item.ModItems;
import net.nebular.nebulosacraft.tags.ModTags;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {

    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider registries) {
        tag(ModTags.Items.ARCANE_PLANK_CRAFTABLE)
                .add(ModItems.getRK(Item.byBlock(ModBlocks.ARCANE_LOG)))
                .add(ModItems.getRK(Item.byBlock(ModBlocks.STRIPPED_ARCANE_LOG)))
                .add(ModItems.getRK(Item.byBlock(ModBlocks.ARCANE_WOOD)))
                .add(ModItems.getRK(Item.byBlock(ModBlocks.STRIPPED_ARCANE_WOOD)));

        tag(ItemTags.PLANKS).add(ModItems.getRK(Item.byBlock(ModBlocks.ARCANE_PLANKS)));
        tag(ItemTags.WOODEN_STAIRS).add(ModItems.getRK(Item.byBlock(ModBlocks.ARCANE_STAIRS)));
        tag(ItemTags.WOODEN_SLABS).add(ModItems.getRK(Item.byBlock(ModBlocks.ARCANE_SLAB)));
        tag(ItemTags.WOODEN_BUTTONS).add(ModItems.getRK(Item.byBlock(ModBlocks.ARCANE_BUTTON)));
        tag(ItemTags.WOODEN_PRESSURE_PLATES).add(ModItems.getRK(Item.byBlock(ModBlocks.ARCANE_PRESSURE_PLATE)));
        tag(ItemTags.WOODEN_FENCES).add(ModItems.getRK(Item.byBlock(ModBlocks.ARCANE_FENCE)));
        tag(ItemTags.FENCE_GATES).add(ModItems.getRK(Item.byBlock(ModBlocks.ARCANE_FENCE_GATE)));
        tag(ItemTags.WOODEN_DOORS).add(ModItems.getRK(Item.byBlock(ModBlocks.ARCANE_DOOR)));
        tag(ItemTags.WOODEN_TRAPDOORS).add(ModItems.getRK(Item.byBlock(ModBlocks.ARCANE_TRAPDOOR)));

        tag(ItemTags.LOGS_THAT_BURN)
                .addTag(ModTags.Items.ARCANE_PLANK_CRAFTABLE);

        tag(ModTags.Items.MAGIC_DUST)
                .add(ModItems.getRK(ModItems.CHROMERITE_DUST))
                .add(ItemIds.GLOWSTONE_DUST)
                .add(ModItems.getRK(ModItems.AMETHYST_DUST));

        tag(ModTags.Items.ECHORITE_REPAIR)
                .add(ModItems.getRK(ModItems.ECHO_DIAMOND));

        tag(ModTags.Items.INK_BOTTLES)
                .add(ModItems.getRK(ModItems.BASIC_INK))
                .add(ModItems.getRK(ModItems.UNCOMMEN_INK))
                .add(ModItems.getRK(ModItems.GLOW_INK))
                .add(ModItems.getRK(ModItems.EPIC_INK))
                .add(ModItems.getRK(ModItems.PERFECT_INK));

        tag(ItemTags.HEAD_ARMOR).add(ModItems.getRK(ModItems.ECHORITE_HELMET));
        tag(ItemTags.CHEST_ARMOR).add(ModItems.getRK(ModItems.ECHORITE_CHESTPLATE));
        tag(ItemTags.LEG_ARMOR).add(ModItems.getRK(ModItems.ECHORITE_LEGGINGS));
        tag(ItemTags.FOOT_ARMOR).add(ModItems.getRK(ModItems.ECHORITE_BOOTS));

        tag(ItemTags.SWORDS).add(ModItems.getRK(ModItems.ECHORITE_SWORD));
        tag(ItemTags.PICKAXES).add(ModItems.getRK(ModItems.ECHORITE_PICKAXE));
        tag(ItemTags.SHOVELS).add(ModItems.getRK(ModItems.ECHORITE_SHOVEL));
        tag(ItemTags.AXES).add(ModItems.getRK(ModItems.ECHORITE_AXE));
        tag(ItemTags.HOES).add(ModItems.getRK(ModItems.ECHORITE_HOE));
        tag(ItemTags.SPEARS).add(ModItems.getRK(ModItems.ECHORITE_SPEAR));

        tag(ItemTags.LEAVES).add(ModItems.getRK(Item.byBlock(ModBlocks.ARCANE_LEAVES)));
        tag(ItemTags.SAPLINGS).add(ModItems.getRK(Item.byBlock(ModBlocks.ARCANE_SAPLING)));

        tag(ModTags.Items.TOMATOES)
                .add(ModItems.getRK(ModItems.TOMATO))
                .add(ModItems.getRK(ModItems.ROTTEN_TOMATO));

        tag(ItemTags.CREEPER_DROP_MUSIC_DISCS).add(ModItems.getRK(ModItems.WANDERING_FOR_DAYS_MUSIC_DISC));

        tag(ItemTags.PIGLIN_LOVED).add(ModItems.getRK(ModItems.GILDED_MUSIC_DISC));

        tag(ItemTags.CHICKEN_FOOD).add(ModItems.getRK(ModItems.TOMATO_SEEDS));
        tag(ItemTags.VILLAGER_PLANTABLE_SEEDS).add(ModItems.getRK(ModItems.TOMATO_SEEDS));
    }
}

