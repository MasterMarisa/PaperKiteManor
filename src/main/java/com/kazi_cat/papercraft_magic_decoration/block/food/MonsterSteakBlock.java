package com.kazi_cat.papercraft_magic_decoration.block.food;

import com.kazi_cat.papercraft_magic_decoration.api.block.SmeltableBlock;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.MultipartLayouts;
import com.kazi_cat.papercraft_magic_decoration.utils.VoxelShapeUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.EnumMap;

@SuppressWarnings("unchecked")
public class MonsterSteakBlock extends SmeltableMultipartBlock {
    private static final EnumMap<Direction, VoxelShape>[] SHAPE_MAP = new EnumMap[] {
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 0, 16, 2, 16),
                    Block.box(0, 1, 3, 13, 10, 16)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 0, 16, 2, 16),
                    Block.box(0, 2, 3, 16, 10, 16)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 0, 16, 2, 16),
                    Block.box(3, 2, 3, 16, 10, 16)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 0, 16, 2, 16),
                    Block.box(0, 2, 0, 13, 10, 13)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 0, 16, 2, 16),
                    Block.box(0, 2, 0, 16, 10, 13)
            )),
            VoxelShapeUtils.horizontalShapes(Shapes.or(
                    Block.box(0, 0, 0, 16, 2, 16),
                    Block.box(3, 2, 0, 16, 10, 8)
            ))
    };

    public MonsterSteakBlock(Properties properties) {
        super(properties, MultipartLayouts.GRID_XZ_2x3);
    }

    @Override
    public void handleRemove(Level level, BlockPos pos, BlockState state, @Nullable Player player) {
        if (!SmeltableBlock.isCooked(state)) {
            super.handleRemove(level, pos, state, player);
        }
    }

    @Override
    protected boolean dropsFromAnchorOnly(BlockState state) {
        return !SmeltableBlock.isCooked(state);
    }

    @Override
    protected VoxelShape shapeFor(int part, BlockState state) {
        int index = Mth.clamp(part, 0, SHAPE_MAP.length - 1);
        return SHAPE_MAP[index].get(state.getValue(FACING));
    }
}
