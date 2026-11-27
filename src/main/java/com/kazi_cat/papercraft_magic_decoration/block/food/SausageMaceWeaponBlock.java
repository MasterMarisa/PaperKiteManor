package com.kazi_cat.papercraft_magic_decoration.block.food;

import com.kazi_cat.papercraft_magic_decoration.init.ModBlockEntities;

import com.kazi_cat.papercraft_magic_decoration.api.block.ICustomRenderBoundingBox;
import com.kazi_cat.papercraft_magic_decoration.api.block.SmeltableBlock;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.MultipartLayouts;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.PartFrame;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.WaterloggedMultipartBlock;
import com.kazi_cat.papercraft_magic_decoration.blockentity.AnimatedSmeltableBlockEntity;
import com.kazi_cat.papercraft_magic_decoration.blockentity.SmeltableBlockEntity;
import com.kazi_cat.papercraft_magic_decoration.datamap.data.SmeltableBlockData;
import com.kazi_cat.papercraft_magic_decoration.datamap.resources.SmeltableBlockDataReloadListener;
import com.kazi_cat.papercraft_magic_decoration.init.ModBlocks;
import com.kazi_cat.papercraft_magic_decoration.utils.VoxelShapeUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.EnumMap;

@SuppressWarnings("deprecation")
public class SausageMaceWeaponBlock extends WaterloggedMultipartBlock implements SmeltableBlock, EntityBlock, ICustomRenderBoundingBox {
    public static final EnumProperty<AttachFace> FACE = BlockStateProperties.ATTACH_FACE;

    private static final EnumMap<Direction, VoxelShape> SHAPE0 = VoxelShapeUtils.horizontalShapes(Block.box(6, 6, 0, 10, 10, 16));
    private static final EnumMap<Direction, VoxelShape> SHAPE1 = VoxelShapeUtils.horizontalShapes(Block.box(1, 1, 0, 15, 15, 16));
    private static final EnumMap<Direction, VoxelShape> SHAPE2 = VoxelShapeUtils.horizontalShapes(Block.box(1, 1, 0, 15, 15, 16));
    private static final EnumMap<Direction, VoxelShape> SHAPE3 = VoxelShapeUtils.horizontalShapes(Block.box(1, 1, 0, 15, 15, 8));
    private static final EnumMap<Direction, VoxelShape> SHAPE0Y = VoxelShapeUtils.horizontalShapes(Block.box(6, 0, 6, 10, 16, 10));
    private static final EnumMap<Direction, VoxelShape> SHAPE1Y = VoxelShapeUtils.horizontalShapes(Block.box(1, 0, 1, 15, 16, 15));
    private static final EnumMap<Direction, VoxelShape> SHAPE2Y = VoxelShapeUtils.horizontalShapes(Block.box(1, 0, 1, 15, 16, 15));
    private static final EnumMap<Direction, VoxelShape> SHAPE3F = VoxelShapeUtils.horizontalShapes(Block.box(1, 0, 1, 15, 8, 15));
    private static final EnumMap<Direction, VoxelShape> SHAPE3C = VoxelShapeUtils.horizontalShapes(Block.box(1, 8, 1, 15, 16, 15));

    public SausageMaceWeaponBlock(Properties properties) {
        super(properties, MultipartLayouts.SAUSAGE_4);
    }

    @Override
    protected void createMultipartStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, FACE, COOKED, WATERLOGGED, partProperty);
    }

    @Override
    protected BlockState defaultState(BlockState state) {
        return super.defaultState(state)
                .setValue(COOKED, false)
                .setValue(FACE, AttachFace.WALL);
    }

    @Override
    protected PartFrame frame(BlockState state) {
        return PartFrame.attach(state.getValue(FACING), state.getValue(FACE));
    }

    @Override
    protected BlockState placementState(BlockPlaceContext context, BlockState state) {
        Direction face = context.getClickedFace();
        Direction nearest = context.getNearestLookingDirection();
        boolean isVertical = face.getAxis() == Direction.Axis.Y;
        Direction facing = isVertical ? context.getHorizontalDirection().getOpposite() : face.getOpposite();
        state = state.setValue(FACING, facing);
        if (isVertical && nearest == face.getOpposite()) {
            state = state.setValue(FACE, face == Direction.UP ? AttachFace.FLOOR : AttachFace.CEILING);
        }
        SmeltableBlockData data = SmeltableBlockDataReloadListener.INSTANCE.getOrDefault(this, null);
        boolean cooked = data != null && context.getItemInHand().is(data.result());
        return state.setValue(COOKED, cooked);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hitResult) {
        ItemStack itemInHand = player.getItemInHand(hand);
        if (hand != InteractionHand.MAIN_HAND || !itemInHand.isEmpty() || state.getValue(FACE) != AttachFace.WALL) {
            return InteractionResult.PASS;
        }

        if (getBlockEntity(level, state, pos) instanceof SmeltableBlockEntity smeltableBE) {
            return smeltableBE.flip(level, player) ? InteractionResult.SUCCESS : InteractionResult.PASS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public boolean hasHeatSource(Level level, BlockState state, BlockPos pos) {
        Direction facing = state.getValue(FACING).getOpposite();
        BlockPos pos1 = pos.relative(facing);
        BlockState state1 = level.getBlockState(pos1);
        return state.getValue(FACE) == AttachFace.WALL
                && SmeltableBlock.super.hasHeatSource(level, state, pos)
                && SmeltableBlock.super.hasHeatSource(level, state1, pos1);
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
        return isAnchor(state) ? new AnimatedSmeltableBlockEntity(pos, state) : null;
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        if (state.getValue(COOKED) || state.getValue(FACE) != AttachFace.WALL) {
            return null;
        }
        return createTickerHelper(blockEntityType, ModBlockEntities.ANIMATED_SMELTABLE_BE.get(),
                (levelIn, blockPos, blockState, smeltable) -> smeltable.tick(levelIn));
    }

    @Override
    protected VoxelShape shapeFor(int part, BlockState state) {
        Direction facing = state.getValue(FACING);
        AttachFace face = state.getValue(FACE);
        return switch (part) {
            case 0 -> switch (face) {
                case WALL -> SHAPE0.get(facing);
                case FLOOR, CEILING -> SHAPE0Y.get(facing);
            };
            case 1 -> switch (face) {
                case WALL -> SHAPE1.get(facing);
                case FLOOR, CEILING -> SHAPE1Y.get(facing);
            };
            case 2 -> switch (face) {
                case WALL -> SHAPE2.get(facing);
                case FLOOR, CEILING -> SHAPE2Y.get(facing);
            };
            case 3 -> switch (face) {
                case WALL -> SHAPE3.get(facing);
                case FLOOR -> SHAPE3F.get(facing);
                case CEILING -> SHAPE3C.get(facing);
            };
            default -> Shapes.empty();
        };
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }
}
