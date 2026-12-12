package com.kazi_cat.papercraft_magic_decoration;

import com.kazi_cat.papercraft_magic_decoration.init.ModBlockEntities;
import com.kazi_cat.papercraft_magic_decoration.init.*;
import com.kazi_cat.papercraft_magic_decoration.init.registry.DrinkRegistry;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import net.neoforged.fml.ModContainer;
import com.kazi_cat.papercraft_magic_decoration.network.message.ModNetwork;

@Mod(PaperKiteManor.MOD_ID)
public class PaperKiteManor {

    public static final String MOD_ID = "papercraft_magic_decoration";

    public static final Logger LOGGER = LogUtils.getLogger();

    public static ResourceLocation modLoc(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    public PaperKiteManor(ModContainer modContainer) {
        IEventBus modEventBus = modContainer.getEventBus();
        DrinkRegistry.init();
        ModBlocks.BLOCKS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModEffects.EFFECTS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
        ModRecipes.RECIPE_SERIALIZERS.register(modEventBus);
        modEventBus.addListener(com.kazi_cat.papercraft_magic_decoration.init.ModRecipes::register);
        ModContainers.CONTAINER_TYPES.register(modEventBus);
        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModSounds.SOUND_EVENTS.register(modEventBus);
        modEventBus.addListener(com.kazi_cat.papercraft_magic_decoration.init.registry.CommonRegistry::onBuildCreativeModeTabContents);
        modEventBus.addListener(com.kazi_cat.papercraft_magic_decoration.init.registry.CommonRegistry::onBlockRegistryEvent);
        modEventBus.addListener(com.kazi_cat.papercraft_magic_decoration.init.registry.CommonRegistry::onSetupEvent);
        modEventBus.addListener(com.kazi_cat.papercraft_magic_decoration.init.registry.CommonRegistry::registerSpawnPlacements);
        modEventBus.addListener(com.kazi_cat.papercraft_magic_decoration.datagen.DataGenerators::gatherData);
        if (net.neoforged.fml.loading.FMLLoader.getDist() == net.neoforged.api.distmarker.Dist.CLIENT) {
            modEventBus.addListener(com.kazi_cat.papercraft_magic_decoration.client.init.ClientSetup::onClientSetup);
            modEventBus.addListener(com.kazi_cat.papercraft_magic_decoration.client.init.ClientSetup::onRegisterScreens);
            modEventBus.addListener(com.kazi_cat.papercraft_magic_decoration.client.init.ClientSetup::onRegisterRenderers);
        }
        modEventBus.addListener(ModNetwork::register);
    }
}
