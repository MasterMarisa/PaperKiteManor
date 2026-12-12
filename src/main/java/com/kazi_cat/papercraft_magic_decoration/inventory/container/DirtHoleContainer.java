package com.kazi_cat.papercraft_magic_decoration.inventory.container;

import com.kazi_cat.papercraft_magic_decoration.blockentity.DirtHoleBlockEntity;
import com.kazi_cat.papercraft_magic_decoration.init.ModBlocks;
import com.kazi_cat.papercraft_magic_decoration.init.ModContainers;
import net.minecraft.core.BlockPos;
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
import org.jetbrains.annotations.Nullable;

public class DirtHoleContainer extends AbstractContainerMenu {
    public static final MenuType<DirtHoleContainer> TYPE = IMenuTypeExtension.create(DirtHoleContainer::new);

    @Nullable
    protected final DirtHoleBlockEntity blockEntity;
    protected final Level level;

    @SuppressWarnings("this-escape")
    public DirtHoleContainer(int containerId, Inventory playerInv, @Nullable DirtHoleBlockEntity blockEntity) {
        super(ModContainers.DIRT_HOLE_CONTAINER.get(), containerId);
        this.blockEntity = blockEntity;
        this.level = playerInv.player.level();

        ItemStackHandler items = blockEntity != null ? blockEntity.getItems() : new ItemStackHandler(4);
        this.addSlot(new SlotItemHandler(items, 0, 71, 29));
        this.addSlot(new SlotItemHandler(items, 1, 89, 29));
        this.addSlot(new SlotItemHandler(items, 2, 71, 47));
        this.addSlot(new SlotItemHandler(items, 3, 89, 47));

        addPlayerInv(playerInv);
    }

    public DirtHoleContainer(int containerId, Inventory playerInv, FriendlyByteBuf extraData) {
        this(containerId, playerInv, resolveBlockEntity(playerInv, extraData.readBlockPos()));
    }

    @Nullable
    private static DirtHoleBlockEntity resolveBlockEntity(Inventory playerInv, BlockPos pos) {
        return playerInv.player.level().getBlockEntity(pos) instanceof DirtHoleBlockEntity be ? be : null;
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
        DirtHoleBlockEntity be = this.blockEntity;
        return be != null && stillValid(ContainerLevelAccess.create(level, be.getBlockPos()), player, ModBlocks.DIRT_HOLE.get());
    }
}
