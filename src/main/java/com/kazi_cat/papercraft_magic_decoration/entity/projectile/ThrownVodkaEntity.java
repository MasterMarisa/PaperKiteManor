package com.kazi_cat.papercraft_magic_decoration.entity.projectile;

import com.kazi_cat.papercraft_magic_decoration.entity.base.EntityTypes;
import com.kazi_cat.papercraft_magic_decoration.init.ModBlocks;
import com.kazi_cat.papercraft_magic_decoration.init.ModEntities;
import com.kazi_cat.papercraft_magic_decoration.init.ModItems;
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
public class ThrownVodkaEntity extends TeamedThrownProjectile {
    public static final EntityType<ThrownVodkaEntity> TYPE = EntityTypes.<ThrownVodkaEntity>projectile(ThrownVodkaEntity::new)
            .build("thrown_vodka");

    private static final int SLOW_TICKS = 100;
    private static final int SLOW_AMPLIFIER = 2;

    public ThrownVodkaEntity(EntityType<? extends ThrownVodkaEntity> type, Level level) {
        super(type, level);
    }

    public ThrownVodkaEntity(EntityType<? extends ThrownVodkaEntity> type, double x, double y, double z, Level level) {
        super(type, x, y, z, level);
    }

    public ThrownVodkaEntity(EntityType<? extends ThrownVodkaEntity> type, LivingEntity owner, Level level) {
        super(type, owner, level);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public ItemStack getItem() {
        return ModItems.VODKA.get().getDefaultInstance();
    }

    @Override
    protected ItemStack getPickupItem() {
        return ModItems.VODKA.get().getDefaultInstance();
    }

    @Override
    protected void onHitEnemy(EntityHitResult hitResult) {
        Entity target = hitResult.getEntity();
        this.playShatter(target, ModBlocks.VODKA.get());
        if (target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, SLOW_TICKS, SLOW_AMPLIFIER));
        }
    }

    public static ThrownVodkaEntity shootTowards(LivingEntity source, LivingEntity target) {
        ThrownVodkaEntity projectile = new ThrownVodkaEntity(ModEntities.THROWN_VODKA.get(), source, source.level());
        shootTowards(projectile, source, target);
        return projectile;
    }
}
