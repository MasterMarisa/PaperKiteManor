package com.kazi_cat.papercraft_magic_decoration.block.functional;

import com.kazi_cat.papercraft_magic_decoration.init.ModBlockEntities;

import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.MultipartLayouts;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.WaterloggedMultipartBlock;
import com.kazi_cat.papercraft_magic_decoration.blockentity.CopperStillBlockEntity;
import com.kazi_cat.papercraft_magic_decoration.init.ModBlocks;
import com.kazi_cat.papercraft_magic_decoration.utils.VoxelShapeUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

import java.util.EnumMap;
import java.util.List;

@SuppressWarnings("unchecked")
public class CopperStillBlock extends WaterloggedMultipartBlock implements EntityBlock {
    public static final com.mojang.serialization.MapCodec<CopperStillBlock> CODEC = simpleCodec(CopperStillBlock::new);

    @Override
    protected com.mojang.serialization.MapCodec<? extends net.minecraft.world.level.block.Block> codec() {
        return CODEC;
    }


    public CopperStillBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
        super(properties, MultipartLayouts.STILL_4);
    }

    public static final IntegerProperty STATUS = IntegerProperty.create("status", 0, 3);

    private static final EnumMap<Direction, VoxelShape>[] SHAPE_MAP = new EnumMap[] {
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(1, 0, 1, 15, 16, 15),
                    Block.box(0, 0, 0, 16, 2, 16)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 0, 16, 2, 16),
                    Block.box(1, 2, 2, 13, 4, 14)
            )),
            VoxelShapeUtils.horizontalShapes(
                    Block.box(2, 0, 2, 13, 16, 14)
            ),
            VoxelShapeUtils.horizontalShapes(
                    Block.box(4, 7, 5, 16, 13, 11)
            )
    };

    public CopperStillBlock() {
        super(BlockBehaviour.Properties.of()
                .noOcclusion()
                .sound(SoundType.LANTERN)
                .requiresCorrectToolForDrops()
                .strength(4f, 20f), MultipartLayouts.STILL_4);
    }

    @Override
    protected void createMultipartStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, STATUS, WATERLOGGED, partProperty);
    }

    @Override
    protected BlockState defaultState(BlockState state) {
        return super.defaultState(state).setValue(STATUS, 0);
    }

    @Override
    protected net.minecraft.world.ItemInteractionResult useItemOn(net.minecraft.world.item.ItemStack itemstack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (hand != InteractionHand.MAIN_HAND) {
            return net.minecraft.world.ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        int part = part(state);
        BlockPos ep = anchorPos(pos, state);
        if (!(level.getBlockEntity(ep) instanceof CopperStillBlockEntity be)) {
            return net.minecraft.world.ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        if (level.isClientSide) {
            return net.minecraft.world.ItemInteractionResult.SUCCESS;
        }

        net.minecraft.world.item.ItemStack itemInHand = itemstack;
        switch (part) {
            case 0 -> {
                if (!itemInHand.isEmpty() && be.addFuel(level, player, itemInHand)) {
                    return net.minecraft.world.ItemInteractionResult.SUCCESS;
                }
            }
            case 2 -> {
                if (itemInHand.isEmpty()) {
                    if (be.removeIngredient(level, player)) {
                        return net.minecraft.world.ItemInteractionResult.SUCCESS;
                    }
                } else {
                    if (be.addIngredient(level, player, itemInHand)) {
                        return net.minecraft.world.ItemInteractionResult.SUCCESS;
                    }
                }
            }
            default -> {
                if (itemInHand.isEmpty()) {
                    if (be.takeOutResult(level, player)) {
                        return net.minecraft.world.ItemInteractionResult.SUCCESS;
                    }
                    if (be.removeWineBase(level, player)) {
                        return net.minecraft.world.ItemInteractionResult.SUCCESS;
                    }
                } else {
                    if (be.addWineBase(level, player, itemInHand)) {
                        return net.minecraft.world.ItemInteractionResult.SUCCESS;
                    }
                }
            }
        }

        return net.minecraft.world.ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Nullable
    @SuppressWarnings("all")
    protected static <E extends BlockEntity, A extends BlockEntity> BlockEntityTicker<A> createTickerHelper(
            BlockEntityType<A> serverType, BlockEntityType<E> clientType, BlockEntityTicker<? super E> ticker) {
        return clientType == serverType ? (BlockEntityTicker<A>) ticker : null;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return isAnchor(state) ? new CopperStillBlockEntity(pos, state) : null;
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        if (level.isClientSide || state.getValue(STATUS) != 2) {
            return null;
        }
        return createTickerHelper(blockEntityType, ModBlockEntities.COPPER_STILL_BE.get(),
                (levelIn, blockPos, blockState, be) -> be.tick(levelIn));
    }

    @Override
    public int getLightEmission(BlockState state, BlockGetter level, BlockPos pos) {
        return isAnchor(state) && state.getValue(STATUS) == 2 ? 13 : 0;
    }

    @Override
    protected VoxelShape shapeFor(int part, BlockState state) {
        return SHAPE_MAP[part].get(state.getValue(FACING));
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        if (!isAnchor(state)) {
            return List.of();
        }
        List<ItemStack> stacks = super.getDrops(state, params);
        int status = state.getValue(STATUS);
        if (status == 2) {
            return stacks;
        }
        BlockEntity parameter = params.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
        if (parameter instanceof CopperStillBlockEntity be) {
            ItemStackHandler items = be.getItems();
            for (int i = 0; i < items.getSlots(); i++) {
                ItemStack itemStack = items.getStackInSlot(i);
                if (!itemStack.isEmpty()) {
                    stacks.add(itemStack);
                }
            }
            if (!be.getWineBase().isEmpty()) {
                stacks.add(be.getWineBase());
            }
            if (status == 3 && !be.getResult().isEmpty()) {
                stacks.add(be.getResult());
            }
        }
        return stacks;
    }

    public static void updateStatus(Level level, BlockPos pos, BlockState state, int status) {
        if (state.getBlock() instanceof CopperStillBlock block) {
            for (BlockPos part : block.getOrderedParts(pos, state)) {
                BlockState origin = level.getBlockState(part);
                level.setBlockAndUpdate(part, origin.setValue(STATUS, Mth.clamp(status, 0, 3)));
            }
        }
    }
}
