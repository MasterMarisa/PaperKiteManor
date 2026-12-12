package com.kazi_cat.papercraft_magic_decoration.block.furniture;

import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.WaterloggedMultipartBlock;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.MultipartLayouts;
import com.kazi_cat.papercraft_magic_decoration.utils.VoxelShapeUtils;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.EnumMap;

@SuppressWarnings("unchecked")
public class RedVelvetChaiseLongueBlock extends WaterloggedMultipartBlock {
    public static final com.mojang.serialization.MapCodec<RedVelvetChaiseLongueBlock> CODEC = simpleCodec(RedVelvetChaiseLongueBlock::new);

    @Override
    protected com.mojang.serialization.MapCodec<? extends net.minecraft.world.level.block.Block> codec() {
        return CODEC;
    }

    private static final EnumMap<Direction, VoxelShape>[] SHAPE_MAP = new EnumMap[] {
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 9.5, 7, 5, 13.5),
                    Block.box(0, 5, 9, 7, 8, 16),
                    Block.box(0, 8, 8, 7, 14, 16),
                    Block.box(3, 9, 7, 10.5, 16, 16)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 5, 9, 16, 8, 16),
                    Block.box(0, 8, 8, 16, 14, 16),
                    Block.box(7, 14, 7, 15, 16, 16)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(3, 0, 9.5, 9, 5, 13.5),
                    Block.box(3, 5, 9, 16, 8, 16),
                    Block.box(2, 8, 8, 16, 14, 16)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 8.5, 7, 5, 12.5),
                    Block.box(0, 5, 0, 7, 14, 13),
                    Block.box(3, 9, 0, 10.5, 16, 10),
                    Block.box(0, 8, 10, 9, 16, 16)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 5, 0, 16, 14, 13),
                    Block.box(0, 8, 10, 16, 16, 16)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(3, 0, 8.5, 10, 5, 12.5),
                    Block.box(3, 5, 0, 16, 8, 13),
                    Block.box(2, 8, 0, 16, 14, 14),
                    Block.box(6, 8, 10, 16, 16, 16)
            )),
            VoxelShapeUtils.horizontalShapes(Block.box(0, 0, 7, 13, 13, 16)),
            VoxelShapeUtils.horizontalShapes(Block.box(7, 0, 7, 15, 6, 16)),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 0, 13, 13, 10),
                    Block.box(0, 0, 10, 9, 14, 16)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(7, 0, 0, 15, 6, 10),
                    Block.box(8, 0, 10, 16, 14, 16),
                    Block.box(0, 0, 10, 8, 5, 16),
                    Block.box(4, 0, 10, 8, 10, 16)
            )),
            VoxelShapeUtils.horizontalShapes(Block.box(6, 0, 10, 16, 5, 16))
    };

    public RedVelvetChaiseLongueBlock(Properties properties) {
        super(properties, MultipartLayouts.CHAISE_11);
    }

    @Override
    protected VoxelShape shapeFor(int part, BlockState state) {
        return SHAPE_MAP[part].get(state.getValue(FACING));
    }
}
