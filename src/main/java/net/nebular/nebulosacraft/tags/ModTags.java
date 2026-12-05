package net.nebular.nebulosacraft.tags;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.level.block.Block;
import net.nebular.nebulosacraft.NebulosaCraft;

public class ModTags {
    public static class Blocks{
        public static TagKey<Block> ARCANE_LOGS = create("arcane_logs");
        public static TagKey<Block> ECHO_BASE_BLOCKS = create("echo_base_blocks");
        public static TagKey<Block> END_BASE_BLOCKS = create("end_base_blocks");

        public static TagKey<Block> NEEDS_ECHORITE_TOOLS = create("needs_echorite_tools");
        public static TagKey<Block> INCORRECT_FOR_ECHORITE_TOOLS = create("incorrect_for_echorite_tools");

        private static TagKey<Block> create(String name){
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name));
        }
    }

    public static class Items{
        public static TagKey<Item> ARCANE_PLANK_CRAFTABLE = create("arcane_plank_craftable");

        public static TagKey<Item> INK_BOTTLES = create("scroll_ink");
        public static TagKey<Item> ECHORITE_REPAIR = create("echorite_repair");
        public static TagKey<Item> TOMATOES = create("tomatoes");
        public static TagKey<Item> MAGIC_DUST = create("magic_dust");



        private static TagKey<Item> create(String name){
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name));
        }
    }

    public static class Trades{
        public static TagKey<VillagerTrade> MUSICIAN_LEVEL_1 = create("musician_level_1");
        public static TagKey<VillagerTrade> MUSICIAN_LEVEL_2 = create("musician_level_2");
        public static TagKey<VillagerTrade> MUSICIAN_LEVEL_3 = create("musician_level_3");
        public static TagKey<VillagerTrade> MUSICIAN_LEVEL_4 = create("musician_level_4");
        public static TagKey<VillagerTrade> MUSICIAN_LEVEL_5 = create("musician_level_5");

        private static TagKey<VillagerTrade> create(String name){
            return TagKey.create(Registries.VILLAGER_TRADE, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name));
        }
    }
}
