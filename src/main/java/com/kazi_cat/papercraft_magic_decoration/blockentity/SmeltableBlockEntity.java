package com.kazi_cat.papercraft_magic_decoration.blockentity;

import com.kazi_cat.papercraft_magic_decoration.api.block.SmeltableBlock;
import com.kazi_cat.papercraft_magic_decoration.datamap.data.SmeltableBlockData;
import com.kazi_cat.papercraft_magic_decoration.datamap.resources.SmeltableBlockDataReloadListener;
import com.kazi_cat.papercraft_magic_decoration.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import net.minecraft.core.HolderLookup;


public class SmeltableBlockEntity extends BaseBlockEntity {
    public static final String PROGRESS = "progress";
    public static final String FLIPS = "flips";
    public static final String LAST_FLIPPED = "last_flipped";
    public static final int SYNC_INTERVAL = 20;
    public static final int COOLDOWN_RATE = 2;
    private static final int HEAT_CHECK_INTERVAL = 5;

    protected int litLevel = -1;
    protected int progress;
    protected int flips;
    protected long lastFlipped;

    public SmeltableBlockEntity(BlockEntityType<?> entityType, BlockPos pos, BlockState state) {
        super(entityType, pos, state);
    }

    public SmeltableBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.SMELTABLE_BE.get(), pos, state);
    }

    public void tick(Level level) {
        if (level.isClientSide) {
            return;
        }

        SmeltableBlockData data = getData();
        if (data == null) {
            return;
        }

        if (this.litLevel < 0 || level.getGameTime() % HEAT_CHECK_INTERVAL == 0) {
            updateLitLevel(level);
        }

        boolean changed = this.litLevel > 0
                ? cookingTick(level, data)
                : cooldownTick(data);

        if (changed && level.getGameTime() % SYNC_INTERVAL == 0) {
            this.refresh();
        }
    }

    public boolean flip(Level level, @Nullable LivingEntity user) {
        SmeltableBlockData data = getData();
        if (data == null || !data.isFlippable()) {
            return false;
        }
        long gameTime = level.getGameTime();
        if (gameTime - this.lastFlipped < data.cooldown()) {
            return false;
        }
        this.lastFlipped = gameTime;
        if (this.flips < data.flips()) {
            this.flips++;
        }
        this.setChanged();
        this.sync();
        return true;
    }

    protected boolean cookingTick(Level level, SmeltableBlockData data) {
        if (this.progress >= data.progressLimit(this.flips)) {
            return false;
        }
        this.progress++;
        if (this.progress >= data.time()) {
            SmeltableBlock smeltable = getSmeltable();
            if (smeltable != null) {
                smeltable.onCookFinished(level, getBlockState(), this.worldPosition);
            }
        }
        return true;
    }

    protected boolean cooldownTick(SmeltableBlockData data) {
        if (this.progress <= 0) {
            return false;
        }
        this.progress = Mth.clamp(this.progress - COOLDOWN_RATE, 0, data.time());
        return true;
    }

    public void updateLitLevel(Level level) {
        this.litLevel = hasHeatSource(level) ? 1 : 0;
    }

    public float getProgressPercent() {
        SmeltableBlockData data = getData();
        if (data == null) {
            return 0.0F;
        }
        int total = Math.max(data.time(), 1);
        return Mth.clamp((float) this.progress / total, 0.0F, 1.0F);
    }

    public int getProgress() {
        return this.progress;
    }

    public int getFlips() {
        return this.flips;
    }

    public boolean hasHeatSource(Level level) {
        SmeltableBlock block = getSmeltable();
        return block != null && block.hasHeatSource(level, getBlockState(), this.worldPosition);
    }

    @Nullable
    public SmeltableBlock getSmeltable() {
        return getBlockState().getBlock() instanceof SmeltableBlock smeltable ? smeltable : null;
    }

    @Nullable
    public SmeltableBlockData getData() {
        return SmeltableBlockDataReloadListener.get(getBlockState().getBlock());
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.progress = Math.max(0, tag.getInt(PROGRESS));
        this.flips = Math.max(0, tag.getInt(FLIPS));
        this.lastFlipped = tag.getLong(LAST_FLIPPED);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt(PROGRESS, this.progress);
        tag.putInt(FLIPS, this.flips);
        tag.putLong(LAST_FLIPPED, this.lastFlipped);
    }
}
