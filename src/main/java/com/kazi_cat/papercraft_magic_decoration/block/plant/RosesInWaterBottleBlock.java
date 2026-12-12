package com.kazi_cat.papercraft_magic_decoration.block.plant;

import com.kazi_cat.papercraft_magic_decoration.block.base.decoration.VerticalPairDecorationBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

@SuppressWarnings("deprecation")
public class RosesInWaterBottleBlock extends VerticalPairDecorationBlock {
    public RosesInWaterBottleBlock(Properties properties, VoxelShape shapeBelow, VoxelShape shapeAbove) {
        super(properties, shapeBelow, shapeAbove);
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return part(state) == 0 ? getShape(state, level, pos, context) : Shapes.empty();
    }
}
