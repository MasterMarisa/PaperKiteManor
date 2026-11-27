package com.kazi_cat.papercraft_magic_decoration.block.base.multipart;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.properties.AttachFace;

import java.util.Objects;

@FunctionalInterface
public interface PartFrame {
    BlockPos toWorld(BlockPos local);

    default BlockPos toWorld(int x, int y, int z) {
        return toWorld(new BlockPos(x, y, z));
    }

    static PartFrame horizontal(Direction facing) {
        requireHorizontal(facing);
        return of(facing.getCounterClockWise(), Direction.UP, facing.getOpposite());
    }

    static PartFrame standing(Direction facing) {
        requireHorizontal(facing);
        return of(facing.getCounterClockWise(), facing.getOpposite(), Direction.UP);
    }

    static PartFrame attach(Direction facing, AttachFace face) {
        requireHorizontal(facing);
        Objects.requireNonNull(face, "face");
        Direction back = switch (face) {
            case WALL -> facing.getOpposite();
            case FLOOR -> Direction.UP;
            case CEILING -> Direction.DOWN;
        };
        Direction up = face == AttachFace.WALL ? Direction.UP : facing.getOpposite();
        return of(facing.getCounterClockWise(), up, back);
    }

    static PartFrame of(Direction right, Direction up, Direction back) {
        Objects.requireNonNull(right, "right");
        Objects.requireNonNull(up, "up");
        Objects.requireNonNull(back, "back");
        if (right.getAxis() == up.getAxis()
                || right.getAxis() == back.getAxis()
                || up.getAxis() == back.getAxis()) {
            throw new IllegalArgumentException(
                    "PartFrame axes must be perpendicular: right=" + right + ", up=" + up + ", back=" + back);
        }
        return local -> BlockPos.ZERO
                .relative(right, local.getX())
                .relative(up, local.getY())
                .relative(back, local.getZ());
    }

    private static void requireHorizontal(Direction facing) {
        Objects.requireNonNull(facing, "facing");
        if (facing.getAxis().isVertical()) {
            throw new IllegalArgumentException("facing must be horizontal, got " + facing);
        }
    }
}
