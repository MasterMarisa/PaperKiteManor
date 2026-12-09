package com.kazi_cat.papercraft_magic_decoration.network;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.network.message.OffersSyncS2CMessage;
import com.kazi_cat.papercraft_magic_decoration.network.message.SmeltableBlockDataSyncS2CMessage;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import java.util.Optional;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.registration.NetworkRegistry;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class NetworkHandler {

    public static void registerPackets() {
    }

    public static void init() {
        registerPackets();
    }

    public static void register() {
        registerPackets();
    }

    public static <T extends CustomPacketPayload> void sendToPlayer(ServerPlayer player, T msg) {
        if (NetworkRegistry.hasChannel(player.connection, msg.type().id())) {
            PacketDistributor.sendToPlayer(player, msg);
        }
    }

    public static <T extends CustomPacketPayload> void sendToPlayer(T msg, ServerPlayer player) {
        sendToPlayer(player, msg);
    }

    public static <T extends CustomPacketPayload> void sendToAllClients(T msg) {
        PacketDistributor.sendToAllPlayers(msg);
    }

    public static <T extends CustomPacketPayload> void sendToClientPlayer(T message, Player player) {
        PacketDistributor.sendToPlayer((ServerPlayer) player, message);
    }

    public static <T extends CustomPacketPayload> void sendToTrackingEntity(T message, Entity centerEntity) {
        PacketDistributor.sendToPlayersTrackingEntity(centerEntity, message);
    }

    public static <T extends CustomPacketPayload> void sendToServer(T message) {
        PacketDistributor.sendToServer(message);
    }

}
