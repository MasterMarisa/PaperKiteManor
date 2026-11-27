package com.kazi_cat.papercraft_magic_decoration.entity.base;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public abstract class AbstractGeoMob extends PathfinderMob implements GeoEntity {
    protected static final int TRANSITION_TICKS = 4;

    private static final float RESTING_LIMB_SWING = 0.15F;

    private static final long ATTACK_ANIMATION_TICKS = 7L;

    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    private boolean swinging;
    private long lastSwing;

    protected AbstractGeoMob(EntityType<? extends AbstractGeoMob> type, Level level) {
        super(type, level);
    }

    protected abstract AnimationSet animations();

    protected boolean isAttackingAnimationRequested() {
        return false;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "movement", TRANSITION_TICKS, this::movementPredicate));
        if (animations().attack() != null) {
            controllers.add(new AnimationController<>(this, "attacking", TRANSITION_TICKS, this::attackingPredicate));
        }
    }

    protected PlayState movementPredicate(AnimationState<?> state) {
        AnimationSet set = animations();
        if (set.fly() != null && !this.onGround()) {
            return state.setAndContinue(set.fly());
        }
        boolean moving = state.isMoving()
                || !(state.getLimbSwingAmount() > -RESTING_LIMB_SWING && state.getLimbSwingAmount() < RESTING_LIMB_SWING);
        if (moving && set.walk() != null) {
            return state.setAndContinue(set.walk());
        }
        if (set.swim() != null && this.isInWaterOrBubble()) {
            return state.setAndContinue(set.swim());
        }
        return state.setAndContinue(set.idle());
    }

    protected PlayState attackingPredicate(AnimationState<?> state) {
        RawAnimation attack = animations().attack();
        if (attack == null) {
            return PlayState.CONTINUE;
        }

        if (getAttackAnim(state.getPartialTick()) > 0.0F && !this.swinging) {
            this.swinging = true;
            this.lastSwing = this.level().getGameTime();
        }
        if (this.swinging && this.lastSwing + ATTACK_ANIMATION_TICKS <= this.level().getGameTime()) {
            this.swinging = false;
        }

        boolean attacking = this.swinging || this.isAttackingAnimationRequested();
        if (attacking && state.getController().getAnimationState() == AnimationController.State.STOPPED) {
            state.getController().forceAnimationReset();
            return state.setAndContinue(attack);
        }
        return PlayState.CONTINUE;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        this.updateSwingTime();
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.geoCache;
    }
}
