package com.kazi_cat.papercraft_magic_decoration.blockentity;

import com.kazi_cat.papercraft_magic_decoration.init.ModBlockEntities;
import com.kazi_cat.papercraft_magic_decoration.inventory.container.DirtHoleContainer;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;
import net.minecraft.core.HolderLookup;


public class DirtHoleBlockEntity extends BaseBlockEntity implements MenuProvider {
    private static final String TAG_ITEMS = "items";

    protected ItemStackHandler items = new ItemStackHandler(4) {
        protected void onContentsChanged(int slot) {
            refresh();
        }
    };

    public DirtHoleBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.DIRT_HOLE_BE.get(), pos, state);
    }

    @Override
    public Component getDisplayName() {
        return Component.empty();
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new DirtHoleContainer(i, inventory, this);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put(TAG_ITEMS, this.items.serializeNBT(registries));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains(TAG_ITEMS, Tag.TAG_COMPOUND)) {
            this.items.deserializeNBT(registries, tag.getCompound(TAG_ITEMS));
        }
    }

    public ItemStackHandler getItems() { return this.items; }
}
