package com.kazi_cat.papercraft_magic_decoration.block.plant;

import com.kazi_cat.papercraft_magic_decoration.block.base.decoration.WaterloggedDecorationBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

@SuppressWarnings("deprecation")
public class CoffeeFlowersBlock extends WaterloggedDecorationBlock {
    public static final com.mojang.serialization.MapCodec<CoffeeFlowersBlock> CODEC = simpleCodec(CoffeeFlowersBlock::new);

    @Override
    protected com.mojang.serialization.MapCodec<? extends net.minecraft.world.level.block.Block> codec() {
        return CODEC;
    }

    public CoffeeFlowersBlock(Properties properties) {
        super(properties, null);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState,
                                  LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (direction == Direction.DOWN && !neighborState.isFaceSturdy(level, pos, Direction.UP)) {
            return Blocks.AIR.defaultBlockState();
        }
        return state;
    }
}
