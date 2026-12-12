package com.kazi_cat.papercraft_magic_decoration.entity.base;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;

public final class EntityTypes {
    private static final int MOB_TRACKING_RANGE = 64;
    private static final int MOB_UPDATE_INTERVAL = 3;

    private static final int PROJECTILE_TRACKING_RANGE = 64;
    private static final int PROJECTILE_UPDATE_INTERVAL = 1;
    private static final float PROJECTILE_SIZE = 0.5F;

    private EntityTypes() {}

    public static <T extends Mob> EntityType.Builder<T> mob(EntityType.EntityFactory<T> factory) {
        return EntityType.Builder.of(factory, MobCategory.CREATURE)
                .setShouldReceiveVelocityUpdates(true)
                .setTrackingRange(MOB_TRACKING_RANGE)
                .setUpdateInterval(MOB_UPDATE_INTERVAL);
    }

    public static <T extends Entity> EntityType.Builder<T> projectile(EntityType.EntityFactory<T> factory) {
        return EntityType.Builder.of(factory, MobCategory.MISC)
                .setShouldReceiveVelocityUpdates(true)
                .setTrackingRange(PROJECTILE_TRACKING_RANGE)
                .setUpdateInterval(PROJECTILE_UPDATE_INTERVAL)
                .sized(PROJECTILE_SIZE, PROJECTILE_SIZE);
    }
}
