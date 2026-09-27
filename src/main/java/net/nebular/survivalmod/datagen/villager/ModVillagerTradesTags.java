package net.nebular.survivalmod.datagen.villager;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.VillagerTradeTags;
import net.minecraft.world.item.trading.VillagerTrade;
import net.nebular.survivalmod.tags.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModVillagerTradesTags extends FabricTagsProvider<VillagerTrade> {
    public ModVillagerTradesTags(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, Registries.VILLAGER_TRADE, registryLookupFuture);
    }

    @Override
        protected void addTags(HolderLookup.Provider registries) {
            getOrCreateRawBuilder(VillagerTradeTags.FARMER_LEVEL_1).add(TagEntry.element(ModVillagerTrades.FARMER_1_TOMATO_EMERALD.identifier()));
            getOrCreateRawBuilder(VillagerTradeTags.CLERIC_LEVEL_5).add(TagEntry.element(ModVillagerTrades.CLERIC_5_DRAGON_SCALE_EMERALD.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.CLERIC_5_DRAGON_TOOTH_EMERALD.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.CLERIC_5_DRAGON_WING_EMERALD.identifier()));

            getOrCreateRawBuilder(ModTags.Trades.MUSICIAN_LEVEL_1).add(TagEntry.element(ModVillagerTrades.MUSICIAN_1_NOTE_BLOCK_EMERALD.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_1_DISC_13.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_1_DISC_CAT.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_1_DISC_MALL.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_1_DISC_BLOCKS.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_1_DISC_WARD.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_1_DISC_SNOW_FIELD.identifier()));

            getOrCreateRawBuilder(ModTags.Trades.MUSICIAN_LEVEL_2).add(TagEntry.element(ModVillagerTrades.MUSICIAN_2_JUKEBOX_EMERALD.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_2_DISC_11.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_2_DISC_CHIRP.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_2_DISC_MELLOHI.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_2_DISC_WAIT.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_2_DISC_STALL.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_2_DISC_STRAD.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_2_DISC_OTHERSIDE.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_2_DISC_WANDERING.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_2_DISC_LILY_PAD.identifier()));

            getOrCreateRawBuilder(ModTags.Trades.MUSICIAN_LEVEL_3).add(TagEntry.element(ModVillagerTrades.MUSICIAN_3_BELL_EMERALD.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_3_SHARD_EMERALD.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_3_DISC_CREATOR.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_3_DISC_CREATOR_MUSICBOX.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_3_DISC_RELIC.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_3_DISC_PRECIPICE.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_3_DISC_LAVA_CHICKEN.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_3_DISC_BOUNCE.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_3_DISC_ANCIENT.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_3_DISC_5.identifier()));

           getOrCreateRawBuilder(ModTags.Trades.MUSICIAN_LEVEL_4)
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_4_DISC_PIGSTEP.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_4_DISC_TEARS.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_4_DISC_WITHERED.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_4_DISC_GILDED.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_4_DISC_MELTING.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_4_DISC_BOUND.identifier()));

           getOrCreateRawBuilder(ModTags.Trades.MUSICIAN_LEVEL_5)
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_5_DISC_DISTANT_LIGHT.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_5_DISC_BEGGING.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_5_DISC_VOID.identifier()))
                    .add(TagEntry.element(ModVillagerTrades.MUSICIAN_5_DISC_CLAWS.identifier()));
    }
}
