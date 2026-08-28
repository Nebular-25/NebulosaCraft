package net.nebular.survivalmod.tags;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.nebular.survivalmod.SurvivalMod;

public class ModTags {
    public static class Blocks{

        private static TagKey<Block> create(String name){
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, name));
        }
    }

    public static class Items{
public static TagKey<Item> ARCANE_PLANK_CRAFTABLE = create("arcane_plank_craftable");
public static TagKey<Item> INK_BOTTLES = create("scroll_ink");
public static TagKey<Item> SHEETS = create("sheets");
public static TagKey<Item> INDUSTRIAL_ITEMS = create("industrial_items");
public static TagKey<Item> TOMATOES = create("tomatoes");
        private static TagKey<Item> create(String name){
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, name));
        }
    }
}
