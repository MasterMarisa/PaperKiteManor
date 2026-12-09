package com.kazi_cat.papercraft_magic_decoration.network.message;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class ModNetwork {

    public static void register(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("papercraft_magic_decoration").versioned("1");

        registrar.playToClient(
                OffersSyncS2CMessage.TYPE,
                OffersSyncS2CMessage.STREAM_CODEC,
                (payload, context) -> OffersSyncS2CMessage.handle(payload, context)
        );

        registrar.playToClient(
                SmeltableBlockDataSyncS2CMessage.TYPE,
                SmeltableBlockDataSyncS2CMessage.STREAM_CODEC,
                (payload, context) -> SmeltableBlockDataSyncS2CMessage.handle(payload, context)
        );
    }
}
