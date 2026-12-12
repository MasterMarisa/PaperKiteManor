package com.kazi_cat.papercraft_magic_decoration.inventory.container;

import com.kazi_cat.papercraft_magic_decoration.datamap.data.LobbyBoyTradeTable;
import com.kazi_cat.papercraft_magic_decoration.entity.BlackCatLobbyBoyEntity;
import com.kazi_cat.papercraft_magic_decoration.entity.trade.Offer;
import com.kazi_cat.papercraft_magic_decoration.init.ModContainers;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class LobbyBoyBackpackContainer extends AbstractContainerMenu {
    public static final MenuType<LobbyBoyBackpackContainer> TYPE = IMenuTypeExtension.create(LobbyBoyBackpackContainer::new);

    private static final int PAYMENT_SLOT = 0;
    private static final int TRADE_SLOT_START = 1;
    private static final int PLAYER_SLOT_START = TRADE_SLOT_START + LobbyBoyTradeTable.MAX_SLOTS;
    private static final int PLAYER_SLOT_END = PLAYER_SLOT_START + 36;
    private static final double MAX_TRADE_DISTANCE_SQR = 8.0D * 8.0D;

    @Nullable
    public final BlackCatLobbyBoyEntity entity;
    protected final Level level;

    private final SimpleContainer payment = new SimpleContainer(1);
    private final SimpleContainer tradeStorage = new SimpleContainer(LobbyBoyTradeTable.MAX_SLOTS);

    @SuppressWarnings("this-escape")
    public LobbyBoyBackpackContainer(int containerId, Inventory playerInv, @Nullable BlackCatLobbyBoyEntity entity) {
        super(TYPE, containerId);
        this.entity = entity;
        this.level = playerInv.player.level();

        this.addSlot(new Slot(this.payment, PAYMENT_SLOT, 25, 21) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.is(Items.AMETHYST_SHARD);
            }
        });

        for (int i = 0; i < LobbyBoyTradeTable.MAX_SLOTS; i++) {
            int x = 62 + (i % 3) * 36;
            int y = 16 + (i / 3) * 28;
            this.addSlot(new TradeSlot(this, this.tradeStorage, i, i, x, y));
        }

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInv, col + (row + 1) * 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 142));
        }
    }

    public LobbyBoyBackpackContainer(int containerId, Inventory playerInv, FriendlyByteBuf extraData) {
        this(containerId, playerInv, resolveEntity(playerInv, extraData.readVarInt()));
    }

    @Nullable
    private static BlackCatLobbyBoyEntity resolveEntity(Inventory playerInv, int entityId) {
        return playerInv.player.level().getEntity(entityId) instanceof BlackCatLobbyBoyEntity cat ? cat : null;
    }

    public Offer getOffer(int offerIndex) {
        return this.entity == null ? Offer.EMPTY : this.entity.getOffer(offerIndex);
    }

    public boolean canPurchase(int offerIndex) {
        if (this.entity == null || !this.entity.isAlive()) {
            return false;
        }
        Offer offer = this.entity.getOffer(offerIndex);
        return !offer.isEmpty() && this.payment.getItem(PAYMENT_SLOT).getCount() >= offer.price();
    }

    public void settle(int offerIndex, Player player) {
        if (player.level().isClientSide()) {
            return;
        }
        if (!this.canPurchase(offerIndex) || this.entity == null) {
            return;
        }
        Offer offer = this.entity.getOffer(offerIndex);
        this.payment.removeItem(PAYMENT_SLOT, offer.price());
        this.entity.consumeOffer(offerIndex);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (player.level().isClientSide()) {
            return ItemStack.EMPTY;
        }
        Slot slot = this.slots.get(index);
        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }

        if (index >= PLAYER_SLOT_START) {
            ItemStack stack = slot.getItem();
            if (!stack.is(Items.AMETHYST_SHARD)) {
                return ItemStack.EMPTY;
            }
            ItemStack original = stack.copy();
            if (!this.moveItemStackTo(stack, PAYMENT_SLOT, PAYMENT_SLOT + 1, false)) {
                return ItemStack.EMPTY;
            }
            this.finishQuickMove(slot, stack);
            return original;
        }

        if (index == PAYMENT_SLOT) {
            ItemStack stack = slot.getItem();
            ItemStack original = stack.copy();
            if (!this.moveItemStackTo(stack, PLAYER_SLOT_START, PLAYER_SLOT_END, true)) {
                return ItemStack.EMPTY;
            }
            this.finishQuickMove(slot, stack);
            return original;
        }

        if (!slot.mayPickup(player)) {
            return ItemStack.EMPTY;
        }
        ItemStack bought = slot.getItem();
        this.settle(index - TRADE_SLOT_START, player);
        player.getInventory().placeItemBackInInventory(bought);
        return bought;
    }

    private void finishQuickMove(Slot slot, ItemStack moved) {
        if (moved.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
    }

    @Override
    public boolean stillValid(Player player) {
        if (this.entity == null || !this.entity.isAlive()) {
            return false;
        }
        return player.distanceToSqr(this.entity) <= MAX_TRADE_DISTANCE_SQR;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        ItemStack remaining = this.payment.removeItemNoUpdate(PAYMENT_SLOT);
        if (!remaining.isEmpty() && !player.level().isClientSide()) {
            player.getInventory().placeItemBackInInventory(remaining);
        }
    }

    public static class TradeSlot extends Slot {
        private final LobbyBoyBackpackContainer menu;
        private final int offerIndex;

        TradeSlot(LobbyBoyBackpackContainer menu, Container container, int containerSlot, int offerIndex, int x, int y) {
            super(container, containerSlot, x, y);
            this.menu = menu;
            this.offerIndex = offerIndex;
        }

        public Offer getOffer() {
            return this.menu.getOffer(this.offerIndex);
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return false;
        }

        @Override
        public int getMaxStackSize(ItemStack stack) {
            return 0;
        }

        public ItemStack getItem() {
            Offer offer = this.getOffer();
            return offer.isEmpty() ? ItemStack.EMPTY : offer.stack().copy();
        }

        public boolean hasItem() {
            return !this.getOffer().isEmpty();
        }

        public boolean mayPickup(Player player) {
            return this.menu.canPurchase(this.offerIndex);
        }

        @Override
        public Optional<ItemStack> tryRemove(int count, int decrement, Player player) {
            return this.mayPickup(player) ? Optional.of(this.getItem()) : Optional.empty();
        }

        @Override
        public void onTake(Player player, ItemStack taken) {
            this.menu.settle(this.offerIndex, player);
        }
    }
}
