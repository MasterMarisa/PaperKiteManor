package com.kazi_cat.papercraft_magic_decoration.block.plant;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.MossBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.util.TriState;


public class CanopyFernBlock extends MossBlock {
    public static final com.mojang.serialization.MapCodec<net.minecraft.world.level.block.MossBlock> CODEC = simpleCodec(CanopyFernBlock::new);

    @Override
    public com.mojang.serialization.MapCodec<net.minecraft.world.level.block.MossBlock> codec() {
        return CODEC;
    }

    public CanopyFernBlock(Properties properties) {
        super(properties);
    }

    @Override
    public TriState canSustainPlant(BlockState state, BlockGetter level, BlockPos soilPosition, Direction facing, BlockState plant) {
        if (facing.getAxis() != Direction.Axis.Y) return TriState.FALSE;
        if (plant.is(BlockTags.CROPS)) return TriState.TRUE;
        return super.canSustainPlant(state, level, soilPosition, facing, plant);
    }
}
