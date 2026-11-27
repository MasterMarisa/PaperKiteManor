package com.kazi_cat.papercraft_magic_decoration.block.food;

import com.kazi_cat.papercraft_magic_decoration.init.ModBlockEntities;

import com.kazi_cat.papercraft_magic_decoration.api.block.SmeltableBlock;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.MultipartLayouts;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.WaterloggedMultipartBlock;
import com.kazi_cat.papercraft_magic_decoration.blockentity.SmeltableBlockEntity;
import com.kazi_cat.papercraft_magic_decoration.datamap.data.SmeltableBlockData;
import com.kazi_cat.papercraft_magic_decoration.datamap.resources.SmeltableBlockDataReloadListener;
import com.kazi_cat.papercraft_magic_decoration.init.ModBlocks;
import com.kazi_cat.papercraft_magic_decoration.utils.VoxelShapeUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.EnumMap;

@SuppressWarnings("unchecked")
public class MonsterSteakBlock extends WaterloggedMultipartBlock implements SmeltableBlock, EntityBlock {
    private static final EnumMap<Direction, VoxelShape>[] SHAPE_MAP = new EnumMap[] {
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 0, 16, 2, 16),
                    Block.box(0, 1, 3, 13, 10, 16)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 0, 16, 2, 16),
                    Block.box(0, 2, 3, 16, 10, 16)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 0, 16, 2, 16),
                    Block.box(3, 2, 3, 16, 10, 16)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 0, 16, 2, 16),
                    Block.box(0, 2, 0, 13, 10, 13)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 0, 16, 2, 16),
                    Block.box(0, 2, 0, 16, 10, 13)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 0, 16, 2, 16),
                    Block.box(3, 2, 0, 16, 10, 8)
            ))
    };

    public MonsterSteakBlock(Properties properties) {
        super(properties, MultipartLayouts.GRID_XZ_2x3);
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
        SmeltableBlockData data = SmeltableBlockDataReloadListener.INSTANCE.getOrDefault(this, null);
        boolean cooked = data != null && context.getItemInHand().is(data.result());
        return super.placementState(context, state).setValue(COOKED, cooked);
    }

    @Override
    public void handleRemove(Level level, BlockPos pos, BlockState state, @Nullable Player player) {
        if (!state.getValue(COOKED)) {
            super.handleRemove(level, pos, state, player);
        }
    }

    @Override
    protected boolean dropsFromAnchorOnly(BlockState state) {
        return !state.getValue(COOKED);
    }

    @Override
    public boolean hasHeatSource(Level level, BlockState state, BlockPos pos) {
        for (BlockPos part : getOrderedParts(pos, state)) {
            if (!SmeltableBlock.super.hasHeatSource(level, level.getBlockState(part), part)) {
                return false;
            }
        }
        return true;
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

    @Nullable
    @SuppressWarnings("all")
    protected static <E extends BlockEntity, A extends BlockEntity> BlockEntityTicker<A> createTickerHelper(
            BlockEntityType<A> serverType, BlockEntityType<E> clientType, BlockEntityTicker<? super E> ticker) {
        return clientType == serverType ? (BlockEntityTicker<A>) ticker : null;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return isAnchor(state) ? new SmeltableBlockEntity(pos, state) : null;
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        if (state.getValue(COOKED)) {
            return null;
        }
        return createTickerHelper(blockEntityType, ModBlockEntities.SMELTABLE_BE.get(),
                (levelIn, blockPos, blockState, smeltable) -> smeltable.tick(levelIn));
    }

    @Override
    protected VoxelShape shapeFor(int part, BlockState state) {
        int index = Mth.clamp(part, 0, SHAPE_MAP.length - 1);
        return SHAPE_MAP[index].get(state.getValue(FACING));
    }
}
