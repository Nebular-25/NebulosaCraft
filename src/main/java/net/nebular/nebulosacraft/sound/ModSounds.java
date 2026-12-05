package net.nebular.nebulosacraft.sound;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.nebular.nebulosacraft.NebulosaCraft;

public class ModSounds {
    public static final Holder.Reference<SoundEvent> DISTANT_LIGHT_MUSIC_DISC = registerJukeboxSong("distant_light");
    public static final Holder.Reference<SoundEvent> WANDERING_FOR_DAYS_MUSIC_DISC = registerJukeboxSong("wandering_for_days");
    public static final Holder.Reference<SoundEvent> SNOW_FIELD_MUSIC_DISC = registerJukeboxSong("snow_field");
    public static final Holder.Reference<SoundEvent> BEGINNING_MUSIC_DISC = registerJukeboxSong("beginning");
    public static final Holder.Reference<SoundEvent> GILDED_MUSIC_DISC = registerJukeboxSong("gilded");
    public static final Holder.Reference<SoundEvent> WITHERED_MUSIC_DISC = registerJukeboxSong("withered");
    public static final Holder.Reference<SoundEvent> MELTING_MUSIC_DISC = registerJukeboxSong("melting");
    public static final Holder.Reference<SoundEvent> BOUND_MUSIC_DISC = registerJukeboxSong("bound");
    public static final Holder.Reference<SoundEvent> LILY_PAD_MUSIC_DISC = registerJukeboxSong("lily_pad");
    public static final Holder.Reference<SoundEvent> ANCIENT_MUSIC_DISC = registerJukeboxSong("ancient");
    public static final Holder.Reference<SoundEvent> VOID_MUSIC_DISC = registerJukeboxSong("void");
    public static final Holder.Reference<SoundEvent> CLAWS_MUSIC_DISC = registerJukeboxSong("claws");
    public static final Holder.Reference<SoundEvent> SKY_MUSIC_DISC = registerJukeboxSong("sky");

    private static Holder.Reference<SoundEvent> registerJukeboxSong(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name);
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    private static SoundEvent registerSoundEvent(String name){
        Identifier id = Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static void registerSounds(){
        NebulosaCraft.LOGGER.info("Registering Sounds for " + NebulosaCraft.MOD_ID);
    }
}
