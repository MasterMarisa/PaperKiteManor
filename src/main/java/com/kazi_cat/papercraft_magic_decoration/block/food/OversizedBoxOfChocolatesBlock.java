package com.kazi_cat.papercraft_magic_decoration.block.food;

import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.MultipartLayouts;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.WaterloggedMultipartBlock;
import com.kazi_cat.papercraft_magic_decoration.init.ModItems;
import com.kazi_cat.papercraft_magic_decoration.utils.ItemUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.Nullable;

import java.util.List;

@SuppressWarnings("deprecation")
public class OversizedBoxOfChocolatesBlock extends WaterloggedMultipartBlock {
    public static final BooleanProperty OPENED = BooleanProperty.create("opened");
    public static final IntegerProperty CONTENT = IntegerProperty.create("content", 0, 3);

    private static final VoxelShape SHAPE = Block.box(0, 0, 0, 16, 14, 16);
    private static final String TAG_CONTENT = "content";

    public OversizedBoxOfChocolatesBlock(Properties properties) {
        super(properties, MultipartLayouts.GRID_XZ_2x3);
    }

    @Override
    protected void createMultipartStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, WATERLOGGED, OPENED, CONTENT, partProperty);
    }

    @Override
    protected BlockState defaultState(BlockState state) {
        return super.defaultState(state)
                .setValue(OPENED, false)
                .setValue(CONTENT, 0);
    }

    @Override
    protected BlockState placementState(BlockPlaceContext context, BlockState state) {
        int[] contents = getContent(context.getItemInHand());
        return super.placementState(context, state)
                .setValue(CONTENT, contents != null ? contents[1] : 0);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hitResult) {
        if (hand != InteractionHand.MAIN_HAND) {
            return InteractionResult.PASS;
        }

        ItemStack itemInHand = player.getMainHandItem();
        if (state.getValue(OPENED)) {
            if (player.isSecondaryUseActive() && itemInHand.isEmpty()) {
                for (BlockPos part : getOrderedParts(pos, state)) {
                    level.setBlockAndUpdate(part, level.getBlockState(part).setValue(OPENED, false));
                }
                return InteractionResult.SUCCESS;
            }

            int content = state.getValue(CONTENT);
            if (!player.isSecondaryUseActive() && itemInHand.isEmpty() && content != 0) {
                if (!level.isClientSide) {
                    ItemHandlerHelper.giveItemToPlayer(player, getChocolateItem(content));
                }
                level.setBlockAndUpdate(pos, state.setValue(CONTENT, 0));
                return InteractionResult.SUCCESS;
            }

            if (!player.isSecondaryUseActive() && !itemInHand.isEmpty() && content == 0) {
                if (itemInHand.is(ModItems.TRUFFLE_CHOCOLATE.get())) {
                    if (!level.isClientSide) {
                        itemInHand.shrink(1);
                    }
                    level.setBlockAndUpdate(pos, state.setValue(CONTENT, 1));
                    return InteractionResult.SUCCESS;
                }

                if (itemInHand.is(ModItems.MILK_CHOCOLATE.get())) {
                    if (!level.isClientSide) {
                        itemInHand.shrink(1);
                    }
                    level.setBlockAndUpdate(pos, state.setValue(CONTENT, 2));
                    return InteractionResult.SUCCESS;
                }

                if (itemInHand.is(ModItems.PRALINE_CHOCOLATE.get())) {
                    if (!level.isClientSide) {
                        itemInHand.shrink(1);
                    }
                    level.setBlockAndUpdate(pos, state.setValue(CONTENT, 3));
                    return InteractionResult.SUCCESS;
                }
            }
        } else {
            if (itemInHand.isEmpty()) {
                for (BlockPos part : getOrderedParts(pos, state)) {
                    level.setBlockAndUpdate(part, level.getBlockState(part).setValue(OPENED, true));
                }
                return InteractionResult.SUCCESS;
            }
        }

        return InteractionResult.PASS;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        List<BlockPos> parts = getOrderedParts(pos, state);
        int[] contents = getContent(stack);
        for (int i = 0; i < parts.size(); i++) {
            if (i == getLayout().defaultPart()) {
                continue;
            }
            BlockPos partPos = parts.get(i);
            level.setBlock(partPos, state
                    .setValue(partProperty, i)
                    .setValue(CONTENT, contents != null ? contents[i] : 0)
                    .setValue(WATERLOGGED, level.getFluidState(partPos).getType() == Fluids.WATER), Block.UPDATE_ALL);
        }
    }

    @Override
    protected void handleRemove(Level level, BlockPos pos, BlockState state, boolean drop, @Nullable BlockPos skipDrops) {
        List<BlockPos> parts = getOrderedParts(pos, state);

        if (drop && !state.getValue(OPENED)) {
            ItemStack itemStack = asItem().getDefaultInstance();
            int[] content = new int[parts.size()];
            for (int i = 0; i < parts.size(); i++) {
                content[i] = level.getBlockState(parts.get(i)).getValue(CONTENT);
            }
            setContent(itemStack, content);
            ItemUtils.spawnItemEntity(level, pos.getCenter(), itemStack);
        }

        for (BlockPos part : parts) {
            if (!part.equals(skipDrops)) {
                level.destroyBlock(part, drop);
            }
        }
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        if (state.getValue(OPENED)) {
            return List.of(getChocolateItem(state.getValue(CONTENT)));
        }
        return List.of();
    }

    @Override
    protected VoxelShape shapeFor(int part, BlockState state) {
        return SHAPE;
    }

    private static ItemStack getChocolateItem(int content) {
        return switch (content) {
            case 1 -> ModItems.TRUFFLE_CHOCOLATE.get().getDefaultInstance();
            case 2 -> ModItems.MILK_CHOCOLATE.get().getDefaultInstance();
            case 3 -> ModItems.PRALINE_CHOCOLATE.get().getDefaultInstance();
            default -> ItemStack.EMPTY;
        };
    }

    public static int @Nullable [] getContent(ItemStack itemStack) {
        CompoundTag tag = itemStack.getOrCreateTag();
        if (tag.contains(TAG_CONTENT)) {
            return tag.getIntArray(TAG_CONTENT);
        }
        return null;
    }

    public static void setContent(ItemStack itemStack, int[] content) {
        itemStack.getOrCreateTag().putIntArray(TAG_CONTENT, content);
    }
}
