package com.kazi_cat.papercraft_magic_decoration.network.message;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.datamap.data.SmeltableBlockData;
import com.kazi_cat.papercraft_magic_decoration.datamap.resources.SmeltableBlockDataReloadListener;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.block.Block;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import java.util.HashMap;
import java.util.Map;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;


public class SmeltableBlockDataSyncS2CMessage implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<SmeltableBlockDataSyncS2CMessage> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath("papercraft_magic_decoration", "smeltable_block_data_sync_s2cmessage"));

    public static final StreamCodec<FriendlyByteBuf, SmeltableBlockDataSyncS2CMessage> STREAM_CODEC =
            StreamCodec.of((buf, message) -> SmeltableBlockDataSyncS2CMessage.encode(message, buf), SmeltableBlockDataSyncS2CMessage::decode);

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    private static final String ENTRIES = "entries";

    private final CompoundTag data;

    public SmeltableBlockDataSyncS2CMessage(CompoundTag data) {
        this.data = data;
    }

    public static SmeltableBlockDataSyncS2CMessage fromServer() {
        CompoundTag syncData = new CompoundTag();
        ListTag entries = new ListTag();
        for (SmeltableBlockData data : SmeltableBlockDataReloadListener.all().values()) {
            var result = SmeltableBlockData.CODEC.codec().encodeStart(NbtOps.INSTANCE, data);
            result.result().ifPresentOrElse(tag -> {
                if (tag instanceof CompoundTag compoundTag) {
                    entries.add(compoundTag);
                }
            }, () -> result.error().ifPresent(error -> PaperKiteManor.LOGGER.error(
                    "Failed to encode smeltable block data for sync: {}", error.message())));
        }
        syncData.put(ENTRIES, entries);
        return new SmeltableBlockDataSyncS2CMessage(syncData);
    }

    public static void encode(SmeltableBlockDataSyncS2CMessage message, FriendlyByteBuf buf) {
        buf.writeNbt(message.data);
    }

    public static SmeltableBlockDataSyncS2CMessage decode(FriendlyByteBuf buf) {
        CompoundTag data = buf.readNbt();
        return new SmeltableBlockDataSyncS2CMessage(data == null ? new CompoundTag() : data);
    }

    public static void handle(SmeltableBlockDataSyncS2CMessage message, IPayloadContext context) {
        if (context.flow().getReceptionSide().isClient()) {
            context.enqueueWork(() -> onHandle(message));
        }
    }

    @OnlyIn(Dist.CLIENT)
    private static void onHandle(SmeltableBlockDataSyncS2CMessage message) {
        ListTag entries = message.data.getList(ENTRIES, Tag.TAG_COMPOUND);
        Map<Block, SmeltableBlockData> loaded = new HashMap<>(entries.size());
        for (int i = 0; i < entries.size(); i++) {
            CompoundTag entry = entries.getCompound(i);
            SmeltableBlockData.CODEC.codec().parse(NbtOps.INSTANCE, entry)
                    .resultOrPartial(error -> PaperKiteManor.LOGGER.error(
                            "Failed to decode synced smeltable block data: {}", error))
                    .ifPresent(data -> loaded.put(data.block(), data));
        }
        SmeltableBlockDataReloadListener.publish(loaded);
    }
}
