package net.nebular.survivalmod.sound;

import net.fabricmc.fabric.api.client.datagen.v1.builder.SoundTypeBuilder;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricSoundsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.nebular.survivalmod.SurvivalMod;

import java.util.concurrent.CompletableFuture;

public class ModSoundsProvider extends FabricSoundsProvider {
    public ModSoundsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registryLookup, SoundExporter exporter) {
        exporter.add(ModSounds.DISTANT_LIGHT_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.DISTANT_LIGHT_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "distant_light")).stream(true))
                .subtitle("sounds.survival-mod.distant_light"));
        exporter.add(ModSounds.WANDERING_FOR_DAYS_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.WANDERING_FOR_DAYS_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "wandering_for_days")).stream(true))
                .subtitle("sounds.survival-mod.wandering_for_days"));
        exporter.add(ModSounds.SNOW_FIELD_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.SNOW_FIELD_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "snow_field")).stream(true))
                .subtitle("sounds.survival-mod.snow_field"));
        exporter.add(ModSounds.BEGINNING_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.BEGINNING_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "beginning")).stream(true))
                .subtitle("sounds.survival-mod.beginning"));
        exporter.add(ModSounds.GILDED_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.GILDED_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "gilded")).stream(true))
                .subtitle("sounds.survival-mod.gilded"));
        exporter.add(ModSounds.LILY_PAD_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.LILY_PAD_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "lily_pad")).stream(true))
                .subtitle("sounds.survival-mod.lily_pad"));
        exporter.add(ModSounds.ANCIENT_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.ANCIENT_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "ancient")).stream(true))
                .subtitle("sounds.survival-mod.ancient"));
        exporter.add(ModSounds.WITHERED_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.WITHERED_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "withered")).stream(true))
                .subtitle("sounds.survival-mod.withered"));
        exporter.add(ModSounds.MELTING_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.MELTING_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "melting")).stream(true))
                .subtitle("sounds.survival-mod.melting"));
        exporter.add(ModSounds.BOUND_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.BOUND_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "bound")).stream(true))
                .subtitle("sounds.survival-mod.bound"));
        exporter.add(ModSounds.VOID_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.VOID_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "void")).stream(true))
                .subtitle("sounds.survival-mod.void"));
        exporter.add(ModSounds.CLAWS_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.CLAWS_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "claws")).stream(true))
                .subtitle("sounds.survival-mod.claws"));
        exporter.add(ModSounds.SKY_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.SKY_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "sky")).stream(true))
                .subtitle("sounds.survival-mod.sky"));
    }

    @Override
    public String getName() {
        return "Nebulosa Sounds";
    }
}
