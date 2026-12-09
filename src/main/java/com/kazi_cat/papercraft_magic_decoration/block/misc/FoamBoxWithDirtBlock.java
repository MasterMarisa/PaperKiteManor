package com.kazi_cat.papercraft_magic_decoration.block.misc;


import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.util.TriState;


// TODO 泡沫种植箱的连接材质
@SuppressWarnings("deprecation")
public class FoamBoxWithDirtBlock extends FarmBlock {
    public static final com.mojang.serialization.MapCodec<net.minecraft.world.level.block.FarmBlock> CODEC = simpleCodec(FoamBoxWithDirtBlock::new);

    @Override
    public com.mojang.serialization.MapCodec<net.minecraft.world.level.block.FarmBlock> codec() {
        return CODEC;
    }

    @SuppressWarnings("this-escape")
    public FoamBoxWithDirtBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(MOISTURE, MAX_MOISTURE));
    }

    @Override
    protected net.minecraft.world.ItemInteractionResult useItemOn(net.minecraft.world.item.ItemStack itemstack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        net.minecraft.world.item.ItemStack itemInHand = itemstack;
        BlockState aboveState = level.getBlockState(pos.above());
        if (itemInHand.is(Items.ROTTEN_FLESH) && aboveState.getBlock() instanceof BonemealableBlock bonemealable) {
            if (level instanceof ServerLevel serverLevel) {
                itemInHand.shrink(1);
                bonemealable.performBonemeal(serverLevel, level.getRandom(), pos.above(), aboveState);
                level.levelEvent(1505, pos.above(), 0);
            }
            return net.minecraft.world.ItemInteractionResult.SUCCESS;
        }

        return net.minecraft.world.ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    public TriState canSustainPlant(BlockState state, BlockGetter level, BlockPos soilPosition, Direction facing, BlockState plant) {
        if (facing.getAxis() != Direction.Axis.Y) return TriState.FALSE;
        if (plant.is(BlockTags.CROPS)) return TriState.TRUE;
        return super.canSustainPlant(state, level, soilPosition, facing, plant);
    }
@Override
    public void randomTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {}

    @Override
    public boolean canSurvive(BlockState pState, LevelReader pLevel, BlockPos pPos) {
        return true;
    }

    @Override
    public void fallOn(Level level, BlockState state, BlockPos pos, Entity entity, float fallDistance) {
        entity.causeFallDamage(fallDistance, 1.0F, entity.damageSources().fall());
    }
}
