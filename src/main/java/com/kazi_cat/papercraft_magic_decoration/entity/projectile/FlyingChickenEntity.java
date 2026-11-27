package com.kazi_cat.papercraft_magic_decoration.entity.projectile;

import com.kazi_cat.papercraft_magic_decoration.entity.base.EntityTypes;
import com.kazi_cat.papercraft_magic_decoration.init.ModEntities;
import com.kazi_cat.papercraft_magic_decoration.init.ModItems;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value = Dist.CLIENT, _interface = ItemSupplier.class)
public class FlyingChickenEntity extends TeamedThrownProjectile {
    public static final EntityType<FlyingChickenEntity> TYPE = EntityTypes.<FlyingChickenEntity>projectile(FlyingChickenEntity::new)
            .build("flying_chicken_projectile");

    private static final int SLOW_TICKS = 100;
    private static final int SLOW_AMPLIFIER = 2;

    public FlyingChickenEntity(EntityType<? extends FlyingChickenEntity> type, Level level) {
        super(type, level);
    }

    public FlyingChickenEntity(EntityType<? extends FlyingChickenEntity> type, double x, double y, double z, Level level) {
        super(type, x, y, z, level);
    }

    public FlyingChickenEntity(EntityType<? extends FlyingChickenEntity> type, LivingEntity owner, Level level) {
        super(type, owner, level);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public ItemStack getItem() {
        return ModItems.FRIED_CHICKEN_LEG.get().getDefaultInstance();
    }

    @Override
    protected ItemStack getPickupItem() {
        return ModItems.FRIED_CHICKEN_LEG.get().getDefaultInstance();
    }

    @Override
    protected void onHitEnemy(EntityHitResult hitResult) {
        Entity target = hitResult.getEntity();
        this.playSound(SoundEvents.SNOW_HIT, 1.0F,
                (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
        if (target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, SLOW_TICKS, SLOW_AMPLIFIER));
        }
    }

    public static FlyingChickenEntity shootTowards(LivingEntity source, LivingEntity target) {
        FlyingChickenEntity projectile = new FlyingChickenEntity(ModEntities.FLYING_CHICKEN.get(), source, source.level());
        shootTowards(projectile, source, target);
        return projectile;
    }
}
