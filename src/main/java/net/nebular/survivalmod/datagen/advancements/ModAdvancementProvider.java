package net.nebular.survivalmod.datagen.advancements;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.*;
import net.minecraft.client.tutorial.OpenInventoryTutorialStep;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.item.ModItems;
import net.nebular.survivalmod.tags.ModTags;
import net.nebular.survivalmod.worldgen.dimension.ModDimensions;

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
                        Component.literal("Nebulosa"), Component.literal("Discover the magic of this mod and more"),
                        Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID,"gui/advancements/backgrounds/nebulosa"),
                        AdvancementType.TASK,
                        false, false, false
                )
                .addCriterion("get_crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(Items.CRAFTING_TABLE))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "root_nebulosa_advancement"));

        AdvancementHolder getMagicDust = Advancement.Builder.advancement().parent(rootNebulosaAdvancement).display(
                        ModItems.CHROMERITE_DUST,
                        Component.literal("Dust it off"), Component.literal("Obtain any kind of magic dust"),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("got_magic_dust", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, ModTags.Items.MAGIC_DUST)))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "got_magic_dust"));

        AdvancementHolder eatAmethystDust = Advancement.Builder.advancement().parent(getMagicDust).display(
                        ModItems.AMETHYST_DUST,
                        Component.literal("Why..."), Component.literal("Eat Amethyst Dust"),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("eat_amethyst_dust", ConsumeItemTrigger.TriggerInstance.usedItem(ItemPredicate.Builder.item().of(items, ModItems.AMETHYST_DUST)))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "eat_amethyst_dust"));


        AdvancementHolder usedPedestal = Advancement.Builder.advancement().parent(getMagicDust).display(
                        ModBlocks.PEDESTAL.asItem(),
                        Component.literal("It's ritual stuff"), Component.literal("Use a pedestal"),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("used_pedestal", ModCriterions.PEDESTAL_DONE.createCriterion(new PedestalCriterion.Conditions(Optional.empty())))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "used_pedestal"));

        AdvancementHolder enterEchoPortal = Advancement.Builder.advancement().parent(usedPedestal).display(
                        ModBlocks.ECHO_PORTAL.asItem(),
                        Component.literal("You know I was joking? Right?"), Component.literal("Enter the echo"),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("enter_echo_portal", ModCriterions.ECHO_PORTAL_USE.createCriterion(new EchoPortalCriterion.Conditions(Optional.empty())))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "enter_echo_portal"));


        AdvancementHolder useWarpCompass = Advancement.Builder.advancement().parent(createPlaceholder(Identifier.withDefaultNamespace("adventure/use_lodestone"))).display(
                        ModBlocks.WARPSTONE.asItem(),
                        Component.literal("Who needs walking?"), Component.literal("Teleport to a Warpstone using a Warp Compass"),
                        AdvancementType.TASK,
                        true, true, false
                )
                .addCriterion("useWarpCompass", ModCriterions.USE_WARP_COMPASS.createCriterion(new WarpCriterion.Conditions(Optional.empty())))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "use_warp_compass"));

        AdvancementHolder getAllMusicDisc = Advancement.Builder.advancement().parent(createPlaceholder(Identifier.withDefaultNamespace("adventure/play_jukebox_in_meadows"))).display(
                        ModItems.CLAWS_MUSIC_DISC,
                        Component.literal("Music of the dimensions"), Component.literal("Find all 35 Music Discs"),
                        AdvancementType.CHALLENGE,
                        true, true, false
                )
                .rewards(AdvancementRewards.Builder.experience(340))
                .addCriterion("got_13_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_13)).addCriterion("got_cat_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CAT)).addCriterion("got_blocks_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_BLOCKS)).addCriterion("got_chirp_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CHIRP)).addCriterion("got_far_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_FAR)).addCriterion("got_mall_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_MALL)).addCriterion("got_mellohi_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_MELLOHI)).addCriterion("got_stal_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_STAL)).addCriterion("got_strad_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_STRAD)).addCriterion("got_ward_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_WARD)).addCriterion("got_11_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_11)).addCriterion("got_wait_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_WAIT)).addCriterion("got_pigstep_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_PIGSTEP)).addCriterion("got_creator_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CREATOR)).addCriterion("got_otherside_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_OTHERSIDE)).addCriterion("got_creatormb_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_CREATOR_MUSIC_BOX)).addCriterion("got_5_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_5)).addCriterion("got_relic_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_RELIC)).addCriterion("got_pre_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_PRECIPICE)).addCriterion("got_tears_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_TEARS)).addCriterion("got_lava_chicken_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_LAVA_CHICKEN)).addCriterion("got_bounce_disc", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MUSIC_DISC_BOUNCE))
                .addCriterion("got_distant_light_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.DISTANT_LIGHT_MUSIC_DISC)).addCriterion("got_wandering_for_days_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.WANDERING_FOR_DAYS_MUSIC_DISC)).addCriterion("got_snow_field_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.SNOW_FIELD_MUSIC_DISC)).addCriterion("got_beginning_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BEGINNING_MUSIC_DISC)).addCriterion("got_gilded_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.GILDED_MUSIC_DISC)).addCriterion("got_lily_pad_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.LILY_PAD_MUSIC_DISC)).addCriterion("got_ancient_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ANCIENT_MUSIC_DISC)).addCriterion("got_withered_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.WITHERED_MUSIC_DISC)).addCriterion("got_melting_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.MELTING_MUSIC_DISC)).addCriterion("got_bound_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BOUND_MUSIC_DISC)).addCriterion("got_void_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.VOID_MUSIC_DISC)).addCriterion("got_claws_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CLAWS_MUSIC_DISC)).addCriterion("got_sky_disc", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.SKY_MUSIC_DISC))
                .save(consumer, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "got_all_music_discs"));
    }
}
