package net.nebular.nebulosacraft.sound;

import net.fabricmc.fabric.api.client.datagen.v1.builder.SoundTypeBuilder;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricSoundsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.nebular.nebulosacraft.NebulosaCraft;

import java.util.concurrent.CompletableFuture;

public class ModSoundsProvider extends FabricSoundsProvider {
    public ModSoundsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registryLookup, SoundExporter exporter) {
        exporter.add(ModSounds.DISTANT_LIGHT_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.DISTANT_LIGHT_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "distant_light")).stream(true))
                .subtitle("sounds.nebulosa-craft.distant_light"));
        exporter.add(ModSounds.WANDERING_FOR_DAYS_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.WANDERING_FOR_DAYS_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "wandering_for_days")).stream(true))
                .subtitle("sounds.nebulosa-craft.wandering_for_days"));
        exporter.add(ModSounds.SNOW_FIELD_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.SNOW_FIELD_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "snow_field")).stream(true))
                .subtitle("sounds.nebulosa-craft.snow_field"));
        exporter.add(ModSounds.BEGINNING_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.BEGINNING_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "beginning")).stream(true))
                .subtitle("sounds.nebulosa-craft.beginning"));
        exporter.add(ModSounds.GILDED_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.GILDED_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "gilded")).stream(true))
                .subtitle("sounds.nebulosa-craft.gilded"));
        exporter.add(ModSounds.LILY_PAD_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.LILY_PAD_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "lily_pad")).stream(true))
                .subtitle("sounds.nebulosa-craft.lily_pad"));
        exporter.add(ModSounds.ANCIENT_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.ANCIENT_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "ancient")).stream(true))
                .subtitle("sounds.nebulosa-craft.ancient"));
        exporter.add(ModSounds.WITHERED_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.WITHERED_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "withered")).stream(true))
                .subtitle("sounds.nebulosa-craft.withered"));
        exporter.add(ModSounds.MELTING_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.MELTING_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "melting")).stream(true))
                .subtitle("sounds.nebulosa-craft.melting"));
        exporter.add(ModSounds.BOUND_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.BOUND_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "bound")).stream(true))
                .subtitle("sounds.nebulosa-craft.bound"));
        exporter.add(ModSounds.VOID_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.VOID_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "void")).stream(true))
                .subtitle("sounds.nebulosa-craft.void"));
        exporter.add(ModSounds.CLAWS_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.CLAWS_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "claws")).stream(true))
                .subtitle("sounds.nebulosa-craft.claws"));
        exporter.add(ModSounds.SKY_MUSIC_DISC, SoundTypeBuilder.of(ModSounds.SKY_MUSIC_DISC.value())
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "sky")).stream(true))
                .subtitle("sounds.nebulosa-craft.sky"));
    }

    @Override
    public String getName() {
        return "Nebulosa Sounds";
    }
}
