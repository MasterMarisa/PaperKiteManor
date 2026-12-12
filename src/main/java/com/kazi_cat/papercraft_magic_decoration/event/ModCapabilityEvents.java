package com.kazi_cat.papercraft_magic_decoration.event;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.init.ModEntities;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

@EventBusSubscriber(modid = PaperKiteManor.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public final class ModCapabilityEvents {
    private ModCapabilityEvents() {
    }

    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerEntity(Capabilities.ItemHandler.ENTITY, ModEntities.WHITE_RABBIT_MAID.get(),
                (entity, context) -> entity.getInventoryWrapper());
        event.registerEntity(Capabilities.ItemHandler.ENTITY_AUTOMATION, ModEntities.WHITE_RABBIT_MAID.get(),
                (entity, side) -> entity.getInventoryWrapper());
    }
}
