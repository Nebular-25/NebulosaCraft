package net.nebular.survivalmod.datagen.loottable;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.fabricmc.fabric.api.loot.v3.FabricLootTableBuilder;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.FunctionUserBuilder;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.block.custom.natural_blocks.ArcaneLeaves;
import net.nebular.survivalmod.block.custom.natural_blocks.TomatoCropBlock;
import net.nebular.survivalmod.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.CHROMERITE_BLOCK);
        dropSelf(ModBlocks.CHROMERITE_BRICKS);

        add(ModBlocks.ARCANE_LEAVES, createArcaneLeaves(ModBlocks.ARCANE_LEAVES, ModBlocks.ARCANE_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES, ModItems.GLOW_LEAF, 0f, 2f));
        dropSelf(ModBlocks.ARCANE_SAPLING);
        add(ModBlocks.POTTED_ARCANE_SAPLING, createPotFlowerItemTable(ModBlocks.ARCANE_SAPLING));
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

        LootItemCondition.Builder tomatoCropReady = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.TOMATO_CROP)
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(TomatoCropBlock.AGE, TomatoCropBlock.MAX_AGE));
        this.add(ModBlocks.TOMATO_CROP, this.createCropDrops(ModBlocks.TOMATO_CROP, ModItems.TOMATO, ModItems.TOMATO_SEEDS, tomatoCropReady)
                .withPool(LootPool.lootPool().when(tomatoCropReady).add(LootItem.lootTableItem(ModItems.ROTTEN_TOMATO).when(LootItemRandomChanceCondition.randomChance(0.06F))))
        );

        add(ModBlocks.CHROMERITE_ORE, createMultipleOreDrops(ModBlocks.CHROMERITE_ORE, ModItems.CHROMERITE_DUST, 2f,4f));
        add(ModBlocks.CHROMERITE_DEEPSLATE_ORE, createMultipleOreDrops(ModBlocks.CHROMERITE_DEEPSLATE_ORE, ModItems.CHROMERITE_DUST, 3f,6f));

        this.dropWhenSilkTouch(ModBlocks.WEAK_ICE);
        add(ModBlocks.WILD_CROP, createWildCropDrops(FabricLootTableBuilder.copyOf(LootTable.EMPTY)));
        dropSelf(ModBlocks.DRAGON_SAND);
        dropSelf(ModBlocks.DRAGON_SANDSTONE);
        dropSelf(ModBlocks.DRAGON_SANDSTONE_STAIR);
        add(ModBlocks.DRAGON_SANDSTONE_SLAB, createSlabItemTable(ModBlocks.DRAGON_SANDSTONE_SLAB));
        dropSelf(ModBlocks.SMOOTH_DRAGON_SANDSTONE);
        dropSelf(ModBlocks.SMOOTH_DRAGON_SANDSTONE_STAIR);
        add(ModBlocks.SMOOTH_DRAGON_SANDSTONE_SLAB, createSlabItemTable(ModBlocks.SMOOTH_DRAGON_SANDSTONE_SLAB));
        dropSelf(ModBlocks.CUT_DRAGON_SANDSTONE);
        add(ModBlocks.CUT_DRAGON_SANDSTONE_SLAB, createSlabItemTable(ModBlocks.CUT_DRAGON_SANDSTONE_SLAB));
        dropSelf(ModBlocks.CHISELED_DRAGON_SANDSTONE);
        dropSelf(ModBlocks.VOID_STONE);

        dropSelf(ModBlocks.WORLD_EATER_EGG);

        dropSelf(ModBlocks.WARPSTONE);

        dropSelf(ModBlocks.CALIBRATED_REDSTONE_LAMP);
        dropSelf(ModBlocks.REDSTONE_LAUNCHER);

        dropSelf(ModBlocks.BREWING_CAULDRON);
        dropSelf(ModBlocks.COPPER_CONNECTOR);
        dropSelf(ModBlocks.MANA_CONDENSER);
        dropSelf(ModBlocks.MANA_TURBINE);
    }

    public LootTable.Builder createMultipleOreDrops(final Block block, Item drop, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(block, (LootPoolEntryContainer.Builder<?>) this.applyExplosionDecay(
                block, (FunctionUserBuilder<?>) LootItem.lootTableItem(drop)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))));
    }

    public LootTable.Builder createArcaneLeaves(final Block original, final Block sapling, final float[] saplingChances, Item loot, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createLeavesDrops(original, sapling, saplingChances).withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).when(this.doesNotHaveShearsOrSilkTouch()).add(((LootPoolSingletonContainer.Builder)this.applyExplosionCondition(original, LootItem.lootTableItem(loot)))
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE))))
                ).withPool(
                LootPool.lootPool()
                        .when(
                                LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.ARCANE_LEAVES)
                                        .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(ArcaneLeaves.HAS_BERRIES, true))
                        )
                        .add(LootItem.lootTableItem(ModItems.SPLENDOR_BERRIES))
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 5.0F)))
                        .apply(ApplyBonusCount.addUniformBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE))));
    }

    public LootTable.Builder createWildCropDrops(FabricLootTableBuilder builder) {
        LootPool.Builder poolbuilder = LootPool.lootPool()
                .setRolls(ConstantValue.exactly(4))
                .add(LootItem.lootTableItem(Items.BEETROOT))
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(0, 2)))
                .add(LootItem.lootTableItem(Items.CARROT))
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(0, 2)))
                .add(LootItem.lootTableItem(Items.POTATO))
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(0, 2)))
                .add(LootItem.lootTableItem(ModItems.TOMATO))
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(0, 2)));

        return builder.pool(poolbuilder.build());
    }
}