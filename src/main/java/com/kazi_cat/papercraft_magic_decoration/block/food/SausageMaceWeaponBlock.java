package com.kazi_cat.papercraft_magic_decoration.block.food;

import com.kazi_cat.papercraft_magic_decoration.api.block.ICustomRenderBoundingBox;
import com.kazi_cat.papercraft_magic_decoration.api.block.SmeltableBlock;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.MultipartLayouts;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.PartFrame;
import com.kazi_cat.papercraft_magic_decoration.blockentity.AnimatedSmeltableBlockEntity;
import com.kazi_cat.papercraft_magic_decoration.blockentity.SmeltableBlockEntity;
import com.kazi_cat.papercraft_magic_decoration.init.ModBlockEntities;
import com.kazi_cat.papercraft_magic_decoration.utils.VoxelShapeUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.EnumMap;

@SuppressWarnings("deprecation")
public class SausageMaceWeaponBlock extends SmeltableMultipartBlock implements ICustomRenderBoundingBox {
    public static final com.mojang.serialization.MapCodec<SausageMaceWeaponBlock> CODEC = simpleCodec(SausageMaceWeaponBlock::new);

    @Override
    protected com.mojang.serialization.MapCodec<? extends net.minecraft.world.level.block.Block> codec() {
        return CODEC;
    }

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
        return super.defaultState(state).setValue(FACE, AttachFace.WALL);
    }

    @Override
    protected PartFrame frame(BlockState state) {
        return PartFrame.attach(state.getValue(FACING), state.getValue(FACE));
    }

    @Override
    protected BlockState placementState(BlockPlaceContext context, BlockState state) {
        BlockState placed = super.placementState(context, state);
        Direction clickedFace = context.getClickedFace();
        boolean vertical = clickedFace.getAxis() == Direction.Axis.Y;
        Direction facing = vertical ? context.getHorizontalDirection().getOpposite() : clickedFace.getOpposite();
        placed = placed.setValue(FACING, facing);
        if (vertical && context.getNearestLookingDirection() == clickedFace.getOpposite()) {
            placed = placed.setValue(FACE, clickedFace == Direction.UP ? AttachFace.FLOOR : AttachFace.CEILING);
        }
        return placed;
    }

    @Override
    protected net.minecraft.world.ItemInteractionResult useItemOn(net.minecraft.world.item.ItemStack itemstack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        net.minecraft.world.item.ItemStack itemInHand = itemstack;
        if (hand != InteractionHand.MAIN_HAND || !itemInHand.isEmpty() || state.getValue(FACE) != AttachFace.WALL) {
            return net.minecraft.world.ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (getBlockEntity(level, state, pos) instanceof SmeltableBlockEntity smeltable
                && smeltable.flip(level, player)) {
            return net.minecraft.world.ItemInteractionResult.SUCCESS;
        }
        return net.minecraft.world.ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    public boolean hasHeatSource(Level level, BlockState state, BlockPos pos) {
        if (state.getValue(FACE) != AttachFace.WALL) {
            return false;
        }
        BlockPos frontPos = pos.relative(state.getValue(FACING).getOpposite());
        return hasHeatSourceAt(level, state, pos)
                && hasHeatSourceAt(level, level.getBlockState(frontPos), frontPos);
    }

    @Override
    protected SmeltableBlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new AnimatedSmeltableBlockEntity(pos, state);
    }

    @Override
    protected BlockEntityType<? extends SmeltableBlockEntity> blockEntityType() {
        return ModBlockEntities.ANIMATED_SMELTABLE_BE.get();
    }

    @Override
    protected boolean canTick(BlockState state) {
        return !SmeltableBlock.isCooked(state) && state.getValue(FACE) == AttachFace.WALL;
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
