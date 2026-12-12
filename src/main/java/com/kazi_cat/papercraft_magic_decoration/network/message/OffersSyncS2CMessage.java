package com.kazi_cat.papercraft_magic_decoration.network.message;

import com.kazi_cat.papercraft_magic_decoration.entity.BlackCatLobbyBoyEntity;
import com.kazi_cat.papercraft_magic_decoration.entity.trade.Offer;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import java.util.ArrayList;
import java.util.List;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.RegistryFriendlyByteBuf;



public record OffersSyncS2CMessage(int entityId, List<Offer> offers) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<OffersSyncS2CMessage> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath("papercraft_magic_decoration", "offers_sync_s2cmessage"));

    public static final StreamCodec<RegistryFriendlyByteBuf, OffersSyncS2CMessage> STREAM_CODEC =
            StreamCodec.of((buf, message) -> OffersSyncS2CMessage.encode(message, buf), OffersSyncS2CMessage::decode);

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void encode(OffersSyncS2CMessage message, RegistryFriendlyByteBuf buf) {
        buf.writeVarInt(message.entityId());
        buf.writeVarInt(message.offers().size());
        for (Offer offer : message.offers()) {
            offer.write(buf);
        }
    }

    public static OffersSyncS2CMessage decode(RegistryFriendlyByteBuf buf) {
        int entityId = buf.readVarInt();
        int size = buf.readVarInt();
        List<Offer> offers = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            offers.add(Offer.read(buf));
        }
        return new OffersSyncS2CMessage(entityId, offers);
    }

    public static void handle(OffersSyncS2CMessage message, IPayloadContext context) {
        if (context.flow().getReceptionSide().isClient()) {
            context.enqueueWork(() -> apply(message));
        }
    }

    @OnlyIn(Dist.CLIENT)
    private static void apply(OffersSyncS2CMessage message) {
        Level level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        if (level.getEntity(message.entityId()) instanceof BlackCatLobbyBoyEntity blackCat) {
            blackCat.setOffers(message.offers());
        }
    }
}