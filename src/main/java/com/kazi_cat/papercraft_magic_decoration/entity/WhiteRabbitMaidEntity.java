package com.kazi_cat.papercraft_magic_decoration.entity;

import com.kazi_cat.papercraft_magic_decoration.entity.base.AbstractRangedTameableGeoMob;
import com.kazi_cat.papercraft_magic_decoration.entity.base.AnimationSet;
import com.kazi_cat.papercraft_magic_decoration.entity.base.EntityTypes;
import com.kazi_cat.papercraft_magic_decoration.entity.projectile.ThrownVodkaEntity;
import com.kazi_cat.papercraft_magic_decoration.inventory.container.BunnySuitcaseContainer;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.wrapper.CombinedInvWrapper;
import net.minecraftforge.items.wrapper.EntityArmorInvWrapper;
import net.minecraftforge.items.wrapper.EntityHandsInvWrapper;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.Nullable;

public class WhiteRabbitMaidEntity extends AbstractRangedTameableGeoMob implements MenuProvider {
    public static final EntityType<WhiteRabbitMaidEntity> TYPE = EntityTypes.mob(WhiteRabbitMaidEntity::new)
            .fireImmune()
            .sized(0.6f, 1.2f)
            .build("white_rabbit_maid");

    private static final AnimationSet ANIMATIONS = AnimationSet
            .of("animation.white_rabbit_maid.idle",
                    "animation.white_rabbit_maid.walking",
                    "animation.white_rabbit_maid.swim")
            .withAttack("animation.white_rabbit_maid.attack")
            .withSit("animation.white_rabbit_maid.sitting", "animation.white_rabbit_maid.sitting_idle");

    private static final float ATTACK_RADIUS = 16.0F;

    private static final int SUITCASE_SLOTS = 21;

    private final ItemStackHandler inventory = new ItemStackHandler(SUITCASE_SLOTS) {
        @Override
        protected void onContentsChanged(int slot) {
            super.onContentsChanged(slot);
            setPersistenceRequired();
        }
    };
    private final CombinedInvWrapper wrapper =
            new CombinedInvWrapper(inventory, new EntityHandsInvWrapper(this), new EntityArmorInvWrapper(this));

    public WhiteRabbitMaidEntity(EntityType<WhiteRabbitMaidEntity> type, Level world) {
        super(type, world);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.ARMOR, 0)
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.FOLLOW_RANGE, 16)
                .add(Attributes.ATTACK_DAMAGE, 0)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.ATTACK_KNOCKBACK, 0.5);
    }

    @Override
    protected AnimationSet animations() {
        return ANIMATIONS;
    }

    @Override
    protected float attackRadius() {
        return ATTACK_RADIUS;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(Items.COOKIE);
    }

    @Override
    protected InteractionResult onNonFoodInteraction(Player player, InteractionHand hand, ItemStack stack) {
        if (!this.isOwnedBy(player)) {
            return InteractionResult.PASS;
        }
        if (!player.level().isClientSide() && player instanceof ServerPlayer serverPlayer) {
            NetworkHooks.openScreen(serverPlayer, this, buf -> buf.writeVarInt(this.getId()));
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public void performRangedAttack(LivingEntity target, float power) {
        ThrownVodkaEntity.shootTowards(this, target);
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
    public <T> LazyOptional<T> getCapability(Capability<T> capability, @Nullable Direction side) {
        if (this.isAlive() && capability == ForgeCapabilities.ITEM_HANDLER) {
            return LazyOptional.of(() -> this.wrapper).cast();
        }
        return super.getCapability(capability, side);
    }

    @Override
    protected void dropEquipment() {
        super.dropEquipment();
        for (int i = 0; i < this.inventory.getSlots(); ++i) {
            ItemStack stack = this.inventory.getStackInSlot(i);
            if (!stack.isEmpty() && !EnchantmentHelper.hasVanishingCurse(stack)) {
                this.spawnAtLocation(stack);
            }
        }
    }

    @Override
    public SoundEvent getAmbientSound() {
        return SoundEvents.RABBIT_AMBIENT;
    }

    @Override
    public SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.RABBIT_HURT;
    }

    @Override
    public SoundEvent getDeathSound() {
        return SoundEvents.RABBIT_DEATH;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.put("inventory", this.inventory.serializeNBT());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("inventory")) {
            this.inventory.deserializeNBT(tag.getCompound("inventory"));
        }
    }

    @Override
    public Component getDisplayName() {
        return Component.empty();
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int id, Inventory playerInv, Player player) {
        return new BunnySuitcaseContainer(id, playerInv, this);
    }

    public ItemStackHandler getInventory() {
        return this.inventory;
    }
}
