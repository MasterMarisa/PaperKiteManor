package com.kazi_cat.papercraft_magic_decoration.entity.trade;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.ItemStack;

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

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.put(TAG_STACK, this.stack.save(new CompoundTag()));
        tag.putInt(TAG_PRICE, this.price);
        tag.putInt(TAG_LIMIT, this.limit);
        return tag;
    }

    public static Offer load(CompoundTag tag) {
        ItemStack stack = tag.contains(TAG_STACK) ? ItemStack.of(tag.getCompound(TAG_STACK)) : ItemStack.EMPTY;
        return new Offer(stack, tag.getInt(TAG_PRICE), tag.getInt(TAG_LIMIT));
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeItem(this.stack);
        buf.writeVarInt(this.price);
        buf.writeVarInt(this.limit);
    }

    public static Offer read(FriendlyByteBuf buf) {
        return new Offer(buf.readItem(), buf.readVarInt(), buf.readVarInt());
    }
}
