package net.nebular.nebulosacraft.sound;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Util;
import net.minecraft.world.item.JukeboxSong;
import net.nebular.nebulosacraft.NebulosaCraft;

public class ModJukeboxSongsProvider {
    public static final ResourceKey<JukeboxSong> DISTANT_LIGHT_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "distant_light"));
    public static final ResourceKey<JukeboxSong> WANDERING_FOR_DAYS_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "wandering_for_days"));
    public static final ResourceKey<JukeboxSong> SNOW_FIELD_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "snow_field"));
    public static final ResourceKey<JukeboxSong> BEGINNING_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "beginning"));
    public static final ResourceKey<JukeboxSong> GILDED_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "gilded"));
    public static final ResourceKey<JukeboxSong> LILY_PAD_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "lily_pad"));
    public static final ResourceKey<JukeboxSong> ANCIENT_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "ancient"));
    public static final ResourceKey<JukeboxSong> WITHERED_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "withered"));
    public static final ResourceKey<JukeboxSong> MELTING_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "melting"));
    public static final ResourceKey<JukeboxSong> BOUND_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "bound"));
    public static final ResourceKey<JukeboxSong> VOID_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "void"));
    public static final ResourceKey<JukeboxSong> CLAWS_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "claws"));
    public static final ResourceKey<JukeboxSong> SKY_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "sky"));

    public static void bootstrap(BootstrapContext<JukeboxSong> context) {
        register(context, DISTANT_LIGHT_KEY, ModSounds.DISTANT_LIGHT_MUSIC_DISC, 120, 15);
        register(context, WANDERING_FOR_DAYS_KEY, ModSounds.WANDERING_FOR_DAYS_MUSIC_DISC, 65, 15);
        register(context, SNOW_FIELD_KEY, ModSounds.SNOW_FIELD_MUSIC_DISC, 65, 15);
        register(context, BEGINNING_KEY, ModSounds.BEGINNING_MUSIC_DISC, 140, 1);
        register(context, GILDED_KEY, ModSounds.GILDED_MUSIC_DISC, 130, 5);
        register(context, LILY_PAD_KEY, ModSounds.LILY_PAD_MUSIC_DISC, 160, 15);
        register(context, ANCIENT_KEY, ModSounds.ANCIENT_MUSIC_DISC, 130, 1);
        register(context, WITHERED_KEY, ModSounds.WITHERED_MUSIC_DISC, 140, 15);
        register(context, MELTING_KEY, ModSounds.MELTING_MUSIC_DISC, 120, 5);
        register(context, BOUND_KEY, ModSounds.BOUND_MUSIC_DISC, 120, 10);
        register(context, VOID_KEY, ModSounds.VOID_MUSIC_DISC, 130, 1);
        register(context, CLAWS_KEY, ModSounds.CLAWS_MUSIC_DISC, 120, 15);
        register(context, SKY_KEY, ModSounds.SKY_MUSIC_DISC, 139, 15);
    }

    private static void register(BootstrapContext<JukeboxSong> context, ResourceKey<JukeboxSong> key,
                                 Holder.Reference<SoundEvent> soundEvent, int lengthInSeconds, int comparatorOutput) {
        context.register(key, new JukeboxSong(soundEvent,
                Component.translatable(Util.makeDescriptionId("jukebox_song", key.identifier())), lengthInSeconds, comparatorOutput));
    }
}
