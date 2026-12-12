package com.kazi_cat.papercraft_magic_decoration.init;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.entity.AirFlowCarpEntity;
import com.kazi_cat.papercraft_magic_decoration.entity.AoaoEntity;
import com.kazi_cat.papercraft_magic_decoration.entity.BlackCatLobbyBoyEntity;
import com.kazi_cat.papercraft_magic_decoration.entity.PaperTigerEntity;
import com.kazi_cat.papercraft_magic_decoration.entity.WhiteRabbitMaidEntity;
import com.kazi_cat.papercraft_magic_decoration.entity.projectile.FlyingChickenEntity;
import com.kazi_cat.papercraft_magic_decoration.entity.projectile.ThrownFireWhiskeyEntity;
import com.kazi_cat.papercraft_magic_decoration.entity.projectile.ThrownVodkaEntity;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.fml.common.EventBusSubscriber;
@EventBusSubscriber(modid = PaperKiteManor.MOD_ID)
public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, PaperKiteManor.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<AoaoEntity>> AOAO =
            ENTITY_TYPES.register("aoao", () -> AoaoEntity.TYPE);
    public static final DeferredHolder<EntityType<?>, EntityType<WhiteRabbitMaidEntity>> WHITE_RABBIT_MAID =
            ENTITY_TYPES.register("white_rabbit_maid", () -> WhiteRabbitMaidEntity.TYPE);
    public static final DeferredHolder<EntityType<?>, EntityType<BlackCatLobbyBoyEntity>> BLACK_CAT_LOBBY_BOY =
            ENTITY_TYPES.register("black_cat_lobby_boy", () -> BlackCatLobbyBoyEntity.TYPE);
    public static final DeferredHolder<EntityType<?>, EntityType<AirFlowCarpEntity>> AIR_FLOW_CARP =
            ENTITY_TYPES.register("air_flow_carp", () -> AirFlowCarpEntity.TYPE);
    public static final DeferredHolder<EntityType<?>, EntityType<PaperTigerEntity>> PAPER_TIGER =
            ENTITY_TYPES.register("paper_tiger", () -> PaperTigerEntity.TYPE);

    public static final DeferredHolder<EntityType<?>, EntityType<FlyingChickenEntity>> FLYING_CHICKEN =
            ENTITY_TYPES.register("flying_chicken_projectile", () -> FlyingChickenEntity.TYPE);
    public static final DeferredHolder<EntityType<?>, EntityType<ThrownVodkaEntity>> THROWN_VODKA =
            ENTITY_TYPES.register("thrown_vodka", () -> ThrownVodkaEntity.TYPE);
    public static final DeferredHolder<EntityType<?>, EntityType<ThrownFireWhiskeyEntity>> THROWN_FIRE_WHISKEY =
            ENTITY_TYPES.register("thrown_fire_whiskey", () -> ThrownFireWhiskeyEntity.TYPE);

    @SubscribeEvent
    static void addEntityAttributeEvent(EntityAttributeCreationEvent event) {
        event.put(AoaoEntity.TYPE, AoaoEntity.createAttributes().build());
        event.put(WhiteRabbitMaidEntity.TYPE, WhiteRabbitMaidEntity.createAttributes().build());
        event.put(BlackCatLobbyBoyEntity.TYPE, BlackCatLobbyBoyEntity.createAttributes().build());
        event.put(AirFlowCarpEntity.TYPE, AirFlowCarpEntity.createAttributes().build());
        event.put(PaperTigerEntity.TYPE, PaperTigerEntity.createAttributes().build());
    }
}
