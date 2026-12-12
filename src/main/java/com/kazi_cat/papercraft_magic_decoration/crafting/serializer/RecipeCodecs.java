package com.kazi_cat.papercraft_magic_decoration.crafting.serializer;

import com.google.gson.JsonObject;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Stream;

/**
 * Bridges the mod's existing JsonObject-based recipe readers/writers to the 1.21.1
 * RecipeSerializer codec API without depending on generated migration code.
 */
public final class RecipeCodecs {
    public interface JsonReader<T> {
        T read(JsonObject json);
    }

    public interface JsonWriter<T> {
        void write(JsonObject json, T recipe);
    }

    private RecipeCodecs() {
    }

    public static <T> MapCodec<T> codec(JsonReader<T> reader, JsonWriter<T> writer) {
        return new MapCodec<>() {
            @Override
            public <D> Stream<D> keys(DynamicOps<D> ops) {
                return Stream.empty();
            }

            @Override
            public <D> DataResult<T> decode(DynamicOps<D> ops, MapLike<D> input) {
                JsonObject json = new JsonObject();
                input.entries().forEach(entry -> ops.getStringValue(entry.getFirst()).result()
                        .ifPresent(key -> json.add(key, ops.convertTo(JsonOps.INSTANCE, entry.getSecond()))));
                try {
                    return DataResult.success(reader.read(json));
                } catch (RuntimeException e) {
                    return DataResult.error(() -> String.valueOf(e.getMessage()));
                }
            }

            @Override
            public <D> RecordBuilder<D> encode(T recipe, DynamicOps<D> ops, RecordBuilder<D> prefix) {
                JsonObject json = new JsonObject();
                writer.write(json, recipe);
                json.entrySet().forEach(entry -> prefix.add(entry.getKey(), JsonOps.INSTANCE.convertTo(ops, entry.getValue())));
                return prefix;
            }
        };
    }

    public static <T> StreamCodec<RegistryFriendlyByteBuf, T> streamCodec(
            BiConsumer<RegistryFriendlyByteBuf, T> writer,
            Function<RegistryFriendlyByteBuf, T> reader) {
        return StreamCodec.of(writer::accept, buffer -> reader.apply(buffer));
    }
}
