package com.kazi_cat.papercraft_magic_decoration.datamap.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import com.mojang.serialization.MapCodec;

public record SmeltableBlockData(Block block, int time, int flips, int cooldown, Item ingredient, Item result) {
    public static final MapCodec<SmeltableBlockData> CODEC = RecordCodecBuilder.<SmeltableBlockData>mapCodec(instance -> instance.group(
            RegistryCodecs.BLOCK.fieldOf("block").forGetter(SmeltableBlockData::block),
            Codec.intRange(1, Integer.MAX_VALUE).fieldOf("time").forGetter(SmeltableBlockData::time),
            Codec.intRange(0, Integer.MAX_VALUE).fieldOf("flips").forGetter(SmeltableBlockData::flips),
            Codec.intRange(0, Integer.MAX_VALUE).fieldOf("cooldown").forGetter(SmeltableBlockData::cooldown),
            RegistryCodecs.ITEM.fieldOf("ingredient").forGetter(SmeltableBlockData::ingredient),
            RegistryCodecs.ITEM.fieldOf("result").forGetter(SmeltableBlockData::result)
    ).apply(instance, SmeltableBlockData::new));

    public boolean isFlippable() {
        return this.flips > 0;
    }

    public int progressLimit(int currentFlips) {
        if (!this.isFlippable()) {
            return this.time;
        }
        int clamped = Mth.clamp(currentFlips, 0, this.flips);
        return (int) ((long) this.time * clamped / this.flips);
    }
}
