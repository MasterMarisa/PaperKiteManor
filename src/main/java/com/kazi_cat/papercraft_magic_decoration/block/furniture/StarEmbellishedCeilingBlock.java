package com.kazi_cat.papercraft_magic_decoration.block.furniture;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;

public class StarEmbellishedCeilingBlock extends FaceAttachedHorizontalDirectionalBlock {
    public static final com.mojang.serialization.MapCodec<StarEmbellishedCeilingBlock> CODEC = simpleCodec(StarEmbellishedCeilingBlock::new);

    @Override
    protected com.mojang.serialization.MapCodec<? extends net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    public StarEmbellishedCeilingBlock(Properties properties) {
        super(properties);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return true;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, FACE);
    }
}
