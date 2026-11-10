package net.nebular.survivalmod;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.nebular.survivalmod.datagen.advancements.ModAdvancementProvider;
import net.nebular.survivalmod.datagen.*;
import net.nebular.survivalmod.datagen.loottable.ModBlockLootTableProvider;
import net.nebular.survivalmod.datagen.recipe.ModCustomRecipeProvider;
import net.nebular.survivalmod.datagen.recipe.ModPotionRecipeProvider;
import net.nebular.survivalmod.datagen.recipe.ModRecipeProvider;
import net.nebular.survivalmod.datagen.villager.ModPOITags;
import net.nebular.survivalmod.datagen.villager.ModTradeSets;
import net.nebular.survivalmod.datagen.villager.ModVillagerTrades;
import net.nebular.survivalmod.datagen.villager.ModVillagerTradesTags;
import net.nebular.survivalmod.sound.ModJukeboxSongsProvider;
import net.nebular.survivalmod.sound.ModSoundsProvider;
import net.nebular.survivalmod.worldgen.ModFeatures;
import net.nebular.survivalmod.worldgen.ModPlacedFeature;
import net.nebular.survivalmod.worldgen.dimension.ModDimensions;
import net.nebular.survivalmod.worldgen.dimension.ModNoiseGeneratorSettings;

public class SurvivalModDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        var pack = fabricDataGenerator.createPack();

        pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModBlockTagsProvider::new);
        pack.addProvider(ModItemTagsProvider::new);
        pack.addProvider(ModBlockLootTableProvider::new);
        pack.addProvider(ModRecipeProvider::new);
        pack.addProvider(ModPotionRecipeProvider::new);
        pack.addProvider(ModCustomRecipeProvider::new);
        pack.addProvider(ModAdvancementProvider::new);
        pack.addProvider(ModRegistryDataProvider::new);
        pack.addProvider(ModPaintingsTagsProvider::new);
        pack.addProvider(ModSoundsProvider::new);
        pack.addProvider(ModVillagerTradesTags::new);
        pack.addProvider(ModPOITags::new);
        pack.addProvider(ModEquipmentAssetProvider::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        registryBuilder.add(Registries.PAINTING_VARIANT, ModPaintings::bootstrap);
        registryBuilder.add(Registries.JUKEBOX_SONG, ModJukeboxSongsProvider::bootstrap);

        registryBuilder.add(Registries.VILLAGER_TRADE, ModVillagerTrades::bootstrap);
        registryBuilder.add(Registries.TRADE_SET, ModTradeSets::bootstrap);

        registryBuilder.add(Registries.FEATURE, ModFeatures::bootstrap);
        registryBuilder.add(Registries.PLACED_FEATURE, ModPlacedFeature::bootstrap);
        registryBuilder.add(Registries.LEVEL_STEM, ModDimensions::bootstrapStem);
        registryBuilder.add(Registries.DIMENSION_TYPE, ModDimensions::bootstrapType);
        registryBuilder.add(Registries.NOISE_SETTINGS, ModNoiseGeneratorSettings::bootstrap);
    }
}