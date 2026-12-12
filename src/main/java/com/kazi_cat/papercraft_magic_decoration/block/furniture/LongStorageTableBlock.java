package com.kazi_cat.papercraft_magic_decoration.block.furniture;

import com.kazi_cat.papercraft_magic_decoration.api.block.ICustomRenderBoundingBox;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.MultipartLayouts;
import com.kazi_cat.papercraft_magic_decoration.block.base.multipart.WaterloggedMultipartBlock;
import com.kazi_cat.papercraft_magic_decoration.blockentity.SimpleAnimatedBlockEntity;
import com.kazi_cat.papercraft_magic_decoration.utils.VoxelShapeUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.EnumMap;

@SuppressWarnings({"unchecked","deprecation"})
public class LongStorageTableBlock extends WaterloggedMultipartBlock implements EntityBlock, ICustomRenderBoundingBox {
    protected final EnumMap<Direction, VoxelShape>[] shapeMap;

    public LongStorageTableBlock(Properties properties, VoxelShape... shapes) {
        super(properties, MultipartLayouts.ROW_X_3);
        this.shapeMap = new EnumMap[shapes.length];
        for (int i = 0; i < shapes.length; i++) {
            this.shapeMap[i] = VoxelShapeUtils.horizontalShapes(shapes[i]);
        }
    }

    @Override
    protected net.minecraft.world.ItemInteractionResult useItemOn(net.minecraft.world.item.ItemStack itemstack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (player.getItemInHand(hand).isEmpty()
                && level.getBlockEntity(anchorPos(pos, state)) instanceof SimpleAnimatedBlockEntity be
                && be.triggerAnimation()) {
            return net.minecraft.world.ItemInteractionResult.SUCCESS;
        }
        return net.minecraft.world.ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return isAnchor(state) ? new SimpleAnimatedBlockEntity(pos, state) : null;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Override
    protected VoxelShape shapeFor(int part, BlockState state) {
        int index = Mth.clamp(part, 0, shapeMap.length - 1);
        return shapeMap[index].get(state.getValue(FACING));
    }
}
