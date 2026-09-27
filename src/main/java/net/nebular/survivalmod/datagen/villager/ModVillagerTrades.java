package net.nebular.survivalmod.datagen.villager;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.level.block.Blocks;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.item.ModItems;

import java.util.List;
import java.util.Optional;

public class ModVillagerTrades {
    public static final ResourceKey<VillagerTrade> FARMER_1_TOMATO_EMERALD = createKey("farmer/1/tomato_emerald");

    public static final ResourceKey<VillagerTrade> CLERIC_5_DRAGON_SCALE_EMERALD = createKey("farmer/5/dragon_scale_emerald");
    public static final ResourceKey<VillagerTrade> CLERIC_5_DRAGON_TOOTH_EMERALD = createKey("farmer/5/dragon_tooth_emerald");
    public static final ResourceKey<VillagerTrade> CLERIC_5_DRAGON_WING_EMERALD = createKey("farmer/5/dragon_wing_emerald");

    public static final ResourceKey<VillagerTrade> MUSICIAN_1_NOTE_BLOCK_EMERALD = createKey("musician/1/note_block_emerald");
    public static final ResourceKey<VillagerTrade> MUSICIAN_1_DISC_13 = createKey("musician/1/disc_13");
    public static final ResourceKey<VillagerTrade> MUSICIAN_1_DISC_CAT = createKey("musician/1/disc_cat");
    public static final ResourceKey<VillagerTrade> MUSICIAN_1_DISC_BLOCKS = createKey("musician/1/disc_blocks");
    public static final ResourceKey<VillagerTrade> MUSICIAN_1_DISC_WARD = createKey("musician/1/disc_ward");
    public static final ResourceKey<VillagerTrade> MUSICIAN_1_DISC_MALL = createKey("musician/1/disc_mall");
    public static final ResourceKey<VillagerTrade> MUSICIAN_1_DISC_SNOW_FIELD = createKey("musician/1/disc_snow_field");

    public static final ResourceKey<VillagerTrade> MUSICIAN_2_JUKEBOX_EMERALD = createKey("musician/2/jukebox_emerald");
    public static final ResourceKey<VillagerTrade> MUSICIAN_2_DISC_CHIRP = createKey("musician/2/disc_chirp");
    public static final ResourceKey<VillagerTrade> MUSICIAN_2_DISC_MELLOHI = createKey("musician/2/disc_mellohi");
    public static final ResourceKey<VillagerTrade> MUSICIAN_2_DISC_STALL = createKey("musician/2/disc_stall");
    public static final ResourceKey<VillagerTrade> MUSICIAN_2_DISC_STRAD = createKey("musician/2/disc_strad");
    public static final ResourceKey<VillagerTrade> MUSICIAN_2_DISC_11 = createKey("musician/2/disc_11");
    public static final ResourceKey<VillagerTrade> MUSICIAN_2_DISC_WAIT = createKey("musician/2/disc_wait");
    public static final ResourceKey<VillagerTrade> MUSICIAN_2_DISC_OTHERSIDE = createKey("musician/2/disc_otherside");
    public static final ResourceKey<VillagerTrade> MUSICIAN_2_DISC_WANDERING = createKey("musician/2/disc_wandering");
    public static final ResourceKey<VillagerTrade> MUSICIAN_2_DISC_LILY_PAD = createKey("musician/2/disc_lily_pad");

    public static final ResourceKey<VillagerTrade> MUSICIAN_3_BELL_EMERALD = createKey("musician/3/bell_emerald");
    public static final ResourceKey<VillagerTrade> MUSICIAN_3_SHARD_EMERALD = createKey("musician/3/shard_emerald");
    public static final ResourceKey<VillagerTrade> MUSICIAN_3_DISC_CREATOR = createKey("musician/3/disc_creator");
    public static final ResourceKey<VillagerTrade> MUSICIAN_3_DISC_CREATOR_MUSICBOX = createKey("musician/3/disc_creator_musicbox");
    public static final ResourceKey<VillagerTrade> MUSICIAN_3_DISC_5 = createKey("musician/3/disc_5");
    public static final ResourceKey<VillagerTrade> MUSICIAN_3_DISC_RELIC = createKey("musician/3/disc_relic");
    public static final ResourceKey<VillagerTrade> MUSICIAN_3_DISC_PRECIPICE = createKey("musician/3/disc_precipice");
    public static final ResourceKey<VillagerTrade> MUSICIAN_3_DISC_LAVA_CHICKEN = createKey("musician/3/disc_lava_chicken");
    public static final ResourceKey<VillagerTrade> MUSICIAN_3_DISC_BOUNCE = createKey("musician/3/disc_bounce");
    public static final ResourceKey<VillagerTrade> MUSICIAN_3_DISC_ANCIENT = createKey("musician/3/disc_ancient");

    public static final ResourceKey<VillagerTrade> MUSICIAN_4_DISC_PIGSTEP = createKey("musician/4/disc_pigstep");
    public static final ResourceKey<VillagerTrade> MUSICIAN_4_DISC_TEARS = createKey("musician/4/disc_tears");
    public static final ResourceKey<VillagerTrade> MUSICIAN_4_DISC_GILDED = createKey("musician/4/disc_gilded");
    public static final ResourceKey<VillagerTrade> MUSICIAN_4_DISC_WITHERED = createKey("musician/4/disc_withered");
    public static final ResourceKey<VillagerTrade> MUSICIAN_4_DISC_MELTING = createKey("musician/4/disc_melting");
    public static final ResourceKey<VillagerTrade> MUSICIAN_4_DISC_BOUND = createKey("musician/4/disc_bound");

    public static final ResourceKey<VillagerTrade> MUSICIAN_5_DISC_DISTANT_LIGHT = createKey("musician/5/disc_distant_light");
    public static final ResourceKey<VillagerTrade> MUSICIAN_5_DISC_BEGGING = createKey("musician/5/disc_begging");
    public static final ResourceKey<VillagerTrade> MUSICIAN_5_DISC_VOID = createKey("musician/5/disc_void");
    public static final ResourceKey<VillagerTrade> MUSICIAN_5_DISC_CLAWS = createKey("musician/5/disc_claws");

    public static void bootstrap(BootstrapContext<VillagerTrade> context) {
        context.register(FARMER_1_TOMATO_EMERALD, new VillagerTrade(
                new TradeCost(ModItems.TOMATO, 20), new ItemStackTemplate(Items.EMERALD),
                12, 8, 0.05f, Optional.empty(), List.of()));

        context.register(CLERIC_5_DRAGON_SCALE_EMERALD, new VillagerTrade(
                new TradeCost(ModItems.ENDER_DRAGON_SCALE, 1), new ItemStackTemplate(Items.EMERALD, 5),
                10, 15, 0.2f, Optional.empty(), List.of()));
        context.register(CLERIC_5_DRAGON_TOOTH_EMERALD, new VillagerTrade(
                new TradeCost(ModItems.ENDER_DRAGON_TOOTH, 1), new ItemStackTemplate(Items.EMERALD, 8),
                10, 15, 0.2f, Optional.empty(), List.of()));
        context.register(CLERIC_5_DRAGON_WING_EMERALD, new VillagerTrade(
                new TradeCost(ModItems.ENDER_DRAGON_WING, 1), new ItemStackTemplate(Items.EMERALD, 12),
                10, 20, 0.3f, Optional.empty(), List.of()));

        addMusicianTrades(context);
    }

    private static ResourceKey<VillagerTrade> createKey(String name) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, name));
    }

    public static void addMusicianTrades(BootstrapContext<VillagerTrade> context){
        context.register(MUSICIAN_1_NOTE_BLOCK_EMERALD, new VillagerTrade(
                new TradeCost(Blocks.NOTE_BLOCK, 5), new ItemStackTemplate(Items.EMERALD, 3),
                12, 8, 0.01f, Optional.empty(), List.of()));
        context.register(MUSICIAN_1_DISC_13, new VillagerTrade(
                new TradeCost(Items.EMERALD, 3), new ItemStackTemplate(Items.MUSIC_DISC_13),
                2, 8, 0.05f, Optional.empty(), List.of()));
        context.register(MUSICIAN_1_DISC_CAT, new VillagerTrade(
                new TradeCost(Items.EMERALD, 5), new ItemStackTemplate(Items.MUSIC_DISC_CAT),
                2, 8, 0.05f, Optional.empty(), List.of()));
        context.register(MUSICIAN_1_DISC_WARD, new VillagerTrade(
                new TradeCost(Items.EMERALD, 3), new ItemStackTemplate(Items.MUSIC_DISC_WARD),
                2, 8, 0.05f, Optional.empty(), List.of()));
        context.register(MUSICIAN_1_DISC_BLOCKS, new VillagerTrade(
                new TradeCost(Items.EMERALD, 3), new ItemStackTemplate(Items.MUSIC_DISC_BLOCKS),
                2, 8, 0.05f, Optional.empty(), List.of()));
        context.register(MUSICIAN_1_DISC_MALL, new VillagerTrade(
                new TradeCost(Items.EMERALD, 3), new ItemStackTemplate(Items.MUSIC_DISC_MALL),
                2, 8, 0.05f, Optional.empty(), List.of()));
        context.register(MUSICIAN_1_DISC_SNOW_FIELD, new VillagerTrade(
                new TradeCost(Items.EMERALD, 5), new ItemStackTemplate(ModItems.SNOW_FIELD_MUSIC_DISC),
                2, 8, 0.05f, Optional.empty(), List.of()));

        context.register(MUSICIAN_2_JUKEBOX_EMERALD, new VillagerTrade(
                new TradeCost(Blocks.JUKEBOX, 1), new ItemStackTemplate(Items.EMERALD, 8),
                12, 16, 0.015f, Optional.empty(), List.of()));
        context.register(MUSICIAN_2_DISC_11, new VillagerTrade(
                new TradeCost(Items.EMERALD, 5), new ItemStackTemplate(Items.MUSIC_DISC_11),
                2, 16, 0.07f, Optional.empty(), List.of()));
        context.register(MUSICIAN_2_DISC_MELLOHI, new VillagerTrade(
                new TradeCost(Items.EMERALD, 8), new ItemStackTemplate(Items.MUSIC_DISC_MELLOHI),
                2, 16, 0.07f, Optional.empty(), List.of()));
        context.register(MUSICIAN_2_DISC_CHIRP, new VillagerTrade(
                new TradeCost(Items.EMERALD, 8), new ItemStackTemplate(Items.MUSIC_DISC_CHIRP),
                2, 16, 0.07f, Optional.empty(), List.of()));
        context.register(MUSICIAN_2_DISC_STALL, new VillagerTrade(
                new TradeCost(Items.EMERALD, 8), new ItemStackTemplate(Items.MUSIC_DISC_STAL),
                2, 16, 0.07f, Optional.empty(), List.of()));
        context.register(MUSICIAN_2_DISC_STRAD, new VillagerTrade(
                new TradeCost(Items.EMERALD, 5), new ItemStackTemplate(Items.MUSIC_DISC_STRAD),
                2, 16, 0.07f, Optional.empty(), List.of()));
        context.register(MUSICIAN_2_DISC_WAIT, new VillagerTrade(
                new TradeCost(Items.EMERALD, 5), new ItemStackTemplate(Items.MUSIC_DISC_WAIT),
                2, 16, 0.07f, Optional.empty(), List.of()));
        context.register(MUSICIAN_2_DISC_OTHERSIDE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 8), new ItemStackTemplate(Items.MUSIC_DISC_OTHERSIDE),
                2, 16, 0.07f, Optional.empty(), List.of()));
        context.register(MUSICIAN_2_DISC_WANDERING, new VillagerTrade(
                new TradeCost(Items.EMERALD, 8), new ItemStackTemplate(ModItems.WANDERING_FOR_DAYS_MUSIC_DISC),
                2, 16, 0.07f, Optional.empty(), List.of()));
        context.register(MUSICIAN_2_DISC_LILY_PAD, new VillagerTrade(
                new TradeCost(Items.EMERALD, 8), new ItemStackTemplate(ModItems.LILY_PAD_MUSIC_DISC),
                2, 16, 0.07f, Optional.empty(), List.of()));

        context.register(MUSICIAN_3_BELL_EMERALD, new VillagerTrade(
                new TradeCost(Items.BELL, 1), new ItemStackTemplate(Items.EMERALD, 10),
                12, 24, 0.03f, Optional.empty(), List.of()));
        context.register(MUSICIAN_3_SHARD_EMERALD, new VillagerTrade(
                new TradeCost(Items.DISC_FRAGMENT_5, 1), new ItemStackTemplate(Items.EMERALD, 1),
                12, 24, 0.02f, Optional.empty(), List.of()));
        context.register(MUSICIAN_3_DISC_5, new VillagerTrade(
                new TradeCost(Items.EMERALD, 8), new ItemStackTemplate(Items.MUSIC_DISC_5),
                2, 24, 0.09f, Optional.empty(), List.of()));
        context.register(MUSICIAN_3_DISC_CREATOR, new VillagerTrade(
                new TradeCost(Items.EMERALD, 11), new ItemStackTemplate(Items.MUSIC_DISC_CREATOR),
                2, 24, 0.09f, Optional.empty(), List.of()));
        context.register(MUSICIAN_3_DISC_CREATOR_MUSICBOX, new VillagerTrade(
                new TradeCost(Items.EMERALD, 11), new ItemStackTemplate(Items.MUSIC_DISC_CREATOR_MUSIC_BOX),
                2, 24, 0.09f, Optional.empty(), List.of()));
        context.register(MUSICIAN_3_DISC_RELIC, new VillagerTrade(
                new TradeCost(Items.EMERALD, 11), new ItemStackTemplate(Items.MUSIC_DISC_RELIC),
                2, 24, 0.09f, Optional.empty(), List.of()));
        context.register(MUSICIAN_3_DISC_PRECIPICE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 11), new ItemStackTemplate(Items.MUSIC_DISC_PRECIPICE),
                2, 24, 0.09f, Optional.empty(), List.of()));
        context.register(MUSICIAN_3_DISC_LAVA_CHICKEN, new VillagerTrade(
                new TradeCost(Items.EMERALD, 11), new ItemStackTemplate(Items.MUSIC_DISC_LAVA_CHICKEN),
                2, 24, 0.09f, Optional.empty(), List.of()));
        context.register(MUSICIAN_3_DISC_BOUNCE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 8), new ItemStackTemplate(Items.MUSIC_DISC_BOUNCE),
                2, 24, 0.09f, Optional.empty(), List.of()));
        context.register(MUSICIAN_3_DISC_ANCIENT, new VillagerTrade(
                new TradeCost(Items.EMERALD, 11), new ItemStackTemplate(ModItems.ANCIENT_MUSIC_DISC),
                2, 24, 0.09f, Optional.empty(), List.of()));

        context.register(MUSICIAN_4_DISC_PIGSTEP, new VillagerTrade(
                new TradeCost(Items.EMERALD, 14), new ItemStackTemplate(Items.MUSIC_DISC_PIGSTEP),
                2, 32, 0.12f, Optional.empty(), List.of()));
        context.register(MUSICIAN_4_DISC_TEARS, new VillagerTrade(
                new TradeCost(Items.EMERALD, 14), new ItemStackTemplate(Items.MUSIC_DISC_TEARS),
                2, 32, 0.12f, Optional.empty(), List.of()));
        context.register(MUSICIAN_4_DISC_GILDED, new VillagerTrade(
                new TradeCost(Items.EMERALD, 14), new ItemStackTemplate(ModItems.GILDED_MUSIC_DISC),
                2, 32, 0.12f, Optional.empty(), List.of()));
        context.register(MUSICIAN_4_DISC_WITHERED, new VillagerTrade(
                new TradeCost(Items.EMERALD, 11), new ItemStackTemplate(ModItems.WITHERED_MUSIC_DISC),
                2, 32, 0.12f, Optional.empty(), List.of()));
        context.register(MUSICIAN_4_DISC_MELTING, new VillagerTrade(
                new TradeCost(Items.EMERALD, 14), new ItemStackTemplate(ModItems.MELTING_MUSIC_DISC),
                2, 32, 0.12f, Optional.empty(), List.of()));
        context.register(MUSICIAN_4_DISC_BOUND, new VillagerTrade(
                new TradeCost(Items.EMERALD, 14), new ItemStackTemplate(ModItems.BOUND_MUSIC_DISC),
                2, 32, 0.12f, Optional.empty(), List.of()));

        context.register(MUSICIAN_5_DISC_DISTANT_LIGHT, new VillagerTrade(
                new TradeCost(Items.EMERALD, 17), new ItemStackTemplate(ModItems.DISTANT_LIGHT_MUSIC_DISC),
                2, 40, 0.15f, Optional.empty(), List.of()));
        context.register(MUSICIAN_5_DISC_BEGGING, new VillagerTrade(
                new TradeCost(Items.EMERALD, 17), new ItemStackTemplate(ModItems.BEGINNING_MUSIC_DISC),
                2, 40, 0.15f, Optional.empty(), List.of()));
        context.register(MUSICIAN_5_DISC_VOID, new VillagerTrade(
                new TradeCost(Items.EMERALD, 14), new ItemStackTemplate(ModItems.VOID_MUSIC_DISC),
                2, 40, 0.15f, Optional.empty(), List.of()));
        context.register(MUSICIAN_5_DISC_CLAWS, new VillagerTrade(
                new TradeCost(Items.EMERALD, 17), new ItemStackTemplate(ModItems.CLAWS_MUSIC_DISC),
                2, 40, 0.15f, Optional.empty(), List.of()));
    }
}
