package net.nebular.survivalmod;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.nebular.survivalmod.advancements.ModAdvancementProvider;
import net.nebular.survivalmod.datagen.*;
import net.nebular.survivalmod.sound.ModJukeboxSongsProvider;
import net.nebular.survivalmod.sound.ModSoundsProvider;
import net.nebular.survivalmod.worldgen.ModWorldGen;

public class SurvivalModDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        var pack = fabricDataGenerator.createPack();

        pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModBlockTagsProvider::new);
        pack.addProvider(ModItemTagsProvider::new);
        pack.addProvider(ModBlockLootTableProvider::new);
        pack.addProvider(ModRecipeProvider::new);
        pack.addProvider(ModAdvancementProvider::new);
        pack.addProvider(ModWorldGen::new);
        pack.addProvider(ModRegistryDataProvider::new);
        pack.addProvider(ModPaintingsTagsProvider::new);
        pack.addProvider(ModSoundsProvider::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        registryBuilder.add(Registries.PAINTING_VARIANT, ModPaintings::bootstrap);
        registryBuilder.add(Registries.JUKEBOX_SONG, ModJukeboxSongsProvider::bootstrap);
    }
}