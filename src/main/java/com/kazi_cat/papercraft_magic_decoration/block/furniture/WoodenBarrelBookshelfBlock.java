package com.kazi_cat.papercraft_magic_decoration.block.furniture;

import com.kazi_cat.papercraft_magic_decoration.block.base.decoration.AnimatedDecorationBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public class WoodenBarrelBookshelfBlock extends AnimatedDecorationBlock {
    public WoodenBarrelBookshelfBlock(Properties properties, VoxelShape shape) {
        super(properties, shape);
    }

    @Override
    public float getEnchantPowerBonus(BlockState state, LevelReader level, BlockPos pos) {
        return 2.0F;
    }
}
