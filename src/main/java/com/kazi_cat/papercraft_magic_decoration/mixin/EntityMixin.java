package com.kazi_cat.papercraft_magic_decoration.mixin;

import com.kazi_cat.papercraft_magic_decoration.init.ModEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SuppressWarnings("all")
@Mixin({Entity.class})
public abstract class EntityMixin {
    @Inject(method = "lavaHurt", at = @At("HEAD"), cancellable = true)
    public void lavaHurt(CallbackInfo ci) {
        Entity entity = (Entity) (Object) this;
        if (!(entity instanceof LivingEntity living) || !living.hasEffect(ModEffects.CHUNKY_BOOTS.get())) {
            return;
        }
        BlockPos pos = living.blockPosition();
        BlockState state = living.level().getBlockState(pos);
        if (state.getBlock() instanceof LiquidBlock
                && state.getValue(LiquidBlock.LEVEL) == 0
                && CollisionContext.of(living).isAbove(LiquidBlock.STABLE_SHAPE, pos, true)
                && !living.level().getFluidState(pos.above()).is(FluidTags.LAVA)) {
            ci.cancel();
        }
    }
}
