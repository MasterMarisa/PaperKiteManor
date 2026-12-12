package com.kazi_cat.papercraft_magic_decoration.entity;

import com.kazi_cat.papercraft_magic_decoration.entity.base.AbstractRangedTameableGeoMob;
import com.kazi_cat.papercraft_magic_decoration.entity.base.AnimationSet;
import com.kazi_cat.papercraft_magic_decoration.entity.base.EntityTypes;
import com.kazi_cat.papercraft_magic_decoration.entity.projectile.FlyingChickenEntity;
import com.kazi_cat.papercraft_magic_decoration.init.ModItems;
import com.kazi_cat.papercraft_magic_decoration.init.ModSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class AoaoEntity extends AbstractRangedTameableGeoMob {
    public static final EntityType<AoaoEntity> TYPE = EntityTypes.mob(AoaoEntity::new)
            .fireImmune()
            .sized(0.6f, 1.2f)
            .build("aoao");

    private static final AnimationSet ANIMATIONS = AnimationSet
            .of("animation.aoao.idle", "animation.aoao.walking", "animation.aoao.swim")
            .withAttack("animation.aoao.attack")
            .withSit("animation.aoao.sitting", "animation.aoao.sitting_idle");

    public AoaoEntity(EntityType<AoaoEntity> type, Level world) {
        super(type, world);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.ARMOR, 0)
                .add(Attributes.ATTACK_DAMAGE, 0)
                .add(Attributes.FOLLOW_RANGE, 16)
                .add(Attributes.ATTACK_KNOCKBACK, 0.5);
    }

    @Override
    protected AnimationSet animations() {
        return ANIMATIONS;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(ModItems.FRIED_CHICKEN_LEG.get());
    }

    @Override
    public void performRangedAttack(LivingEntity target, float power) {
        FlyingChickenEntity.shootTowards(this, target);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.getDirectEntity() instanceof Player && this.isTame()) {
            return false;
        }
        if (source.is(DamageTypes.FALL)) {
            return false;
        }
        return super.hurt(source, amount);
    }

    @Override
    public SoundEvent getAmbientSound() {
        return ModSounds.AOAO_IDLE.get();
    }

    @Override
    public SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.AOAO_HURT.get();
    }

    @Override
    public SoundEvent getDeathSound() {
        return ModSounds.AOAO_DEATH.get();
    }
}
