package com.kazi_cat.papercraft_magic_decoration.network.message;

import com.kazi_cat.papercraft_magic_decoration.entity.BlackCatLobbyBoyEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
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


public record OffersSyncS2CMessage(int entityId, List<BlackCatLobbyBoyEntity.Offer> offers) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<OffersSyncS2CMessage> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath("papercraft_magic_decoration", "offers_sync_s2cmessage"));

    public static final StreamCodec<FriendlyByteBuf, OffersSyncS2CMessage> STREAM_CODEC =
            StreamCodec.of((buf, message) -> OffersSyncS2CMessage.encode(message, buf), OffersSyncS2CMessage::decode);

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void encode(OffersSyncS2CMessage message, FriendlyByteBuf buf) {
        buf.writeVarInt(message.entityId());
        buf.writeVarInt(message.offers().size());
        message.offers().forEach(o -> buf.writeJsonWithCodec(CompoundTag.CODEC, o.serializeNBT(com.modporter.generated.papercraft_magic_decoration.compat.ModPorterRegistries.current())));
    }

    public static OffersSyncS2CMessage decode(FriendlyByteBuf buf) {
        int entityId = buf.readVarInt();
        List<BlackCatLobbyBoyEntity.Offer> offers = new ArrayList<>();
        int length = buf.readVarInt();
        for (int i = 0; i < length; i++) {
            offers.add(BlackCatLobbyBoyEntity.Offer.of(buf.readJsonWithCodec(CompoundTag.CODEC)));
        }
        return new OffersSyncS2CMessage(entityId, offers);
    }

    public static void handle(OffersSyncS2CMessage message, IPayloadContext context) {
        if (context.flow().getReceptionSide().isClient()) {
            context.enqueueWork(() -> write(message));
        }

    }

    @OnlyIn(Dist.CLIENT)
    private static void write(OffersSyncS2CMessage message) {
        Level level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        if (level.getEntity(message.entityId()) instanceof BlackCatLobbyBoyEntity blackCat) {
            blackCat.setOffers(message.offers());
        }
    }
}
