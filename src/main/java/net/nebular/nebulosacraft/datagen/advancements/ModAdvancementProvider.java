package net.nebular.nebulosacraft.datagen.advancements;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.advancements.triggers.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.advancements.packs.VanillaAdventureAdvancements;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.block.ModBlocks;
import net.nebular.nebulosacraft.entity.ModEntities;
import net.nebular.nebulosacraft.item.ModItems;
import net.nebular.nebulosacraft.tags.ModTags;
import net.nebular.nebulosacraft.worldgen.biomes.ModEchoBiomes;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementProvider extends FabricAdvancementProvider {
    public ModAdvancementProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer) {
        var items = registries.lookupOrThrow(Registries.ITEM);
        var blocks = registries.lookupOrThrow(Registries.BLOCK);

        AdvancementHolder rootNebulosaAdvancement = Advancement.Builder.advancement().rootDisplay(
                        ModBlocks.CHROMERITE_ORE.asItem(),
                        Component.literal("Nebulosa"), Component.literal("Explore, craft and have fun :]"),
                        Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID,"gui/advancements/backgrounds/nebulosa"),
                        AdvancementType.TASK,
                        false, false, false
                )
                .addCriterion("get_crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(Items.CRAFTING_TABLE))
                .save(consumer, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "root_nebulosa_advancement"));

        AdvancementHolder getMagicDust = Advancement.Builder.advancement().parent(rootNebulosaAdvancement).display(
                        ModItems.CHROMERITE_DUST,
                        Component.literal("Dust it off"), Component.literal("Obtain any kind of magic dust"),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("got_magic_dust", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, ModTags.Items.MAGIC_DUST)))
                .save(consumer, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "got_magic_dust"));

        AdvancementHolder tameLevabo = Advancement.Builder.advancement().parent(rootNebulosaAdvancement).display(
                        ModItems.LEVABO_SPAWN_EGG,
                        Component.literal("That's a weird looking chicken"), Component.literal("Tame a Levabo"),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("tamed_levabo", TameAnimalTrigger.TriggerInstance.tamedAnimal(EntityPredicate.Builder.entity().of(registries.lookupOrThrow(Registries.ENTITY_TYPE), ModEntities.LEVABO)))
                .save(consumer, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "tamed_levabo"));

        AdvancementHolder eatAmethystDust = Advancement.Builder.advancement().parent(getMagicDust).display(
                        ModItems.AMETHYST_DUST,
                        Component.literal("Why..."), Component.literal("Eat Amethyst Dust"),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("eat_amethyst_dust", ConsumeItemTrigger.TriggerInstance.usedItem(ItemPredicate.Builder.item().of(items, ModItems.AMETHYST_DUST)))
                .save(consumer, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "eat_amethyst_dust"));


        AdvancementHolder usedPedestal = Advancement.Builder.advancement().parent(getMagicDust).display(
                        ModBlocks.PEDESTAL.asItem(),
                        Component.literal("It's ritual stuff"), Component.literal("Use a pedestal"),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("used_pedestal", ModCriterions.PEDESTAL_DONE.createCriterion(new PedestalCriterion.Conditions(Optional.empty())))
                .save(consumer, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "used_pedestal"));

        AdvancementHolder enterEchoPortal = Advancement.Builder.advancement().parent(usedPedestal).display(
                        ModBlocks.ECHO_PORTAL.asItem(),
                        Component.literal("The deepest darks"), Component.literal("Enter the echo"),
                        AdvancementType.GOAL,
                        true, true, false
                )
                .addCriterion("enter_echo_portal", ModCriterions.ECHO_PORTAL_USE.createCriterion(new EchoPortalCriterion.Conditions(Optional.empty())))
                .save(consumer, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "enter_echo_portal"));

        AdvancementHolder getEchorite = Advancement.Builder.advancement().parent(enterEchoPortal).display(
                        ModBlocks.ECHORITE.asItem(),
                        Component.literal("Echo of the depths"), Component.literal("Mine Echorite"),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("got_echorite", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.ECHORITE))
                .save(consumer, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "got_echorite"));

        Advancement.Builder exploredEcho = Advancement.Builder.advancement().parent(enterEchoPortal).display(
                Items.ECHO_SHARD,
                Component.literal("What more to see"), Component.literal("Explore every Echo biome"),
                AdvancementType.CHALLENGE,
                true, true, false);

        VanillaAdventureAdvancements.addBiomes(exploredEcho, registries.lookupOrThrow(Registries.BIOME), ModEchoBiomes.echo_biomes)
                .save(consumer, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "explore_echo"));

        AdvancementHolder getEchoDiamond = Advancement.Builder.advancement().parent(getEchorite).display(
                        ModItems.ECHO_DIAMOND,
                        Component.literal("Echo forged"), Component.literal("Make an Echo Diamond"),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("got_echo_diamond", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ECHO_DIAMOND))
                .save(consumer, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "got_echo_diamond"));

        AdvancementHolder getEchoriteArmor = Advancement.Builder.advancement().parent(getEchoDiamond).display(
                        ModItems.ECHORITE_CHESTPLATE,
                        Component.literal("Otherworldly Armor"), Component.literal("Make a full set of Echorite Armor"),
                        AdvancementType.CHALLENGE,
                        true, true, false
                )
                .addCriterion("got_echorite_helmet", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ECHORITE_HELMET))
                .addCriterion("got_echorite_chestplate", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ECHORITE_CHESTPLATE))
                .addCriterion("got_echorite_leggings", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ECHORITE_LEGGINGS))
                .addCriterion("got_echorite_boots", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ECHORITE_BOOTS))
                .rewards(AdvancementRewards.Builder.experience(500))
                .save(consumer, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "got_echorite_armor"));

        AdvancementHolder getEchoriteHoe = Advancement.Builder.advancement().parent(getEchoDiamond).display(
                        ModItems.ECHORITE_HOE,
                        Component.literal("What is even the point of this"), Component.literal("Make an Echorite Hoe"),
                        AdvancementType.CHALLENGE,
                        true, true, false
                )
                .addCriterion("got_echorite_hoe", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ECHORITE_HOE))
                .rewards(AdvancementRewards.Builder.experience(100))
                .save(consumer, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "got_echorite_hoe"));


        AdvancementHolder useWarpCompass = Advancement.Builder.advancement().parent(createPlaceholder(Identifier.withDefaultNamespace("adventure/use_lodestone"))).display(
                        ModBlocks.WARPSTONE.asItem(),
                        Component.literal("Who needs walking?"), Component.literal("Teleport to a Warpstone using a Warp Compass"),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("useWarpCompass", ModCriterions.USE_WARP_COMPASS.createCriterion(new WarpCriterion.Conditions(Optional.empty())))
                .save(consumer, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "use_warp_compass"));

        AdvancementHolder getAllMusicDisc = Advancement.Builder.advancement().parent(createPlaceholder(Identifier.withDefaultNamespace("adventure/play_jukebox_in_meadows"))).display(
                        ModItems.CLAWS_MUSIC_DISC,
                        Component.literal("Music of the dimensions"), Component.literal("Find all 35 Music Discs"),
                        AdvancementType.CHALLENGE,
                        true, true, false
                )
                .rewards(AdvancementRewards.Builder.experience(340))
                .addCriterion("got_13_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_13)).addCriterion("got_cat_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CAT)).addCriterion("got_blocks_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_BLOCKS)).addCriterion("got_chirp_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CHIRP)).addCriterion("got_far_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_FAR)).addCriterion("got_mall_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_MALL)).addCriterion("got_mellohi_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_MELLOHI)).addCriterion("got_stal_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_STAL)).addCriterion("got_strad_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_STRAD)).addCriterion("got_ward_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_WARD)).addCriterion("got_11_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_11)).addCriterion("got_wait_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_WAIT)).addCriterion("got_pigstep_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_PIGSTEP)).addCriterion("got_creator_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CREATOR)).addCriterion("got_otherside_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_OTHERSIDE)).addCriterion("got_creator_mb_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CREATOR_MUSIC_BOX)).addCriterion("got_5_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_5)).addCriterion("got_relic_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_RELIC)).addCriterion("got_pre_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_PRECIPICE)).addCriterion("got_tears_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_TEARS)).addCriterion("got_lava_chicken_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_LAVA_CHICKEN)).addCriterion("got_bounce_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_BOUNCE))
                .addCriterion("got_distant_light_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.DISTANT_LIGHT_MUSIC_DISC)).addCriterion("got_wandering_for_days_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.WANDERING_FOR_DAYS_MUSIC_DISC)).addCriterion("got_snow_field_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.SNOW_FIELD_MUSIC_DISC)).addCriterion("got_beginning_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BEGINNING_MUSIC_DISC)).addCriterion("got_gilded_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.GILDED_MUSIC_DISC)).addCriterion("got_lily_pad_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.LILY_PAD_MUSIC_DISC)).addCriterion("got_ancient_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ANCIENT_MUSIC_DISC)).addCriterion("got_withered_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.WITHERED_MUSIC_DISC)).addCriterion("got_melting_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.MELTING_MUSIC_DISC)).addCriterion("got_bound_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BOUND_MUSIC_DISC)).addCriterion("got_void_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.VOID_MUSIC_DISC)).addCriterion("got_claws_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CLAWS_MUSIC_DISC)).addCriterion("got_sky_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.SKY_MUSIC_DISC))
                .save(consumer, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "got_all_music_discs"));
    }
}
