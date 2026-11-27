package com.kazi_cat.papercraft_magic_decoration.entity.projectile;

import com.kazi_cat.papercraft_magic_decoration.entity.base.EntityTypes;
import com.kazi_cat.papercraft_magic_decoration.init.ModBlocks;
import com.kazi_cat.papercraft_magic_decoration.init.ModEntities;
import com.kazi_cat.papercraft_magic_decoration.init.ModItems;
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
public class ThrownFireWhiskeyEntity extends TeamedThrownProjectile {
    public static final EntityType<ThrownFireWhiskeyEntity> TYPE = EntityTypes.<ThrownFireWhiskeyEntity>projectile(ThrownFireWhiskeyEntity::new)
            .build("thrown_fire_whiskey");

    private static final int FIRE_SECONDS = 10;

    public ThrownFireWhiskeyEntity(EntityType<? extends ThrownFireWhiskeyEntity> type, Level level) {
        super(type, level);
    }

    public ThrownFireWhiskeyEntity(EntityType<? extends ThrownFireWhiskeyEntity> type, double x, double y, double z, Level level) {
        super(type, x, y, z, level);
    }

    public ThrownFireWhiskeyEntity(EntityType<? extends ThrownFireWhiskeyEntity> type, LivingEntity owner, Level level) {
        super(type, owner, level);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public ItemStack getItem() {
        return ModItems.FIRE_WHISKEY.get().getDefaultInstance();
    }

    @Override
    protected ItemStack getPickupItem() {
        return ModItems.FIRE_WHISKEY.get().getDefaultInstance();
    }

    @Override
    protected void onHitEnemy(EntityHitResult hitResult) {
        Entity target = hitResult.getEntity();
        this.playShatter(target, ModBlocks.FIRE_WHISKEY.get());
        target.setSecondsOnFire(FIRE_SECONDS);
    }

    public static ThrownFireWhiskeyEntity shootTowards(LivingEntity source, LivingEntity target) {
        ThrownFireWhiskeyEntity projectile = new ThrownFireWhiskeyEntity(ModEntities.THROWN_FIRE_WHISKEY.get(), source, source.level());
        shootTowards(projectile, source, target);
        return projectile;
    }
}
