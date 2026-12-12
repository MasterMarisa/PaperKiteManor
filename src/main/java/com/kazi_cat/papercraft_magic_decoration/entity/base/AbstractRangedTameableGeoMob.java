package com.kazi_cat.papercraft_magic_decoration.entity.base;

import com.kazi_cat.papercraft_magic_decoration.entity.ai.AnimatedRangedAttackGoal;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.BreathAirGoal;
import net.minecraft.world.entity.ai.goal.ClimbOnTopOfPowderSnowGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.MoveBackToVillageGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.level.Level;

public abstract class AbstractRangedTameableGeoMob extends AbstractTameableGeoMob implements RangedAttackMob {
    public static final EntityDataAccessor<Long> LAST_SHOOT_TICK =
            SynchedEntityData.defineId(AbstractRangedTameableGeoMob.class, EntityDataSerializers.LONG);

    private static final int SHOOT_ANIMATION_WINDOW = 10;

    private static final int ATTACK_INTERVAL = 40;
    private static final double ATTACK_SPEED_MODIFIER = 1.25D;
    private static final float DEFAULT_ATTACK_RADIUS = 10.0F;

    protected AbstractRangedTameableGeoMob(EntityType<? extends AbstractRangedTameableGeoMob> type, Level level) {
        super(type, level);
    }

    protected float attackRadius() {
        return DEFAULT_ATTACK_RADIUS;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new FollowOwnerGoal(this, 1.2, 10.0F, 2.0F));
        this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
        this.goalSelector.addGoal(3, new PanicGoal(this, 1.2));
        this.goalSelector.addGoal(4, new FloatGoal(this));
        this.goalSelector.addGoal(5, new MoveBackToVillageGoal(this, 0.6, false));
        this.goalSelector.addGoal(6, new ClimbOnTopOfPowderSnowGoal(this, this.level()));
        this.goalSelector.addGoal(7, new BreathAirGoal(this));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(9, new WaterAvoidingRandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(1,
                new AnimatedRangedAttackGoal(this, this::setShooting, ATTACK_SPEED_MODIFIER, ATTACK_INTERVAL, this.attackRadius()));
    }

    protected void setShooting(boolean shooting) {
        if (shooting) {
            this.entityData.set(LAST_SHOOT_TICK, this.level().getGameTime());
        }
    }

    @Override
    protected boolean isAttackingAnimationRequested() {
        long lastShoot = this.entityData.get(LAST_SHOOT_TICK);
        return lastShoot >= 0L && this.level().getGameTime() - lastShoot < SHOOT_ANIMATION_WINDOW;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(LAST_SHOOT_TICK, -1L);
    }
}
