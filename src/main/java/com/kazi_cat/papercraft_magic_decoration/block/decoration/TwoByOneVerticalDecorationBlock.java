package com.kazi_cat.papercraft_magic_decoration.block.decoration;

import com.kazi_cat.papercraft_magic_decoration.block.base.WaterloggedMultipartBlock;
import com.kazi_cat.papercraft_magic_decoration.block.base.MultipartLayouts;
import com.kazi_cat.papercraft_magic_decoration.block.base.PartFrame;
import com.kazi_cat.papercraft_magic_decoration.utils.VoxelShapeUtils;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.EnumMap;

public class TwoByOneVerticalDecorationBlock extends WaterloggedMultipartBlock {
    protected final EnumMap<Direction, VoxelShape> shapesBelow;
    protected final EnumMap<Direction, VoxelShape> shapesAbove;

    public TwoByOneVerticalDecorationBlock(Properties properties, VoxelShape shapeBelow, VoxelShape shapeAbove) {
        super(properties, MultipartLayouts.PAIR_Z);
        this.shapesBelow = VoxelShapeUtils.horizontalShapes(shapeBelow);
        this.shapesAbove = VoxelShapeUtils.horizontalShapes(shapeAbove);
    }

    @Override
    protected PartFrame frame(BlockState state) {
        return PartFrame.standing(state.getValue(FACING));
    }

    @Override
    protected VoxelShape shapeFor(int part, BlockState state) {
        return (part == 0 ? shapesBelow : shapesAbove).get(state.getValue(FACING));
    }
}
