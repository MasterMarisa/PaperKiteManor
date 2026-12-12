package com.kazi_cat.papercraft_magic_decoration.item;

import com.kazi_cat.papercraft_magic_decoration.init.ModBlocks;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import net.minecraft.world.item.Item;


public class MochaPotItem extends BlockItem {
    public MochaPotItem() {
        super(ModBlocks.MOCHA_POT.get(), new Properties());
    }

    @Override
    public int getMaxStackSize(ItemStack stack) {
        return 1;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext level, List<Component> tooltip, TooltipFlag flag) {
        CompoundTag tag = stack.getOrDefault(net.minecraft.core.component.DataComponents.BLOCK_ENTITY_DATA, net.minecraft.world.item.component.CustomData.EMPTY).copyTag();
        if (tag == null || !tag.contains("result")) {
            return;
        }
        ItemStack itemStack = ItemStack.parseOptional(level.registries(), tag.getCompound("result"));
        if (!itemStack.isEmpty()) {
            tooltip.add(itemStack.getHoverName().copy().withStyle(ChatFormatting.GRAY));
        }
    }
}
