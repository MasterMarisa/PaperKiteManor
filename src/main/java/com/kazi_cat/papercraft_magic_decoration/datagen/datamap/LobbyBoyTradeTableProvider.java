package com.kazi_cat.papercraft_magic_decoration.datagen.datamap;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.datamap.data.LobbyBoyTradeTable;
import com.kazi_cat.papercraft_magic_decoration.init.ModItems;
import com.kazi_cat.papercraft_magic_decoration.init.registry.DrinkRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class LobbyBoyTradeTableProvider {
    private static final int DRINK_PRICE = 4;
    private static final int DRINK_LIMIT = 1;

    private static final int GIFT_PRICE = 8;
    private static final int GIFT_LIMIT = 16;

    private static final int KEY_COUNT = 8;
    private static final int KEY_PRICE = 8;
    private static final int KEY_LIMIT = 16;

    private LobbyBoyTradeTableProvider() {}

    public static Map<ResourceLocation, LobbyBoyTradeTable> tables() {
        return Map.of(PaperKiteManor.modLoc("default"), defaultTable());
    }

    private static LobbyBoyTradeTable defaultTable() {
        List<LobbyBoyTradeTable.Slot> slots = new ArrayList<>();

        List<LobbyBoyTradeTable.Entry> drinks = new ArrayList<>();
        for (ResourceLocation id : DrinkRegistry.DRINK_DATA_MAP.keySet()) {
            Item item = DrinkRegistry.getItem(id);
            if (item != null) {
                drinks.add(new LobbyBoyTradeTable.Entry(item, 1, DRINK_PRICE, DRINK_LIMIT, 1));
            }
        }
        slots.add(new LobbyBoyTradeTable.Slot(List.copyOf(drinks)));

        slots.add(new LobbyBoyTradeTable.Slot(List.of(
                new LobbyBoyTradeTable.Entry(ModItems.GIFT_FROM_KAZI_MANOR.get(), 1, GIFT_PRICE, GIFT_LIMIT, 1))));

        slots.add(new LobbyBoyTradeTable.Slot(List.of(
                new LobbyBoyTradeTable.Entry(ModItems.KEY_UNDER_THE_LAKE.get(), KEY_COUNT, KEY_PRICE, KEY_LIMIT, 1))));

        return new LobbyBoyTradeTable(List.copyOf(slots));
    }
}
