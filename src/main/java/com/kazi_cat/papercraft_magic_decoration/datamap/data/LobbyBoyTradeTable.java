package com.kazi_cat.papercraft_magic_decoration.datamap.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import com.mojang.serialization.MapCodec;

public record LobbyBoyTradeTable(List<Slot> slots) {
    public static final int MAX_SLOTS = 6;

    public static final LobbyBoyTradeTable EMPTY = new LobbyBoyTradeTable(List.of());

    public static final MapCodec<LobbyBoyTradeTable> CODEC = RecordCodecBuilder.<LobbyBoyTradeTable>mapCodec(instance -> instance.group(
            Slot.CODEC.codec().listOf().fieldOf("slots").forGetter(LobbyBoyTradeTable::slots)
    ).apply(instance, LobbyBoyTradeTable::new));

    @Nullable
    public Entry roll(int index, RandomSource random) {
        if (index < 0 || index >= this.slots.size()) {
            return null;
        }
        return this.slots.get(index).roll(random);
    }

    public record Slot(List<Entry> pool) {
        public static final MapCodec<Slot> CODEC = RecordCodecBuilder.<Slot>mapCodec(instance -> instance.group(
                Entry.CODEC.codec().listOf().fieldOf("pool").forGetter(Slot::pool)
        ).apply(instance, Slot::new));

        @Nullable
        public Entry roll(RandomSource random) {
            int total = 0;
            for (Entry entry : this.pool) {
                total += entry.weight();
            }
            if (total <= 0) {
                return null;
            }
            int pick = random.nextInt(total);
            for (Entry entry : this.pool) {
                pick -= entry.weight();
                if (pick < 0) {
                    return entry;
                }
            }
            return null;
        }
    }

    public record Entry(Item item, int count, int price, int limit, int weight) {
        public static final MapCodec<Entry> CODEC = RecordCodecBuilder.<Entry>mapCodec(instance -> instance.group(
                RegistryCodecs.ITEM.fieldOf("item").forGetter(Entry::item),
                Codec.intRange(1, 99).optionalFieldOf("count", 1).forGetter(Entry::count),
                Codec.intRange(1, Integer.MAX_VALUE).fieldOf("price").forGetter(Entry::price),
                Codec.intRange(1, Integer.MAX_VALUE).fieldOf("limit").forGetter(Entry::limit),
                Codec.intRange(1, 1000).optionalFieldOf("weight", 1).forGetter(Entry::weight)
        ).apply(instance, Entry::new));
    }
}
