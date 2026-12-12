package com.kazi_cat.papercraft_magic_decoration.entity.trade;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;



public record Offer(ItemStack stack, int price, int limit) {
    public static final Offer EMPTY = new Offer(ItemStack.EMPTY, 0, 0);

    private static final String TAG_STACK = "result";
    private static final String TAG_PRICE = "price";
    private static final String TAG_LIMIT = "limit";

    public Offer {
        stack = stack.copy();
    }

    public boolean isEmpty() {
        return this.stack.isEmpty() || this.limit <= 0;
    }

    public Offer soldOne() {
        return this.limit <= 1 ? EMPTY : new Offer(this.stack, this.price, this.limit - 1);
    }

    public CompoundTag save(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        tag.put(TAG_STACK, this.stack.saveOptional(registries));
        tag.putInt(TAG_PRICE, this.price);
        tag.putInt(TAG_LIMIT, this.limit);
        return tag;
    }

    public static Offer load(CompoundTag tag, HolderLookup.Provider registries) {
        ItemStack stack = tag.contains(TAG_STACK) ? ItemStack.parseOptional(registries, tag.getCompound(TAG_STACK)) : ItemStack.EMPTY;
        return new Offer(stack, tag.getInt(TAG_PRICE), tag.getInt(TAG_LIMIT));
    }

    public void write(RegistryFriendlyByteBuf buf) {
        ItemStack.OPTIONAL_STREAM_CODEC.encode(buf, this.stack);
        buf.writeVarInt(this.price);
        buf.writeVarInt(this.limit);
    }

    public static Offer read(RegistryFriendlyByteBuf buf) {
        return new Offer(ItemStack.OPTIONAL_STREAM_CODEC.decode(buf), buf.readVarInt(), buf.readVarInt());
    }
}
