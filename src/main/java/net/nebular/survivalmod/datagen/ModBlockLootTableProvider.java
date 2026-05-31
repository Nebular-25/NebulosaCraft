package net.nebular.survivalmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.CHROMERITE_BLOCK);
        dropSelf(ModBlocks.RAW_CHROMERITE_BLOCK);
        dropSelf(ModBlocks.CHROMERITE_BRICKS);
        dropSelf(ModBlocks.CHROMERITE_PILLAR);
        dropSelf(ModBlocks.ARCANE_LOG);
        dropSelf(ModBlocks.ARCANE_WOOD);
        dropSelf(ModBlocks.STRIPPED_ARCANE_LOG);
        dropSelf(ModBlocks.STRIPPED_ARCANE_WOOD);
        dropSelf(ModBlocks.ARCANE_PLANKS);
        dropSelf(ModBlocks.ARCANE_STAIRS);
        add(ModBlocks.ARCANE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.MAGIC_SCROLL_TABLE);

        add(ModBlocks.CHROMERITE_ORE, createMultipleOreDrops(ModBlocks.CHROMERITE_ORE, ModItems.RAW_CHROMERITE, 2f,4f));
        add(ModBlocks.CHROMERITE_DEEPSLATE_ORE, createMultipleOreDrops(ModBlocks.CHROMERITE_DEEPSLATE_ORE, ModItems.RAW_CHROMERITE, 3f,6f));

    }

    public LootTable.Builder createMultipleOreDrops(final Block block, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(block, (LootPoolEntryContainer.Builder)this.applyExplosionDecay(
                block, LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))));
    }
}
