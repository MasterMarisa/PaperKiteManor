package com.kazi_cat.papercraft_magic_decoration.entity.base;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.EventHooks;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public abstract class AbstractTameableGeoMob extends TamableAnimal implements GeoEntity {
    protected static final int TRANSITION_TICKS = 4;

    private static final float RESTING_LIMB_SWING = 0.15F;

    private static final long ATTACK_ANIMATION_TICKS = 7L;

    protected static final float FEED_HEAL_AMOUNT = 8.0F;

    private static final int TAME_CHANCE_DENOMINATOR = 3;

    private static final byte EVENT_TAMED = 7;
    private static final byte EVENT_TAME_FAILED = 6;

    public static final EntityDataAccessor<Long> SIT_SINCE =
            SynchedEntityData.defineId(AbstractTameableGeoMob.class, EntityDataSerializers.LONG);

    private static final long SIT_TRANSITION_WINDOW = 60L;

    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    private boolean swinging;
    private long lastSwing;

    private boolean sitTransitionArmed;

    private boolean snapIntoPose;

    protected AbstractTameableGeoMob(EntityType<? extends AbstractTameableGeoMob> type, Level level) {
        super(type, level);
    }

    protected abstract AnimationSet animations();

    protected boolean isAttackingAnimationRequested() {
        return false;
    }

    protected InteractionResult onNonFoodInteraction(Player player, InteractionHand hand, ItemStack stack) {
        return InteractionResult.PASS;
    }

    @Override
    public void setOrderedToSit(boolean orderedToSit) {
        super.setOrderedToSit(orderedToSit);
        if (!this.level().isClientSide()) {
            this.entityData.set(SIT_SINCE, orderedToSit ? this.level().getGameTime() : -1L);
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SIT_SINCE, -1L);
    }

    private boolean shouldPlaySitTransition() {
        if (this.sitTransitionArmed) {
            return true;
        }
        long since = this.entityData.get(SIT_SINCE);
        if (since >= 0L && this.level().getGameTime() - since <= SIT_TRANSITION_WINDOW) {
            this.sitTransitionArmed = true;
        }
        return this.sitTransitionArmed;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new SitWhenOrderedToGoal(this));
    }

    private InteractionResult toggleSitting(Player player, InteractionHand hand, ItemStack stack) {
        if (hand != InteractionHand.MAIN_HAND || !stack.isEmpty() || !player.isShiftKeyDown()
                || !this.isTame() || !this.isOwnedBy(player)) {
            return InteractionResult.PASS;
        }
        if (!this.level().isClientSide()) {
            this.setOrderedToSit(!this.isOrderedToSit());
        }
        return InteractionResult.sidedSuccess(this.level().isClientSide());
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        InteractionResult sitting = this.toggleSitting(player, hand, stack);
        if (sitting.consumesAction()) {
            return sitting;
        }

        if (!this.isFood(stack)) {
            return this.onNonFoodInteraction(player, hand, stack);
        }

        if (!this.isTame()) {
            if (this.level().isClientSide()) {
                return InteractionResult.SUCCESS;
            }
            this.usePlayerItem(player, hand, stack);
            if (this.random.nextInt(TAME_CHANCE_DENOMINATOR) == 0 && !EventHooks.onAnimalTame(this, player)) {
                this.tame(player);
                this.level().broadcastEntityEvent(this, EVENT_TAMED);
                this.setPersistenceRequired();
            } else {
                this.level().broadcastEntityEvent(this, EVENT_TAME_FAILED);
            }
            return InteractionResult.SUCCESS;
        }

        if (this.isOwnedBy(player) && this.getHealth() < this.getMaxHealth()) {
            if (this.level().isClientSide()) {
                return InteractionResult.SUCCESS;
            }
            this.usePlayerItem(player, hand, stack);
            this.heal(FEED_HEAL_AMOUNT);
            EntityParticles.hearts(this);
            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return null;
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
        AnimationController<?> controller = state.getController();

        if (this.isInSittingPose()) {
            RawAnimation target = null;
            if (set.sitDown() != null && this.shouldPlaySitTransition()) {
                target = set.sitDown();
            } else if (set.sit() != null) {
                target = set.sit();
                if (!state.isCurrentAnimation(target)) {
                    this.snapIntoPose = true;
                }
            }

            if (target != null) {
                controller.transitionLength(this.snapIntoPose ? 0 : TRANSITION_TICKS);
                this.snapIntoPose = false;
                return state.setAndContinue(target);
            }
        } else {
            this.sitTransitionArmed = false;
            controller.transitionLength(TRANSITION_TICKS);
        }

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
