package com.kazi_cat.papercraft_magic_decoration.entity.base;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;

public final class EntityParticles {
    private static final int FEED_HEART_COUNT = 5;
    private static final double FEED_HEART_SPREAD = 0.2D;
    private static final double FEED_HEART_SPEED = 0.01D;

    private EntityParticles() {}

    public static void hearts(Entity entity) {
        if (!(entity.level() instanceof ServerLevel level)) {
            return;
        }
        level.sendParticles(
                ParticleTypes.HEART,
                entity.getX(), entity.getY() + entity.getBbHeight(), entity.getZ(),
                FEED_HEART_COUNT,
                FEED_HEART_SPREAD, FEED_HEART_SPREAD, FEED_HEART_SPREAD,
                FEED_HEART_SPEED);
    }
}
