package com.kazi_cat.papercraft_magic_decoration.compat.jade.block;

import com.kazi_cat.papercraft_magic_decoration.blockentity.CopperBartenderBlockEntity;
import com.kazi_cat.papercraft_magic_decoration.compat.jade.ModPlugin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import snownee.jade.api.Accessor;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.view.*;

import java.util.ArrayList;
import java.util.List;

public enum CopperBartenderComponentProvider implements IServerExtensionProvider<ItemStack>, IClientExtensionProvider<ItemStack, ItemView> {
    INSTANCE;

    @Override
    public List<ClientViewGroup<ItemView>> getClientGroups(Accessor<?> accessor, List<ViewGroup<ItemStack>> list) {
        return ClientViewGroup.map(list, ItemView::new, null);
    }

    @Override
    public List<ViewGroup<ItemStack>> getGroups(Accessor<?> accessor) {
        if (accessor instanceof BlockAccessor blockAccessor
                && blockAccessor.getBlockEntity() instanceof CopperBartenderBlockEntity bartender) {
            List<ItemStack> stacks = new ArrayList<>();
            for (int i = 0; i < bartender.getItems().getSlots(); i++) {
                stacks.add(bartender.getItems().getStackInSlot(i));
            }
            return List.of(new ViewGroup<>(stacks));
        }
        return List.of();
    }

    @Override
    public ResourceLocation getUid() {
        return ModPlugin.COPPER_BARTENDER;
    }
}
