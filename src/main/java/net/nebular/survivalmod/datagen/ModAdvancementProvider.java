package net.nebular.survivalmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.criterion.InventoryChangeTrigger;
import net.minecraft.advancements.criterion.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.item.ModItems;
import net.nebular.survivalmod.tags.ModTags;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementProvider extends FabricAdvancementProvider {
    public ModAdvancementProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider registryLookup, Consumer<AdvancementHolder> consumer) {
        AdvancementHolder rootIndustrialAdvancement = Advancement.Builder.advancement().display(
                        Blocks.BLAST_FURNACE,
                        Component.literal("Industrial Age"), Component.literal("Factories and Machines will be your future."),
                        Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID,"gui/advancements/backgrounds/industrial"),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("root_industrial_advancement", InventoryChangeTrigger.TriggerInstance.hasItems(new ItemPredicate.Builder[]{net.minecraft.advancements.criterion.ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), ModTags.Items.INDUSTRIAL_ITEMS)}))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "root_industrial_advancement"));

        AdvancementHolder getChromeriteDust = Advancement.Builder.advancement().parent(rootIndustrialAdvancement).display(
                        ModItems.CHROMERITE_DUST,
                        Component.literal("Weird looking dust"), Component.literal("Mine Chromerite ore and get some Chromerite dust"),
                        Identifier.withDefaultNamespace(""),
                        AdvancementType.TASK,
                        true, true, true
                )
                .addCriterion("got_chromerite_dust", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CHROMERITE_DUST))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "got_chromerite_dust"));

        AdvancementHolder getIronCopperAlloy = Advancement.Builder.advancement().parent(rootIndustrialAdvancement).display(
                        ModItems.IRON_COPPER_ALLOY,
                        Component.literal("Smelted to bound"), Component.literal("Make Iron-Copper Alloy"),
                        Identifier.withDefaultNamespace(""),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("got_iron_copper_alloy", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.IRON_COPPER_ALLOY))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "got_iron_copper_alloy"));

        AdvancementHolder getCasing = Advancement.Builder.advancement().parent(getIronCopperAlloy).display(
                        ModBlocks.IRON_COPPER_CASING,
                        Component.literal("Case closed"), Component.literal("Apply any alloy to striped wood to make casing"),
                        Identifier.withDefaultNamespace(""),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("got_casing", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.IRON_COPPER_CASING))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "got_casing"));

        AdvancementHolder getSheets = Advancement.Builder.advancement().parent(getCasing).display(
                        ModItems.COPPER_SHEET,
                        Component.literal("Bonk!"), Component.literal("Press any ore into a sheet"),
                        Identifier.withDefaultNamespace(""),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("got_sheet", InventoryChangeTrigger.TriggerInstance.hasItems(new ItemPredicate.Builder[]{net.minecraft.advancements.criterion.ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), ModTags.Items.SHEETS)}))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "got_sheet"));

        AdvancementHolder getAllMusicDisc = Advancement.Builder.advancement().parent(createPlaceholder(Identifier.withDefaultNamespace("adventure/play_jukebox_in_meadows"))).display(
                        Items.MUSIC_DISC_OTHERSIDE,
                        Component.literal("Music of the dimensions"), Component.literal("Find all 21 Music Discs"),
                        Identifier.withDefaultNamespace(""),
                        AdvancementType.CHALLENGE,
                        true, true, false
                )
                .rewards(AdvancementRewards.Builder.experience(210))
                .addCriterion("got_13_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_13)).addCriterion("got_cat_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CAT)).addCriterion("got_blocks_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_BLOCKS)).addCriterion("got_chirp_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CHIRP)).addCriterion("got_far_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_FAR)).addCriterion("got_mall_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_MALL)).addCriterion("got_mellohi_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_MELLOHI)).addCriterion("got_stal_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_STAL)).addCriterion("got_strad_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_STRAD)).addCriterion("got_ward_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_WARD)).addCriterion("got_11_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_11)).addCriterion("got_wait_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_WAIT)).addCriterion("got_pigstep_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_PIGSTEP)).addCriterion("got_creator_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CREATOR)).addCriterion("got_otherside_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_OTHERSIDE)).addCriterion("got_creatormb_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CREATOR_MUSIC_BOX)).addCriterion("got_5_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_5)).addCriterion("got_relic_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_RELIC)).addCriterion("got_pre_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_PRECIPICE)).addCriterion("got_tears_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_TEARS)).addCriterion("got_lava_chicken_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_LAVA_CHICKEN))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "got_all_music_discs"));
    }
}
