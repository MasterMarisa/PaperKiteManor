package com.kazi_cat.papercraft_magic_decoration.datamap.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;

public final class RegistryCodecs {
    public static final Codec<Item> ITEM = ResourceLocation.CODEC.comapFlatMap(
            id -> {
                Item item = BuiltInRegistries.ITEM.get(id);
                return item != null ? DataResult.success(item) : DataResult.error(() -> "Unknown item: " + id);
            },
            BuiltInRegistries.ITEM::getKey);

    public static final Codec<Block> BLOCK = ResourceLocation.CODEC.comapFlatMap(
            id -> {
                Block block = BuiltInRegistries.BLOCK.get(id);
                return block != null ? DataResult.success(block) : DataResult.error(() -> "Unknown block: " + id);
            },
            BuiltInRegistries.BLOCK::getKey);

    private RegistryCodecs() {}
}
