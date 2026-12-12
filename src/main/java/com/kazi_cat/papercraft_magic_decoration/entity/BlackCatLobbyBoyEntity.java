package com.kazi_cat.papercraft_magic_decoration.entity;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.datamap.data.LobbyBoyTradeTable;
import com.kazi_cat.papercraft_magic_decoration.datamap.resources.LobbyBoyTradeTableReloadListener;
import com.kazi_cat.papercraft_magic_decoration.entity.base.AbstractRangedTameableGeoMob;
import com.kazi_cat.papercraft_magic_decoration.entity.base.AnimationSet;
import com.kazi_cat.papercraft_magic_decoration.entity.base.EntityTypes;
import com.kazi_cat.papercraft_magic_decoration.entity.projectile.ThrownFireWhiskeyEntity;
import com.kazi_cat.papercraft_magic_decoration.entity.trade.Offer;
import com.kazi_cat.papercraft_magic_decoration.inventory.container.LobbyBoyBackpackContainer;
import com.kazi_cat.papercraft_magic_decoration.network.NetworkHandler;
import com.kazi_cat.papercraft_magic_decoration.network.message.OffersSyncS2CMessage;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.damagesource.DamageSource;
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
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class BlackCatLobbyBoyEntity extends AbstractRangedTameableGeoMob implements MenuProvider {
    public static final EntityType<BlackCatLobbyBoyEntity> TYPE = EntityTypes.mob(BlackCatLobbyBoyEntity::new)
            .fireImmune()
            .sized(0.6f, 1.2f)
            .build("black_cat_lobby_boy");

    public static final EntityDataAccessor<Long> LAST_RESTOCK_DAY =
            SynchedEntityData.defineId(BlackCatLobbyBoyEntity.class, EntityDataSerializers.LONG);

    private static final AnimationSet ANIMATIONS = AnimationSet
            .of("animation.black_cat_lobby_boy.idle",
                    "animation.black_cat_lobby_boy.walking",
                    "animation.black_cat_lobby_boy.swim")
            .withAttack("animation.black_cat_lobby_boy.attack")
            .withSit("animation.black_cat_lobby_boy.sitting", "animation.black_cat_lobby_boy.sitting_idle");

    private static final long TICKS_PER_DAY = 24000L;

    private static final String TAG_OFFERS = "Offers";
    private static final String TAG_LAST_RESTOCK_DAY = "LastRestockDay";

    private final List<Offer> offers = new ArrayList<>(LobbyBoyTradeTable.MAX_SLOTS);

    private boolean warnedEmptyTable;

    public BlackCatLobbyBoyEntity(EntityType<BlackCatLobbyBoyEntity> type, Level world) {
        super(type, world);
        for (int i = 0; i < LobbyBoyTradeTable.MAX_SLOTS; i++) {
            this.offers.add(Offer.EMPTY);
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.MAX_HEALTH, 40)
                .add(Attributes.ARMOR, 6)
                .add(Attributes.ATTACK_DAMAGE, 0)
                .add(Attributes.FOLLOW_RANGE, 16)
                .add(Attributes.ATTACK_KNOCKBACK, 0.5);
    }

    @Override
    protected AnimationSet animations() {
        return ANIMATIONS;
    }

    public List<Offer> getOffers() {
        return this.offers;
    }

    public Offer getOffer(int index) {
        return index >= 0 && index < this.offers.size() ? this.offers.get(index) : Offer.EMPTY;
    }

    public void consumeOffer(int index) {
        Offer offer = this.getOffer(index);
        if (offer.isEmpty()) {
            return;
        }
        this.offers.set(index, offer.soldOne());
        this.setPersistenceRequired();
        this.broadcastOffers();
    }

    public void setOffers(List<Offer> incoming) {
        for (int i = 0; i < this.offers.size(); i++) {
            this.offers.set(i, i < incoming.size() ? incoming.get(i) : Offer.EMPTY);
        }
    }

    private void broadcastOffers() {
        if (!(this.level() instanceof ServerLevel level)) {
            return;
        }
        for (ServerPlayer player : level.players()) {
            if (player.containerMenu instanceof LobbyBoyBackpackContainer menu && menu.entity == this) {
                NetworkHandler.sendToClientPlayer(new OffersSyncS2CMessage(this.getId(), this.offers), player);
            }
        }
    }

    @Override
    public void baseTick() {
        super.baseTick();
        if (!this.level().isClientSide()) {
            this.tryRestock();
        }
    }

    private void tryRestock() {
        long today = this.level().getGameTime() / TICKS_PER_DAY;
        if (today <= this.entityData.get(LAST_RESTOCK_DAY)) {
            return;
        }

        LobbyBoyTradeTable table = LobbyBoyTradeTableReloadListener.get();
        if (table.slots().isEmpty()) {
            if (!this.warnedEmptyTable) {
                this.warnedEmptyTable = true;
                PaperKiteManor.LOGGER.warn("Lobby boy trade table is empty; {} has nothing to sell", this.getName().getString());
            }
            return;
        }

        RandomSource random = this.level().random;
        for (int i = 0; i < this.offers.size(); i++) {
            LobbyBoyTradeTable.Entry entry = table.roll(i, random);
            this.offers.set(i, entry == null
                    ? Offer.EMPTY
                    : new Offer(new ItemStack(entry.item(), entry.count()), entry.price(), entry.limit()));
        }

        this.entityData.set(LAST_RESTOCK_DAY, today);
        this.setPersistenceRequired();
        this.broadcastOffers();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        ListTag list = new ListTag();
        for (Offer offer : this.offers) {
            list.add(offer.save(this.registryAccess()));
        }
        tag.put(TAG_OFFERS, list);
        tag.putLong(TAG_LAST_RESTOCK_DAY, this.entityData.get(LAST_RESTOCK_DAY));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains(TAG_OFFERS, Tag.TAG_LIST)) {
            ListTag list = tag.getList(TAG_OFFERS, Tag.TAG_COMPOUND);
            for (int i = 0; i < this.offers.size(); i++) {
                this.offers.set(i, i < list.size() ? Offer.load(list.getCompound(i), this.registryAccess()) : Offer.EMPTY);
            }
        }
        if (tag.contains(TAG_LAST_RESTOCK_DAY)) {
            this.entityData.set(LAST_RESTOCK_DAY, tag.getLong(TAG_LAST_RESTOCK_DAY));
        }
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(Items.COOKED_BEEF);
    }

    @Override
    protected InteractionResult onNonFoodInteraction(Player player, InteractionHand hand, ItemStack stack) {
        if (!player.level().isClientSide() && player instanceof ServerPlayer serverPlayer) {
            NetworkHandler.sendToClientPlayer(new OffersSyncS2CMessage(this.getId(), this.offers), player);
            (serverPlayer).openMenu(this, buf -> buf.writeVarInt(this.getId()));
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public void performRangedAttack(LivingEntity target, float power) {
        ThrownFireWhiskeyEntity.shootTowards(this, target);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(LAST_RESTOCK_DAY, -1L);
    }

    @Override
    public Component getDisplayName() {
        return Component.empty();
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int id, Inventory playerInv, Player player) {
        return new LobbyBoyBackpackContainer(id, playerInv, this);
    }

    @Override
    public SoundEvent getAmbientSound() {
        return SoundEvents.CAT_PURR;
    }

    @Override
    public SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.CAT_HURT;
    }

    @Override
    public SoundEvent getDeathSound() {
        return SoundEvents.CAT_DEATH;
    }
}
