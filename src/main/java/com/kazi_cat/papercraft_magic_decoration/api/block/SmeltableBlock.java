package com.kazi_cat.papercraft_magic_decoration.api.block;

import com.kazi_cat.papercraft_magic_decoration.blockentity.SmeltableBlockEntity;
import com.kazi_cat.papercraft_magic_decoration.datamap.data.SmeltableBlockData;
import com.kazi_cat.papercraft_magic_decoration.datamap.resources.SmeltableBlockDataReloadListener;
import com.kazi_cat.papercraft_magic_decoration.init.tag.TagMod;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.jetbrains.annotations.Nullable;

public interface SmeltableBlock {
    BooleanProperty COOKED = BooleanProperty.create("cooked");

    static boolean isCooked(BlockState state) {
        return state.hasProperty(COOKED) && state.getValue(COOKED);
    }

    static BlockState setCooked(BlockState state, boolean cooked) {
        return state.hasProperty(COOKED) ? state.setValue(COOKED, cooked) : state;
    }

    static boolean isResultItem(Block block, ItemStack stack) {
        SmeltableBlockData data = SmeltableBlockDataReloadListener.get(block);
        return data != null && !stack.isEmpty() && stack.is(data.result());
    }

    @Nullable
    static <T extends BlockEntity> BlockEntityTicker<T> ticker(BlockEntityType<T> type,
                                                               BlockEntityType<? extends SmeltableBlockEntity> expected) {
        if (type != expected) {
            return null;
        }
        return (level, pos, state, blockEntity) -> {
            if (blockEntity instanceof SmeltableBlockEntity smeltable) {
                smeltable.tick(level);
            }
        };
    }

    default boolean hasHeatSource(Level level, BlockState state, BlockPos pos) {
        BlockState belowState = level.getBlockState(pos.below());
        if (belowState.hasProperty(BlockStateProperties.LIT)) {
            return belowState.getValue(BlockStateProperties.LIT);
        }
        return belowState.is(TagMod.HEAT_SOURCE_WITHOUT_LIT);
    }

    default void onCookFinished(Level level, BlockState state, BlockPos pos) {
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.SMOKE,
                    pos.getX() + 0.5,
                    pos.getY() + 0.5,
                    pos.getZ() + 0.5,
                    16, 0.25, 0.5, 0.25, 0.03);
        }
        BlockState cooked = setCooked(state, true);
        if (cooked != state) {
            level.setBlock(pos, cooked, Block.UPDATE_CLIENTS);
        }
    }

    @Nullable
    default BlockEntity getBlockEntity(Level level, BlockState state, BlockPos pos) {
        return level.getBlockEntity(pos);
    }
}
