package net.nebular.survivalmod.datagen.loottable;

import net.fabricmc.fabric.api.loot.v3.FabricLootTableBuilder;
import net.fabricmc.fabric.api.loot.v3.LootTableSource;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.nebular.survivalmod.item.ModItems;

public class ModLootTableModifier {
    public static void modifyLootTables(ResourceKey<LootTable> key, FabricLootTableBuilder builder,
                                        LootTableSource lootTableSource, HolderLookup.Provider provider){
        if(key.identifier().equals(Identifier.withDefaultNamespace("blocks/soul_sand"))){
            buildLootPool(builder, ModItems.BOUND_MUSIC_DISC, 0.1f, 1, 1);
        }

        if(BuiltInLootTables.ABANDONED_MINESHAFT.equals(key)){
            buildLootPool(builder, ModItems.WANDERING_FOR_DAYS_MUSIC_DISC, 0.3f, 1, 1);
        }
        if(BuiltInLootTables.SIMPLE_DUNGEON.equals(key)){
            buildLootPool(builder, ModItems.WANDERING_FOR_DAYS_MUSIC_DISC, 0.3f, 1, 1);
        }
        if(BuiltInLootTables.JUNGLE_TEMPLE.equals(key)){
            buildLootPool(builder, ModItems.WANDERING_FOR_DAYS_MUSIC_DISC, 0.3f, 1, 1);
        }
        if(BuiltInLootTables.DESERT_PYRAMID.equals(key)){
            buildLootPool(builder, ModItems.WANDERING_FOR_DAYS_MUSIC_DISC, 0.3f, 1, 1);
        }
        if(BuiltInLootTables.IGLOO_CHEST.equals(key)){
            buildLootPool(builder, ModItems.SNOW_FIELD_MUSIC_DISC, 0.5f, 1, 1);
        }
        if(BuiltInLootTables.BASTION_TREASURE.equals(key)){
            buildLootPool(builder, ModItems.GILDED_MUSIC_DISC, 0.7f, 1, 1);
        }
        if(BuiltInLootTables.END_CITY_TREASURE.equals(key)){
            buildLootPool(builder, ModItems.DISTANT_LIGHT_MUSIC_DISC, 0.4f, 1, 1);
            buildLootPool(builder, ModItems.BEGINNING_MUSIC_DISC, 0.3f, 1, 1);
            buildLootPool(builder, ModItems.VOID_MUSIC_DISC, 0.05f, 1, 1);
        }

        if(key.identifier().equals(Identifier.withDefaultNamespace("entities/warden"))){
            buildLootPool(builder, ModItems.ANCIENT_MUSIC_DISC, 1f, 1, 1);
        }
        if(key.identifier().equals(Identifier.withDefaultNamespace("entities/wither"))){
            buildLootPool(builder, ModItems.WITHERED_MUSIC_DISC, 1f, 1, 1);
        }
        if(key.identifier().equals(Identifier.withDefaultNamespace("entities/ender_dragon"))){
            buildLootPool(builder, ModItems.CLAWS_MUSIC_DISC, 1f, 1, 1);
            buildLootPool(builder, ModItems.ENDER_DRAGON_SCALE, 0.5f, 1, 4);
            buildLootPool(builder, ModItems.ENDER_DRAGON_TOOTH, 0.3f, 2, 3);
            buildLootPool(builder, ModItems.ENDER_DRAGON_WING, 0.2f, 1, 2);
        }
    }

    public static void buildLootPool(FabricLootTableBuilder builder, Item item, float chance, int min, int max){
        if(chance == 1) {
            LootPool.Builder poolbuilder = LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1f))
                    .add(LootItem.lootTableItem(item))
                    .apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max)));
            builder.pool(poolbuilder.build());
        }else{
            LootPool.Builder poolbuilder = LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1f))
                    .when(LootItemRandomChanceCondition.randomChance(chance))
                    .add(LootItem.lootTableItem(item))
                    .apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max)));
            builder.pool(poolbuilder.build());
        }
    }
}
