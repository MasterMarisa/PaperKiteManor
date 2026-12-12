package com.kazi_cat.papercraft_magic_decoration.init;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.JukeboxSong;

/** Datapack-backed jukebox song keys; the song data lives in data/<modid>/jukebox_song/. */
public interface JukeboxSongRegistry {
    ResourceKey<JukeboxSong> KAZI_STAR = ResourceKey.create(
            Registries.JUKEBOX_SONG,
            PaperKiteManor.modLoc("kazi_star"));
}
