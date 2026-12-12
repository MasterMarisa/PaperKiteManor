package com.kazi_cat.papercraft_magic_decoration.entity.projectile;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(value = Dist.CLIENT, _interface = ItemSupplier.class)
public abstract class TeamedThrownProjectile extends AbstractArrow implements ItemSupplier {
    private static final int FRIENDLY_REGEN_TICKS = 100;
    private static final int FRIENDLY_REGEN_AMPLIFIER = 3;

    private static final float SHOOT_VELOCITY = 2.0F;
    private static final float SHOOT_INACCURACY = 12.0F;
    private static final double BASE_DAMAGE = 5.0D;
    private static final int KNOCKBACK = 1;

    protected TeamedThrownProjectile(EntityType<? extends TeamedThrownProjectile> type, Level level) {
        super(type, level);
    }

    protected TeamedThrownProjectile(EntityType<? extends TeamedThrownProjectile> type, double x, double y, double z, Level level) {
        super(type, x, y, z, level, ItemStack.EMPTY, null);
        this.setPickupItemStack(this.getDefaultPickupItem());
    }

    protected TeamedThrownProjectile(EntityType<? extends TeamedThrownProjectile> type, LivingEntity owner, Level level) {
        super(type, owner, level, ItemStack.EMPTY, null);
        this.setPickupItemStack(this.getDefaultPickupItem());
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        this.discard();
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        Entity target = hitResult.getEntity();
        boolean friendly = (target instanceof TamableAnimal tamable && tamable.isTame())
                || (getOwner() instanceof TamableAnimal source && source.getOwner() == target);
        if (friendly) {
            this.onHitFriendly(hitResult);
        } else {
            super.onHitEntity(hitResult);
            this.onHitEnemy(hitResult);
        }
    }

    protected void onHitFriendly(EntityHitResult hitResult) {
        if (hitResult.getEntity() instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.REGENERATION, FRIENDLY_REGEN_TICKS, FRIENDLY_REGEN_AMPLIFIER));
        }
    }

    protected abstract void onHitEnemy(EntityHitResult hitResult);

    @Override
    protected void doPostHurtEffects(LivingEntity entity) {
        super.doPostHurtEffects(entity);
        entity.setArrowCount(entity.getArrowCount() - 1);
    }

    protected static void shootTowards(TeamedThrownProjectile projectile, LivingEntity source, LivingEntity target) {
        double dx = target.getX() - source.getX();
        double dy = target.getY() + target.getEyeHeight() - 1.1D;
        double dz = target.getZ() - source.getZ();
        projectile.shoot(dx, dy - projectile.getY() + Math.hypot(dx, dz) * 0.2F, dz, SHOOT_VELOCITY, SHOOT_INACCURACY);
        projectile.setSilent(true);
        projectile.setBaseDamage(BASE_DAMAGE);
        source.level().addFreshEntity(projectile);
        source.level().playSound(null, source.getX(), source.getY(), source.getZ(), SoundEvents.SPLASH_POTION_THROW, SoundSource.PLAYERS, 1.0F, 1.0F / (source.getRandom().nextFloat() * 0.5F + 1.0F));
    }

    protected void playShatter(Entity target, Block block) {
        target.level().levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, target.blockPosition(),
                Block.getId(block.defaultBlockState()));
        this.playSound(SoundEvents.SNOW_HIT, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
    }
}
