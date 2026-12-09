package com.modporter.generated.papercraft_magic_decoration.compat;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.RecipesUpdatedEvent;

/** Maintains exact loaded recipe identities before client recipe-sync consumers run. */
@EventBusSubscriber(modid = "papercraft_magic_decoration", value = Dist.CLIENT)
public final class LegacyRecipeIdentityClientEvents {
    private LegacyRecipeIdentityClientEvents() {
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onRecipesUpdated(RecipesUpdatedEvent event) {
        LegacyRecipeIds.assignClientIds(event.getRecipeManager());
    }

    @SubscribeEvent
    public static void onClientLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        LegacyRecipeIds.clearClientIds();
    }
}
