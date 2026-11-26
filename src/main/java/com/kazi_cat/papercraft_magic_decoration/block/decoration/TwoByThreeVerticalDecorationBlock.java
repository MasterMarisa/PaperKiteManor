package com.kazi_cat.papercraft_magic_decoration.block.decoration;

import com.kazi_cat.papercraft_magic_decoration.block.base.WaterloggedMultipartBlock;
import com.kazi_cat.papercraft_magic_decoration.block.base.MultipartLayouts;
import com.kazi_cat.papercraft_magic_decoration.block.base.PartFrame;
import com.kazi_cat.papercraft_magic_decoration.utils.VoxelShapeUtils;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.EnumMap;

@SuppressWarnings("unchecked")
public class TwoByThreeVerticalDecorationBlock extends WaterloggedMultipartBlock {
    protected final EnumMap<Direction, VoxelShape>[] shapeMap;

    public TwoByThreeVerticalDecorationBlock(Properties properties, VoxelShape... shapes) {
        super(properties, MultipartLayouts.GRID_XZ_2x3);
        this.shapeMap = new EnumMap[shapes.length];
        for (int i = 0; i < shapes.length; i++) {
            this.shapeMap[i] = VoxelShapeUtils.horizontalShapes(shapes[i]);
        }
    }

    @Override
    protected PartFrame frame(BlockState state) {
        return PartFrame.standing(state.getValue(FACING));
    }

    @Override
    protected VoxelShape shapeFor(int part, BlockState state) {
        int index = Mth.clamp(part, 0, shapeMap.length - 1);
        return shapeMap[index].get(state.getValue(FACING));
    }
}
