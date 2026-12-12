package com.kazi_cat.papercraft_magic_decoration.block.base.multipart;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.List;

@SuppressWarnings("deprecation")
public abstract class MultipartBlock extends Block {
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;

    protected final MultipartLayout layout;
    protected final IntegerProperty partProperty;

    @SuppressWarnings("this-escape")
    protected MultipartBlock(Properties properties, MultipartLayout layout) {
        super(properties);
        this.layout = layout;
        this.partProperty = IntegerProperty.create("part", 0, layout.partCount() - 1);

        StateDefinition.Builder<Block, BlockState> builder = new StateDefinition.Builder<>(this);
        this.createMultipartStateDefinition(builder);
        this.stateDefinition = builder.create(Block::defaultBlockState, BlockState::new);
        this.registerDefaultState(this.defaultState(this.stateDefinition.any()));
    }

    protected MultipartBlock(Properties properties, int parts) {
        this(properties, linearLayout(parts));
    }

    private static MultipartLayout linearLayout(int parts) {
        MultipartLayout.Builder builder = MultipartLayout.builder(parts);
        for (int part = 0; part < parts; part++) {
            builder.part(part, 0, 0, part);
        }
        return builder.anchor(0).defaultPart(0).build();
    }

    protected void createMultipartStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, partProperty);
    }

    protected BlockState defaultState(BlockState state) {
        return state.setValue(partProperty, layout.defaultPart());
    }

    protected PartFrame frame(BlockState state) {
        return PartFrame.horizontal(state.getValue(FACING));
    }

    protected BlockState placementState(BlockPlaceContext context, BlockState state) {
        return state.setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    protected boolean canPlaceParts(BlockPlaceContext context, BlockState state) {
        for (BlockPos part : getOrderedParts(context.getClickedPos(), state)) {
            if (!context.getLevel().getBlockState(part).canBeReplaced(context)) {
                return false;
            }
        }
        return true;
    }

    public MultipartLayout getLayout() {
        return layout;
    }

    public int part(BlockState state) {
        return state.getValue(partProperty);
    }

    public boolean isAnchor(BlockState state) {
        return layout.isAnchor(part(state));
    }

    public List<BlockPos> getOrderedParts(BlockPos pos, BlockState state) {
        return layout.worldParts(pos, part(state), frame(state));
    }

    public BlockPos anchorPos(BlockPos pos, BlockState state) {
        return layout.anchorPos(pos, part(state), frame(state));
    }

    protected VoxelShape shapeFor(int part, BlockState state) {
        return Shapes.empty();
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shapeFor(part(state), state);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = this.placementState(context, this.defaultBlockState());
        return canPlaceParts(context, state) ? state : null;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state,
                            @Nullable LivingEntity placer, ItemStack stack) {
        List<BlockPos> parts = getOrderedParts(pos, state);
        for (int i = 0; i < parts.size(); i++) {
            if (i == layout.defaultPart()) {
                continue;
            }
            BlockPos partPos = parts.get(i);
            level.setBlock(partPos,
                    sharePartState(state.setValue(partProperty, i), i, partPos, level), Block.UPDATE_ALL);
        }
    }

    protected BlockState sharePartState(BlockState state, int part, BlockPos pos, Level level) {
        return state;
    }

    protected boolean dropsFromAnchorOnly(BlockState state) {
        return true;
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        if (dropsFromAnchorOnly(state) && !isAnchor(state)) {
            return List.of();
        }
        return super.getDrops(state, params);
    }

    public AABB getRenderBoundingBox(BlockState state, BlockPos pos) {
        return layout.bounds(pos, part(state), frame(state));
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        handleRemove(level, pos, state, player);
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    public void onBlockExploded(BlockState state, Level level, BlockPos pos, Explosion explosion) {
        boolean drop = state.canDropFromExplosion(level, pos, explosion);
        handleRemove(level, pos, state, drop, drop ? pos : null);
        super.onBlockExploded(state, level, pos, explosion);
    }

    @Override
    public @Nullable PushReaction getPistonPushReaction(BlockState state) {
        return PushReaction.BLOCK;
    }

    public final void handleRemove(Level level, BlockPos pos, BlockState state, @Nullable Player player) {
        handleRemove(level, pos, state, !(player != null && player.isCreative()), null);
    }

    protected void handleRemove(Level level, BlockPos pos, BlockState state, boolean drop, @Nullable BlockPos skipDrops) {
        for (BlockPos part : getOrderedParts(pos, state)) {
            if (!part.equals(skipDrops)) {
                level.destroyBlock(part, drop);
            }
        }
    }

    public IntegerProperty getPartProperty() {
        return this.partProperty;
    }
}
