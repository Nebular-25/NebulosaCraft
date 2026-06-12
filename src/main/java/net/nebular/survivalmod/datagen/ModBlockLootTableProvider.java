package net.nebular.survivalmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.BonusLevelTableCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.item.ModItems;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelfWhenSilkTouch(ModBlocks.QUICKSAND);
        dropSelf(ModBlocks.CHROMERITE_BLOCK);
        dropSelf(ModBlocks.RAW_CHROMERITE_BLOCK);
        dropSelf(ModBlocks.CHROMERITE_BRICKS);
        dropSelf(ModBlocks.CHROMERITE_PILLAR);

        add(ModBlocks.STAR_BERRY_BUSH, createBushDrops(ModItems.STAR_BERRY,1f,5f));

        add(ModBlocks.ARCANE_LEAVES, createLeavesWithLootDrops(ModBlocks.ARCANE_LEAVES, ModBlocks.STAR_BERRY_BUSH, 1f, ModItems.GLOW_LEAF, 2f, 10f));
        dropSelf(ModBlocks.ARCANE_LOG);
        dropSelf(ModBlocks.ARCANE_WOOD);
        dropSelf(ModBlocks.STRIPPED_ARCANE_LOG);
        dropSelf(ModBlocks.STRIPPED_ARCANE_WOOD);
        dropSelf(ModBlocks.ARCANE_PLANKS);
        dropSelf(ModBlocks.ARCANE_STAIRS);
        add(ModBlocks.ARCANE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.ARCANE_PRESSURE_PLATE);
        dropSelf(ModBlocks.ARCANE_BUTTON);
        dropSelf(ModBlocks.ARCANE_FENCE);
        dropSelf(ModBlocks.ARCANE_FENCE_GATE);
        add(ModBlocks.ARCANE_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.ARCANE_TRAPDOOR);

        add(ModBlocks.CHROMERITE_ORE, createMultipleOreDrops(ModBlocks.CHROMERITE_ORE, ModItems.CHROMERITE_DUST, 2f,4f));
        add(ModBlocks.CHROMERITE_DEEPSLATE_ORE, createMultipleOreDrops(ModBlocks.CHROMERITE_DEEPSLATE_ORE, ModItems.CHROMERITE_DUST, 3f,6f));

        dropSelf(ModBlocks.IRON_COPPER_CASING);
    }

    public LootTable.Builder createMultipleOreDrops(final Block block, Item drop, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(block, (LootPoolEntryContainer.Builder) Objects.requireNonNull(this.applyExplosionDecay(
                block, LootItem.lootTableItem(drop)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE))))));
    }

    public LootTable.Builder createLeavesWithLootDrops(final Block original, final Block sapling, final float saplingChances, Item loot, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createLeavesDrops(original, sapling, saplingChances).withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).when(this.doesNotHaveShearsOrSilkTouch()).add(((LootPoolSingletonContainer.Builder)this.applyExplosionCondition(original, LootItem.lootTableItem(loot)))
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))));
    }

    public LootTable.Builder createBushDrops(final Item cropDrop, float minDrops, float maxDrops) {
        return this.createSingleItemTable(cropDrop, UniformGenerator.between(minDrops, maxDrops));
    }
    public void dropSelfWhenSilkTouch(final Block block) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
            this.dropWhenSilkTouch(block);
    }
}