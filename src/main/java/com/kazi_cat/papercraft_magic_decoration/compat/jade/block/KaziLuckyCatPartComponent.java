package com.kazi_cat.papercraft_magic_decoration.compat.jade.block;

import com.kazi_cat.papercraft_magic_decoration.block.furniture.KaziLuckyCatBlock;
import com.kazi_cat.papercraft_magic_decoration.blockentity.KaziLuckyCatBlockEntity;
import com.kazi_cat.papercraft_magic_decoration.compat.jade.ModPlugin;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.view.ViewGroup;

import java.util.List;

public enum KaziLuckyCatPartComponent implements IBlockComponentProvider {
    INSTANCE;

    private static final String STORAGE_KEY = "JadeItemStorage";
    private static final String STORAGE_UID_KEY = "JadeItemStorageUid";

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig pluginConfig) {
        if (!(accessor.getBlock() instanceof KaziLuckyCatBlock block)) {
            return;
        }
        BlockState state = accessor.getBlockState();
        if (block.isAnchor(state)) {
            return;
        }
        CompoundTag serverData = accessor.getServerData();
        if (serverData.contains(STORAGE_KEY)) {
            return;
        }
        Level level = accessor.getLevel();
        if (level == null) {
            return;
        }
        BlockPos anchor = block.anchorPos(accessor.getPosition(), state);
        if (!(level.getBlockEntity(anchor) instanceof KaziLuckyCatBlockEntity luckyCat)) {
            return;
        }

        ItemStackHandler items = luckyCat.getItems();
        List<ViewGroup<ItemStack>> groups = KaziLuckyCatComponentProvider.groupOf(items);
        if (groups.isEmpty()) {
            return;
        }
        ViewGroup.saveList(serverData, STORAGE_KEY, groups, (ItemStack stack) -> (CompoundTag) stack.save(level.registryAccess()));
        serverData.putString(STORAGE_UID_KEY, ModPlugin.KAZI_LUCKY_CAT.toString());
    }

    @Override
    public ResourceLocation getUid() {
        return ModPlugin.KAZI_LUCKY_CAT_PARTS;
    }
}
