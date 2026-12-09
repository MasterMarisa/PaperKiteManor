package com.kazi_cat.papercraft_magic_decoration.api.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public interface ICustomRenderBoundingBox {
    AABB getRenderBoundingBox(BlockState state, BlockPos pos);
}