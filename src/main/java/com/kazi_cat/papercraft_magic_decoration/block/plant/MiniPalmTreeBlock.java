package com.kazi_cat.papercraft_magic_decoration.block.plant;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;

public class MiniPalmTreeBlock extends TemplateSaplingBlock {
    public MiniPalmTreeBlock(Properties properties, Entry... entries) {
        super(properties, entries);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return super.mayPlaceOn(state, level, pos) || state.is(BlockTags.SAND);
    }
}
