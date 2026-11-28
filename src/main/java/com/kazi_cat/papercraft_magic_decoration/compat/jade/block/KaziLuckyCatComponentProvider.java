package com.kazi_cat.papercraft_magic_decoration.compat.jade.block;

import com.kazi_cat.papercraft_magic_decoration.blockentity.KaziLuckyCatBlockEntity;
import com.kazi_cat.papercraft_magic_decoration.compat.jade.ModPlugin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;
import snownee.jade.api.Accessor;
import snownee.jade.api.view.*;

import java.util.ArrayList;
import java.util.List;

public enum KaziLuckyCatComponentProvider implements IServerExtensionProvider<Object, ItemStack>, IClientExtensionProvider<ItemStack, ItemView> {
    INSTANCE;

    public static final int ITEMS_PER_GROUP = 9;

    @Override
    public List<ClientViewGroup<ItemView>> getClientGroups(Accessor<?> accessor, List<ViewGroup<ItemStack>> list) {
        return ClientViewGroup.map(list, ItemView::new, null);
    }

    @Override
    @Nullable
    public List<ViewGroup<ItemStack>> getGroups(ServerPlayer serverPlayer, ServerLevel serverLevel, Object target, boolean showDetails) {
        return target instanceof KaziLuckyCatBlockEntity luckyCat ? groupOf(luckyCat.getItems()) : null;
    }

    public static List<ViewGroup<ItemStack>> groupOf(ItemStackHandler items) {
        List<ItemStack> stacks = new ArrayList<>(items.getSlots());
        for (int i = 0; i < items.getSlots(); i++) {
            ItemStack stack = items.getStackInSlot(i);
            if (!stack.isEmpty()) {
                stacks.add(stack);
            }
        }
        if (stacks.isEmpty()) {
            return List.of();
        }
        List<ViewGroup<ItemStack>> groups =
                new ArrayList<>((stacks.size() + ITEMS_PER_GROUP - 1) / ITEMS_PER_GROUP);
        for (int start = 0; start < stacks.size(); start += ITEMS_PER_GROUP) {
            int end = Math.min(start + ITEMS_PER_GROUP, stacks.size());
            groups.add(new ViewGroup<>(new ArrayList<>(stacks.subList(start, end))));
        }
        return groups;
    }

    @Override
    public ResourceLocation getUid() {
        return ModPlugin.KAZI_LUCKY_CAT;
    }
}
