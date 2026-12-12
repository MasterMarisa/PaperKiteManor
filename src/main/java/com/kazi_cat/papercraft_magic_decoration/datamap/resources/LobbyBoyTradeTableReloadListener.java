package com.kazi_cat.papercraft_magic_decoration.datamap.resources;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.datamap.data.LobbyBoyTradeTable;
import com.mojang.serialization.JsonOps;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class LobbyBoyTradeTableReloadListener extends SimpleJsonResourceReloadListener {
    public static final String DIRECTORY = "datamap/lobby_boy_trade";
    private static final Gson GSON = new GsonBuilder().create();

    private static volatile LobbyBoyTradeTable table = LobbyBoyTradeTable.EMPTY;

    public LobbyBoyTradeTableReloadListener() {
        super(GSON, DIRECTORY);
    }

    public static LobbyBoyTradeTable get() {
        return table;
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> resources, ResourceManager resourceManager, ProfilerFiller profiler) {
        List<ResourceLocation> ids = new ArrayList<>(resources.keySet());
        ids.sort(Comparator.naturalOrder());

        List<LobbyBoyTradeTable.Slot> loaded = new ArrayList<>();
        for (ResourceLocation id : ids) {
            LobbyBoyTradeTable.CODEC.codec().parse(JsonOps.INSTANCE, resources.get(id))
                    .resultOrPartial(error -> PaperKiteManor.LOGGER.error(
                            "Failed to parse lobby boy trade table from '{}': {}", id, error))
                    .ifPresent(parsed -> loaded.addAll(parsed.slots()));
        }

        List<LobbyBoyTradeTable.Slot> slots = loaded;
        if (loaded.size() > LobbyBoyTradeTable.MAX_SLOTS) {
            PaperKiteManor.LOGGER.error("Lobby boy trade table declares {} slots but only {} fit the menu; ignoring the rest",
                    loaded.size(), LobbyBoyTradeTable.MAX_SLOTS);
            slots = loaded.subList(0, LobbyBoyTradeTable.MAX_SLOTS);
        }

        table = new LobbyBoyTradeTable(List.copyOf(slots));
        PaperKiteManor.LOGGER.info("Successfully loaded lobby boy trade table with {} slot(s) from {} file(s)",
                slots.size(), ids.size());
    }
}
