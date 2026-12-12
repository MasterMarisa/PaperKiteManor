package com.kazi_cat.papercraft_magic_decoration.blockentity;

import com.kazi_cat.papercraft_magic_decoration.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.HolderLookup;


public class OldOrganBlockEntity extends SimpleAnimatedBlockEntity {
    public static final String TAG_COOLDOWN = "cooldown";

    protected int cooldown;

    public OldOrganBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.OLD_ORGAN_BE.get(), pos, state);
    }

    public void tick(Level level) {
        if (cooldown > 0) {
            cooldown--;
        }
    }

    @Override
    public boolean triggerAnimation() {
        if (cooldown == 0) {
            cooldown = 420;
            super.triggerAnimation();
            return true;
        }
        return false;
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains(TAG_COOLDOWN)) {
            cooldown = tag.getInt(TAG_COOLDOWN);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt(TAG_COOLDOWN, cooldown);
    }
}
