package net.nebular.survivalmod.datagen.villager;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.item.trading.TradeSet;
import net.minecraft.world.item.trading.TradeSets;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.tags.ModTags;

import java.util.Optional;

public class ModTradeSets {
    public static final ResourceKey<TradeSet> MUSICIAN_LEVEL_1 = create("musician_level_1");
    public static final ResourceKey<TradeSet> MUSICIAN_LEVEL_2 = create("musician_level_2");
    public static final ResourceKey<TradeSet> MUSICIAN_LEVEL_3 = create("musician_level_3");
    public static final ResourceKey<TradeSet> MUSICIAN_LEVEL_4 = create("musician_level_4");
    public static final ResourceKey<TradeSet> MUSICIAN_LEVEL_5 = create("musician_level_5");

    public static void bootstrap(BootstrapContext<TradeSet> context) {
        register(context, MUSICIAN_LEVEL_1, ModTags.Trades.MUSICIAN_LEVEL_1);
        register(context, MUSICIAN_LEVEL_2, ModTags.Trades.MUSICIAN_LEVEL_2);
        register(context, MUSICIAN_LEVEL_3, ModTags.Trades.MUSICIAN_LEVEL_3);
        register(context, MUSICIAN_LEVEL_4, ModTags.Trades.MUSICIAN_LEVEL_4);
        register(context, MUSICIAN_LEVEL_5, ModTags.Trades.MUSICIAN_LEVEL_5);
    }

        private static ResourceKey<TradeSet> create(final String id) {
        return ResourceKey.create(Registries.TRADE_SET, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, id));
    }

    public static Holder.Reference<TradeSet> register(final BootstrapContext<TradeSet> context,
                                                      final ResourceKey<TradeSet> resourceKey, final TagKey<VillagerTrade> tradeTag) {
        return register(context, resourceKey, tradeTag, ContextIntProviders.exactly(2));
    }

    public static Holder.Reference<TradeSet> register(final BootstrapContext<TradeSet> context, final ResourceKey<TradeSet> resourceKey,
                                                      final TagKey<VillagerTrade> tradeTag, final Holder<ContextIntProvider> numberProvider) {
        return context.register(resourceKey, new TradeSet(context.lookup(Registries.VILLAGER_TRADE).getOrThrow(tradeTag),
                numberProvider, false, Optional.of(resourceKey.identifier().withPrefix("trade_set/"))));
    }
}
