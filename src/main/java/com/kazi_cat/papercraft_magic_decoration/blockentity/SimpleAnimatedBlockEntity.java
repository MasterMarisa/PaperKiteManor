package com.kazi_cat.papercraft_magic_decoration.blockentity;

import com.kazi_cat.papercraft_magic_decoration.init.ModBlockEntities;

import com.kazi_cat.papercraft_magic_decoration.api.block.ICustomRenderBoundingBox;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public class SimpleAnimatedBlockEntity extends BaseBlockEntity implements GeoBlockEntity {
    protected final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public SimpleAnimatedBlockEntity(BlockEntityType<?> entityType, BlockPos pos, BlockState state) {
        super(entityType, pos, state);
    }

    public SimpleAnimatedBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.SIMPLE_ANIMATED_BE.get(), pos, state);
    }

    public boolean triggerAnimation() {
        triggerAnim("main_controller", "animate");
        return true;
    }

    public AABB getRenderBoundingBox() {
        if (this.getBlockState().getBlock() instanceof ICustomRenderBoundingBox provider) {
            return provider.getRenderBoundingBox(this.getBlockState(), this.worldPosition);
        }
        return new net.minecraft.world.phys.AABB(this.worldPosition);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar data) {
        data.add(new AnimationController<>(this, "main_controller", 0, state -> {
            state.getController().setAnimation(RawAnimation.begin().thenLoop("0"));
            return PlayState.CONTINUE;
        }).triggerableAnim("animate", RawAnimation.begin().thenPlay("1")));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() { return this.cache; }
}
