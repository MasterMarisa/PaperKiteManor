package com.kazi_cat.papercraft_magic_decoration.block.base.decoration;

import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.WaterloggedMultipartBlock;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.MultipartLayouts;
import com.kazi_cat.papercraft_magic_decoration.utils.VoxelShapeUtils;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.EnumMap;

public class HorizontalPairDecorationBlock extends WaterloggedMultipartBlock {
    protected final EnumMap<Direction, VoxelShape> shapesFront;
    protected final EnumMap<Direction, VoxelShape> shapesBehind;

    public HorizontalPairDecorationBlock(Properties properties, VoxelShape shapeFront, VoxelShape shapeBehind) {
        super(properties, MultipartLayouts.PAIR_Z);
        this.shapesFront = VoxelShapeUtils.horizontalShapes(shapeFront);
        this.shapesBehind = VoxelShapeUtils.horizontalShapes(shapeBehind);
    }

    @Override
    protected VoxelShape shapeFor(int part, BlockState state) {
        return (part == 0 ? shapesFront : shapesBehind).get(state.getValue(FACING));
    }
}
