package net.nebular.nebulosacraft;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.nebular.nebulosacraft.datagen.advancements.ModAdvancementProvider;
import net.nebular.nebulosacraft.datagen.*;
import net.nebular.nebulosacraft.datagen.loottable.ModBlockLootTableProvider;
import net.nebular.nebulosacraft.datagen.recipe.ModCustomRecipeProvider;
import net.nebular.nebulosacraft.datagen.recipe.ModPotionRecipeProvider;
import net.nebular.nebulosacraft.datagen.recipe.ModRecipeProvider;
import net.nebular.nebulosacraft.datagen.villager.ModPOITags;
import net.nebular.nebulosacraft.datagen.villager.ModTradeSets;
import net.nebular.nebulosacraft.datagen.villager.ModVillagerTrades;
import net.nebular.nebulosacraft.datagen.villager.ModVillagerTradesTags;
import net.nebular.nebulosacraft.sound.ModJukeboxSongsProvider;
import net.nebular.nebulosacraft.sound.ModSoundsProvider;
import net.nebular.nebulosacraft.worldgen.ModFeatures;
import net.nebular.nebulosacraft.worldgen.ModPlacedFeature;
import net.nebular.nebulosacraft.worldgen.biomes.ModBiomes;
import net.nebular.nebulosacraft.worldgen.biomes.ModMaterialRules;
import net.nebular.nebulosacraft.worldgen.dimension.ModDimensions;
import net.nebular.nebulosacraft.worldgen.dimension.ModNoiseGeneratorSettings;

public class NebulosaCraftDataGenerator implements DataGeneratorEntrypoint {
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

        registryBuilder.add(Registries.BIOME, ModBiomes::bootstrap);
        registryBuilder.add(Registries.MATERIAL_RULE, ModMaterialRules::bootstrap);

        registryBuilder.add(Registries.NOISE_SETTINGS, ModNoiseGeneratorSettings::bootstrap);
    }
}