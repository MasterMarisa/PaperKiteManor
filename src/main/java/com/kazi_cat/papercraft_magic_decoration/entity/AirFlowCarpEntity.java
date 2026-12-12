package com.kazi_cat.papercraft_magic_decoration.entity;

import com.kazi_cat.papercraft_magic_decoration.entity.base.AbstractTameableGeoMob;
import com.kazi_cat.papercraft_magic_decoration.entity.base.AnimationSet;
import com.kazi_cat.papercraft_magic_decoration.entity.base.EntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.BreathAirGoal;
import net.minecraft.world.entity.ai.goal.FollowMobGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class AirFlowCarpEntity extends AbstractTameableGeoMob {
    public static final EntityType<AirFlowCarpEntity> TYPE = EntityTypes.mob(AirFlowCarpEntity::new)
            .sized(2f, 2.8f)
            .build("air_flow_carp");

    private static final AnimationSet ANIMATIONS = AnimationSet
            .of("animation.air_flow_carp.idle")
            .withFly("animation.air_flow_carp.flow");

    private static final float RIDDEN_ASCEND_FACTOR = 0.3F;
    private static final float RIDDEN_MAX_UP_STEP = 1.0F;
    private static final float IDLE_MAX_UP_STEP = 0.5F;
    private static final double WANDER_RANGE = 16.0D;
    private static final float EYE_HEIGHT = 1.8F;

    @SuppressWarnings("this-escape")
    public AirFlowCarpEntity(EntityType<AirFlowCarpEntity> type, Level world) {
        super(type, world);
        this.moveControl = new FlyingMoveControl(this, 10, true);
        this.setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.MAX_HEALTH, 40)
                .add(Attributes.ARMOR, 0)
                .add(Attributes.ATTACK_DAMAGE, 3)
                .add(Attributes.FOLLOW_RANGE, 16)
                .add(Attributes.FLYING_SPEED, 0.3);
    }

    @Override
    protected AnimationSet animations() {
        return ANIMATIONS;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(Items.MELON_SLICE);
    }

    @Override
    protected InteractionResult onNonFoodInteraction(Player player, InteractionHand hand, ItemStack stack) {
        if (hand == InteractionHand.MAIN_HAND && stack.isEmpty() && this.getPassengers().isEmpty()
                && this.isTame() && !this.isOrderedToSit()) {
            player.startRiding(this);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return this.isTame() && this.getFirstPassenger() instanceof Player player ? player : null;
    }

    @Override
    protected Vec3 getRiddenInput(Player rider, Vec3 travelVector) {
        float forward = rider.zza;
        float vertical = forward > 0.01F ? (float) (rider.getLookAngle().y * RIDDEN_ASCEND_FACTOR) : 0.0F;
        return new Vec3(rider.xxa, vertical, forward);
    }

    @Override
    protected float getRiddenSpeed(Player rider) {
        return (float) this.getAttributeValue(Attributes.MOVEMENT_SPEED);
    }

    @Override
    protected void tickRidden(Player rider, Vec3 travelVector) {
        super.tickRidden(rider, travelVector);
        this.setRot(rider.getYRot(), rider.getXRot() * 0.5F);
        this.yRotO = this.yBodyRot = this.yHeadRot = this.getYRot();
    }

    @Override
    public void travel(Vec3 travelVector) {
        super.travel(travelVector);
    }

    @Override
    public float maxUpStep() {
        return this.isVehicle() ? RIDDEN_MAX_UP_STEP : IDLE_MAX_UP_STEP;
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new FlyingPathNavigation(this, level);
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    protected void checkFallDamage(double y, boolean onGround, BlockState state, BlockPos pos) {
    }

@Override
public EntityDimensions getDefaultDimensions(Pose pose) {
		return super.getDefaultDimensions(pose).withEyeHeight(EYE_HEIGHT);
	}

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new FollowOwnerGoal(this, 1, 10.0F, 2.0F));
        this.goalSelector.addGoal(2, new TemptGoal(this, 1.2, Ingredient.of(Items.MELON_SLICE), false));
        this.goalSelector.addGoal(3, new FollowMobGoal(this, 1, 10.0F, 5.0F));
        this.goalSelector.addGoal(4, new BreathAirGoal(this));
        this.goalSelector.addGoal(5, new PanicGoal(this, 1.5));
        this.goalSelector.addGoal(6, new RandomStrollGoal(this, 0.8, 20) {
            @Override
            protected Vec3 getPosition() {
                RandomSource random = AirFlowCarpEntity.this.getRandom();
                double x = AirFlowCarpEntity.this.getX() + ((random.nextFloat() * 2 - 1) * WANDER_RANGE);
                double y = AirFlowCarpEntity.this.getY() + ((random.nextFloat() * 2 - 1) * WANDER_RANGE);
                double z = AirFlowCarpEntity.this.getZ() + ((random.nextFloat() * 2 - 1) * WANDER_RANGE);
                return new Vec3(x, y, z);
            }
        });
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    }

    @Override
    public SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.GENERIC_HURT;
    }

    @Override
    public SoundEvent getDeathSound() {
        return SoundEvents.GENERIC_DEATH;
    }
}
