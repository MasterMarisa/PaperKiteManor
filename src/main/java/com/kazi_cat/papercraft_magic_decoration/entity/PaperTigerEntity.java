package com.kazi_cat.papercraft_magic_decoration.entity;

import com.kazi_cat.papercraft_magic_decoration.entity.base.AbstractGeoMob;
import com.kazi_cat.papercraft_magic_decoration.entity.base.AnimationSet;
import com.kazi_cat.papercraft_magic_decoration.entity.base.EntityParticles;
import com.kazi_cat.papercraft_magic_decoration.entity.base.EntityTypes;
import com.kazi_cat.papercraft_magic_decoration.init.ModItems;
import com.kazi_cat.papercraft_magic_decoration.init.ModSounds;
import com.kazi_cat.papercraft_magic_decoration.init.tag.TagMod;
import com.kazi_cat.papercraft_magic_decoration.utils.ItemUtils;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreathAirGoal;
import net.minecraft.world.entity.ai.goal.ClimbOnTopOfPowderSnowGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class PaperTigerEntity extends AbstractGeoMob {
    public static final EntityType<PaperTigerEntity> TYPE = EntityTypes.mob(PaperTigerEntity::new)
            .sized(2f, 2.4f)
            .build("paper_tiger");

    private static final AnimationSet ANIMATIONS = AnimationSet.of("idle", "walking", "swim");

    private static final float PAPER_HEAL_AMOUNT = 8.0F;
    private static final double PUSH_DAMAGE_MIN_SPEED = 0.1D;
    private static final double PUSH_DAMAGE_FACTOR = 50.0D;
    private static final double PUSH_KNOCKBACK = 2.0D;
    private static final float RIDDEN_MAX_UP_STEP = 1.0F;
    private static final float IDLE_MAX_UP_STEP = 0.5F;
    private static final float EYE_HEIGHT = 1.2F;

    private double lastX = Double.NaN;
    private double lastZ;

    @SuppressWarnings("this-escape")
    public PaperTigerEntity(EntityType<PaperTigerEntity> type, Level world) {
        super(type, world);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.MAX_HEALTH, 40)
                .add(Attributes.ARMOR, 2)
                .add(Attributes.ATTACK_DAMAGE, 0)
                .add(Attributes.ATTACK_KNOCKBACK, 0)
                .add(Attributes.FOLLOW_RANGE, 16);
    }

    @Override
    protected AnimationSet animations() {
        return ANIMATIONS;
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (stack.isEmpty() && hand == InteractionHand.MAIN_HAND && this.getPassengers().isEmpty()) {
            player.startRiding(this);
            return InteractionResult.SUCCESS;
        }

        if (stack.is(TagMod.MAGIC_PAPER) && this.getHealth() < this.getMaxHealth()) {
            stack.shrink(1);
            player.swing(hand);
            this.heal(PAPER_HEAL_AMOUNT);
            EntityParticles.hearts(this);
            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }

    @Override
    protected void doPush(Entity entity) {
        super.doPush(entity);
        if (this.level().isClientSide() || entity.getType().getCategory() != MobCategory.MONSTER) {
            return;
        }
        double speed = this.getDisplacement();
        if (speed < PUSH_DAMAGE_MIN_SPEED) {
            return;
        }
        if (entity.hurt(this.damageSources().mobAttack(this), (float) (speed * PUSH_DAMAGE_FACTOR))) {
            Vec3 knockback = entity.position().subtract(this.position()).normalize().multiply(PUSH_KNOCKBACK, PUSH_KNOCKBACK, PUSH_KNOCKBACK);
            entity.addDeltaMovement(knockback);
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        this.lastX = this.getX();
        this.lastZ = this.getZ();
    }

    private double getDisplacement() {
        if (Double.isNaN(this.lastX)) {
            return 0.0D;
        }
        double dx = this.getX() - this.lastX;
        double dz = this.getZ() - this.lastZ;
        return Math.sqrt(dx * dx + dz * dz);
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return this.getFirstPassenger() instanceof Player player ? player : null;
    }

    @Override
    protected Vec3 getRiddenInput(Player rider, Vec3 travelVector) {
        return new Vec3(rider.xxa, 0.0D, rider.zza);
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
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypes.FALL)) {
            return false;
        }
        return super.hurt(source, amount);
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        ItemUtils.spawnItemEntity(level(), position(), ModItems.PAPER_FOLD_TIGER.get().getDefaultInstance());
    }

@Override
public EntityDimensions getDefaultDimensions(Pose pose) {
		return super.getDefaultDimensions(pose).withEyeHeight(EYE_HEIGHT);
	}

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(2, new FloatGoal(this));
        this.goalSelector.addGoal(3, new ClimbOnTopOfPowderSnowGoal(this, this.level()));
        this.goalSelector.addGoal(4, new BreathAirGoal(this));
        this.goalSelector.addGoal(5, new RandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    @Override
    public SoundEvent getAmbientSound() {
        return ModSounds.PAPER_TIGER_IDLE.get();
    }

    @Override
    public SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.GENERIC_HURT;
    }

    @Override
    public SoundEvent getDeathSound() {
        return ModSounds.PAPER_TIGER_DEATH.get();
    }
}
