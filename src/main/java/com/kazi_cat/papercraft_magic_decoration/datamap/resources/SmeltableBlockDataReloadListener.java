package com.kazi_cat.papercraft_magic_decoration.datamap.resources;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.datamap.data.SmeltableBlockData;
import com.mojang.serialization.JsonOps;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.HashMap;
import java.util.Map;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class SmeltableBlockDataReloadListener extends SimpleJsonResourceReloadListener {
    public static final String DIRECTORY = "datamap/smeltable_block_data";
    private static final Gson GSON = new GsonBuilder().create();

    private static volatile Map<Block, SmeltableBlockData> byBlock = Map.of();

    public SmeltableBlockDataReloadListener() {
        super(GSON, DIRECTORY);
    }

    public static Map<Block, SmeltableBlockData> all() {
        return byBlock;
    }

    @Nullable
    public static SmeltableBlockData get(Block block) {
        return byBlock.get(block);
    }

    public static void publish(Map<Block, SmeltableBlockData> data) {
        byBlock = Map.copyOf(data);
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> resources, ResourceManager resourceManager, ProfilerFiller profiler) {
        Map<Block, SmeltableBlockData> loaded = new HashMap<>(resources.size());
        for (var entry : resources.entrySet()) {
            SmeltableBlockData.CODEC.codec().parse(JsonOps.INSTANCE, entry.getValue())
                    .resultOrPartial(error -> PaperKiteManor.LOGGER.error(
                            "Failed to parse smeltable block data from '{}': {}", entry.getKey(), error))
                    .ifPresent(data -> {
                        SmeltableBlockData previous = loaded.put(data.block(), data);
                        if (previous != null) {
                            PaperKiteManor.LOGGER.warn("Smeltable block data for '{}' is declared twice, '{}' overrides '{}'",
                                    data.block(), entry.getKey(), previous);
                        }
                    });
        }
        byBlock = Map.copyOf(loaded);
        PaperKiteManor.LOGGER.info("Successfully loaded smeltable block data with {} entries", loaded.size());
    }
}
