package com.kazi_cat.papercraft_magic_decoration.inventory.container;

import com.kazi_cat.papercraft_magic_decoration.blockentity.DirtHoleBlockEntity;
import com.kazi_cat.papercraft_magic_decoration.init.ModBlocks;
import com.kazi_cat.papercraft_magic_decoration.init.ModContainers;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.SlotItemHandler;

public class DirtHoleContainer extends AbstractContainerMenu {
    public static final MenuType<DirtHoleContainer> TYPE = IMenuTypeExtension.create(DirtHoleContainer::new);

    protected final DirtHoleBlockEntity blockEntity;
    protected final Level level;

    @SuppressWarnings("this-escape")
    public DirtHoleContainer(int containerId, Inventory playerInv, DirtHoleBlockEntity blockEntity) {
        super(ModContainers.DIRT_HOLE_CONTAINER.get(), containerId);
        this.blockEntity = blockEntity;
        this.level = playerInv.player.level();

        ItemStackHandler items = blockEntity.getItems();
        this.addSlot(new SlotItemHandler(items, 0, 71, 29));
        this.addSlot(new SlotItemHandler(items, 1, 89, 29));
        this.addSlot(new SlotItemHandler(items, 2, 71, 47));
        this.addSlot(new SlotItemHandler(items, 3, 89, 47));

        addPlayerInv(playerInv);
    }

    public DirtHoleContainer(int containerId, Inventory playerInv, FriendlyByteBuf extraData) {
        this(containerId, playerInv, (DirtHoleBlockEntity) playerInv.player.level().getBlockEntity(extraData.readBlockPos()));
    }

    protected void addPlayerInv(Inventory playerInv) {
        for (int si = 0; si < 3; ++si)
            for (int sj = 0; sj < 9; ++sj)
                this.addSlot(new Slot(playerInv, sj + (si + 1) * 9, 8 + sj * 18, 84 + si * 18));
        for (int si = 0; si < 9; ++si)
            this.addSlot(new Slot(playerInv, si, 8 + si * 18, 142));
    }

    @Override
    public ItemStack quickMoveStack(Player player, int i) {
        ItemStack stack1 = ItemStack.EMPTY;
        Slot slot = this.slots.get(i);
        if (slot.hasItem()) {
            ItemStack stack2 = slot.getItem();
            stack1 = stack2.copy();
            if (i > 3) {
                if (!this.moveItemStackTo(stack2, 0, 4, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(stack2, 4, 40, true)) {
                return ItemStack.EMPTY;
            }
            if (stack2.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }
        return stack1;
    }

    @Override
    public boolean stillValid(Player player) {
        return this.blockEntity != null && stillValid(ContainerLevelAccess.create(level, blockEntity.getBlockPos()), player, ModBlocks.DIRT_HOLE.get());
    }
}
