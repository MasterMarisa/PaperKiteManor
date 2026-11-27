package com.kazi_cat.papercraft_magic_decoration.block.plant;

import com.kazi_cat.papercraft_magic_decoration.block.base.decoration.SimpleDecorationBlock;
import com.kazi_cat.papercraft_magic_decoration.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

@SuppressWarnings("deprecation")
public class CoffeeFruitingStemBlock extends SimpleDecorationBlock {
    public CoffeeFruitingStemBlock(Properties properties, VoxelShape shape) {
        super(properties, shape);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState,
                                  LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (direction == Direction.DOWN
                && !(neighborState.isFaceSturdy(level, pos, Direction.UP)
                || neighborState.is(ModBlocks.COFFEE_PASTINACA_SATIVA_RIM.get()))) {
            return Blocks.AIR.defaultBlockState();
        }
        return state;
    }
}
