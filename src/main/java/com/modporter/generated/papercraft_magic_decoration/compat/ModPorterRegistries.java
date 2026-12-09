package com.modporter.generated.papercraft_magic_decoration.compat;

import net.minecraft.core.registries.BuiltInRegistries;


/** The running game's registries, for code that had no registry provider in scope in 1.20.1. */
public final class ModPorterRegistries {
    private ModPorterRegistries() {
    }

    public static net.minecraft.core.HolderLookup.Provider current() {
        net.minecraft.server.MinecraftServer server = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
        if (server != null && server.isSameThread())
            return server.registryAccess();
        if (net.neoforged.fml.loading.FMLEnvironment.dist.isClient()) {
            net.minecraft.core.HolderLookup.Provider client = Client.registries();
            if (client != null)
                return client;
        }
        if (server != null)
            return server.registryAccess();
        // no world: the built-in registries, the ones 1.20.1 item data was encoded against
        return net.minecraft.core.RegistryAccess.fromRegistryOfRegistries(net.minecraft.core.registries.BuiltInRegistries.REGISTRY);
    }

    private static final class Client {
        static net.minecraft.core.HolderLookup.Provider registries() {
            net.minecraft.client.Minecraft minecraft = net.minecraft.client.Minecraft.getInstance();
            net.minecraft.client.multiplayer.ClientLevel level = minecraft == null ? null : minecraft.level;
            return level == null ? null : level.registryAccess();
        }
    }
}
