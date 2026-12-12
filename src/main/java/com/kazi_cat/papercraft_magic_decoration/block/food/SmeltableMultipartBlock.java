package com.kazi_cat.papercraft_magic_decoration.block.food;

import com.kazi_cat.papercraft_magic_decoration.api.block.SmeltableBlock;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.MultipartLayout;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.WaterloggedMultipartBlock;
import com.kazi_cat.papercraft_magic_decoration.blockentity.SmeltableBlockEntity;
import com.kazi_cat.papercraft_magic_decoration.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import org.jetbrains.annotations.Nullable;

public abstract class SmeltableMultipartBlock extends WaterloggedMultipartBlock implements SmeltableBlock, EntityBlock {
    protected SmeltableMultipartBlock(Properties properties, MultipartLayout layout) {
        super(properties, layout);
    }

    @Override
    protected void createMultipartStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, COOKED, WATERLOGGED, partProperty);
    }

    @Override
    protected BlockState defaultState(BlockState state) {
        return super.defaultState(state).setValue(COOKED, false);
    }

    @Override
    protected BlockState placementState(BlockPlaceContext context, BlockState state) {
        BlockState placed = super.placementState(context, state);
        return SmeltableBlock.setCooked(placed, SmeltableBlock.isResultItem(this, context.getItemInHand()));
    }

    @Override
    public boolean hasHeatSource(Level level, BlockState state, BlockPos pos) {
        for (BlockPos part : getOrderedParts(pos, state)) {
            if (!hasHeatSourceAt(level, level.getBlockState(part), part)) {
                return false;
            }
        }
        return true;
    }

    protected final boolean hasHeatSourceAt(Level level, BlockState state, BlockPos pos) {
        return SmeltableBlock.super.hasHeatSource(level, state, pos);
    }

    @Override
    public void onCookFinished(Level level, BlockState state, BlockPos pos) {
        for (BlockPos part : getOrderedParts(pos, state)) {
            SmeltableBlock.super.onCookFinished(level, level.getBlockState(part), part);
        }
    }

    @Override
    public @Nullable BlockEntity getBlockEntity(Level level, BlockState state, BlockPos pos) {
        return level.getBlockEntity(anchorPos(pos, state));
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return isAnchor(state) ? createBlockEntity(pos, state) : null;
    }

    protected SmeltableBlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new SmeltableBlockEntity(pos, state);
    }

    protected BlockEntityType<? extends SmeltableBlockEntity> blockEntityType() {
        return ModBlockEntities.SMELTABLE_BE.get();
    }

    protected boolean canTick(BlockState state) {
        return !SmeltableBlock.isCooked(state);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        if (level.isClientSide || !canTick(state)) {
            return null;
        }
        return SmeltableBlock.ticker(blockEntityType, blockEntityType());
    }
}
