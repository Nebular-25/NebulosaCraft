package net.nebular.survivalmod.datagen.advancements;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.ConsumeItemTrigger;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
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

import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementProvider extends FabricAdvancementProvider {
    public ModAdvancementProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider registryLookup, Consumer<AdvancementHolder> consumer) {
        AdvancementHolder rootEnchantingAdvancement = Advancement.Builder.advancement().display(
                        Blocks.BOOKSHELF,
                        Component.literal("Enchanting"), Component.literal("Take your first steps into enchanting"),
                        Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID,"gui/advancements/backgrounds/enchanting"),
                        AdvancementType.TASK,
                        false, false, false
                )
                .addCriterion("got_ink", InventoryChangeTrigger.TriggerInstance.hasItems(new ItemPredicate.Builder[]{ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), ModTags.Items.INK_BOTTLES)}))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "root_enchanting_advancement"));

        AdvancementHolder getInk = Advancement.Builder.advancement().parent(rootEnchantingAdvancement).display(
                        ModItems.BASIC_INK,
                        Component.literal("Splatoon"), Component.literal("Use bottles to make ink"),
                        (Identifier)null,
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("got_ink", InventoryChangeTrigger.TriggerInstance.hasItems(new ItemPredicate.Builder[]{ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), ModTags.Items.INK_BOTTLES)}))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "got_ink"));

        AdvancementHolder drinkInk = Advancement.Builder.advancement().parent(getInk).display(
                        ModItems.EPIC_INK,
                        Component.literal("Tide Pod Challenge"), Component.literal("Drink a bottle of ink"),
                        (Identifier)null,
                        AdvancementType.GOAL,
                        true, true, true
                )
                .addCriterion("drank_ink", ConsumeItemTrigger.TriggerInstance.usedItem(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), ModTags.Items.INK_BOTTLES)))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "drank_ink"));

        AdvancementHolder getEnchantingTable = Advancement.Builder.advancement().parent(getInk).display(
                        Items.ENCHANTING_TABLE,
                        Component.literal("I've been enchanted"), Component.literal("Craft an enchanting table"),
                        null,
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("got_enchanting_table", InventoryChangeTrigger.TriggerInstance.hasItems(Items.ENCHANTING_TABLE))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "got_enchanting_table"));

        AdvancementHolder getEnchantedBook = Advancement.Builder.advancement().parent(getInk).display(
                        Items.ENCHANTED_BOOK,
                        Component.literal("Book of Ancient Powers"), Component.literal("Obtain an enchanted book"),
                        null,
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("got_enchanted_book", InventoryChangeTrigger.TriggerInstance.hasItems(Items.ENCHANTED_BOOK))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "got_enchanted_book"));

        AdvancementHolder brewBrewingCauldron = Advancement.Builder.advancement().parent(rootEnchantingAdvancement).display(
                        ModBlocks.BREWING_CAULDRON,
                        Component.literal("Brew the stew"), Component.literal("Brew a potion using a Brewing Cauldron"),
                        null,
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("brew_potion", ModCriterions.BREWING_CAULDRON_DONE_BREWING.createCriterion(new BrewingCauldronCriterion.Conditions(Optional.empty())))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "brew_potion"));

        AdvancementHolder useWarpCompass = Advancement.Builder.advancement().parent(createPlaceholder(Identifier.withDefaultNamespace("adventure/use_lodestone"))).display(
                        ModBlocks.WARPSTONE,
                        Component.literal("Who needs walking?"), Component.literal("Teleport to a Warpstone using a Warp Compass"),
                        null,
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("useWarpCompass", ModCriterions.USE_WARP_COMPASS.createCriterion(new WarpCriterion.Conditions(Optional.empty())))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "use_warp_compass"));

        AdvancementHolder openEgg = Advancement.Builder.advancement().parent(createPlaceholder(Identifier.withDefaultNamespace("end/dragon_egg"))).display(
                        ModBlocks.WORLD_EATER_EGG,
                        Component.literal("What have you done..."), Component.literal("Use an Anvil to open an World Eater Egg"),
                        null,
                        AdvancementType.GOAL,
                        true, true, false
                )
                .addCriterion("open_world_eater_egg", ModCriterions.WORLD_EATER_EGG_OPEN.createCriterion(new WorldEaterEggOpenCriterion.Conditions(Optional.empty())))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "open_world_eater_egg"));

        AdvancementHolder getAllMusicDisc = Advancement.Builder.advancement().parent(createPlaceholder(Identifier.withDefaultNamespace("adventure/play_jukebox_in_meadows"))).display(
                        ModItems.CLAWS_MUSIC_DISC,
                        Component.literal("Music of the dimensions"), Component.literal("Find all 34 Music Discs"),
                        null,
                        AdvancementType.CHALLENGE,
                        true, true, false
                )
                .rewards(AdvancementRewards.Builder.experience(340))
                .addCriterion("got_13_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_13)).addCriterion("got_cat_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CAT)).addCriterion("got_blocks_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_BLOCKS)).addCriterion("got_chirp_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CHIRP)).addCriterion("got_far_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_FAR)).addCriterion("got_mall_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_MALL)).addCriterion("got_mellohi_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_MELLOHI)).addCriterion("got_stal_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_STAL)).addCriterion("got_strad_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_STRAD)).addCriterion("got_ward_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_WARD)).addCriterion("got_11_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_11)).addCriterion("got_wait_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_WAIT)).addCriterion("got_pigstep_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_PIGSTEP)).addCriterion("got_creator_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CREATOR)).addCriterion("got_otherside_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_OTHERSIDE)).addCriterion("got_creatormb_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CREATOR_MUSIC_BOX)).addCriterion("got_5_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_5)).addCriterion("got_relic_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_RELIC)).addCriterion("got_pre_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_PRECIPICE)).addCriterion("got_tears_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_TEARS)).addCriterion("got_lava_chicken_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_LAVA_CHICKEN)).addCriterion("got_bounce_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_BOUNCE))
                .addCriterion("got_distant_light_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.DISTANT_LIGHT_MUSIC_DISC)).addCriterion("got_wandering_for_days_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.WANDERING_FOR_DAYS_MUSIC_DISC)).addCriterion("got_snow_field_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.SNOW_FIELD_MUSIC_DISC)).addCriterion("got_beginning_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BEGINNING_MUSIC_DISC)).addCriterion("got_gilded_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.GILDED_MUSIC_DISC)).addCriterion("got_lily_pad_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.LILY_PAD_MUSIC_DISC)).addCriterion("got_ancient_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ANCIENT_MUSIC_DISC)).addCriterion("got_withered_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.WITHERED_MUSIC_DISC)).addCriterion("got_melting_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.MELTING_MUSIC_DISC)).addCriterion("got_bound_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BOUND_MUSIC_DISC)).addCriterion("got_void_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.VOID_MUSIC_DISC)).addCriterion("got_claws_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CLAWS_MUSIC_DISC))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "got_all_music_discs"));
    }
}
