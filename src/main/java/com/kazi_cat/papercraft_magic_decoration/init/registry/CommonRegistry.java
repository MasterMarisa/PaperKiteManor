package com.kazi_cat.papercraft_magic_decoration.init.registry;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.block.dispenser.SporesCollectionPlateBlockDispenseBehavior;
import com.kazi_cat.papercraft_magic_decoration.block.drink.BoxedDrinkBlock;
import com.kazi_cat.papercraft_magic_decoration.block.drink.DrinkBlock;
import com.kazi_cat.papercraft_magic_decoration.init.ModEntities;
import com.kazi_cat.papercraft_magic_decoration.init.ModItems;
import com.kazi_cat.papercraft_magic_decoration.item.DrinkBlockItem;
import com.kazi_cat.papercraft_magic_decoration.network.NetworkHandler;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.fml.common.EventBusSubscriber;


@EventBusSubscriber(modid = PaperKiteManor.MOD_ID)
public class CommonRegistry {
    public static void onSetupEvent(FMLCommonSetupEvent event) {
        event.enqueueWork(CommonRegistry::addDispenserBehavior);
        event.enqueueWork(NetworkHandler::init);
    }

    public static void onBlockRegistryEvent(RegisterEvent event) {
        if (event.getRegistryKey().equals(BuiltInRegistries.BLOCK.key())) {
            DrinkRegistry.DRINK_DATA_MAP.forEach(((resourceLocation, data) -> {
                    event.register(BuiltInRegistries.BLOCK.key(), resourceLocation, () -> switch (data.getBlockType()) {
                        case SIMPLE -> new DrinkBlock(data.getProperties(), data.getMaxCount(), data.getShapes().toArray(new VoxelShape[0]));
                        case BOXED -> new BoxedDrinkBlock(data.getProperties(), data.getMaxCount(), data.getShapes().toArray(new VoxelShape[0]));
                    });
            }));
        }

        if (event.getRegistryKey().equals(BuiltInRegistries.ITEM.key())) {
            DrinkRegistry.DRINK_DATA_MAP.forEach((resourceLocation, data) -> {
                Block block = BuiltInRegistries.BLOCK.get(resourceLocation);
                if (block != null) {
                    event.register(BuiltInRegistries.ITEM.key(), resourceLocation,
                            () -> new DrinkBlockItem(block, data.getFood()));
                }
            });
        }
    }

    public static void onBuildCreativeModeTabContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(ModItems.AOAO_SPAWN_EGG.get());
            event.accept(ModItems.WHITE_RABBIT_MAID_SPAWN_EGG.get());
            event.accept(ModItems.BLACK_CAT_LOBBY_BOY_SPAWN_EGG.get());
            event.accept(ModItems.AIR_FLOW_CARP_SPAWN_EGG.get());
            event.accept(ModItems.PAPER_TIGER_SPAWN_EGG.get());
        }
    }

    private static void addDispenserBehavior() {
        DispenserBlock.registerBehavior(Items.GLASS_BOTTLE, new SporesCollectionPlateBlockDispenseBehavior(DispenserBlock.DISPENSER_REGISTRY.get(Items.GLASS_BOTTLE)));
    }

    @SubscribeEvent
    public static void registerBrewingRecipes(final RegisterBrewingRecipesEvent event) {
event.getBuilder().addRecipe(Ingredient.of(Items.JUNGLE_SAPLING),
        Ingredient.of(ModItems.VITALITY_SPORES.get()),
        ModItems.MINI_PALM_TREE.get().getDefaultInstance());
event.getBuilder().addRecipe(Ingredient.of(Items.DARK_OAK_SAPLING),
        Ingredient.of(ModItems.VITALITY_SPORES.get()),
        ModItems.MINI_CANOPY_TREE.get().getDefaultInstance());
    }

    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(ModEntities.AOAO.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (entityType, world, reason, pos, random) -> (world.getBlockState(pos.below()).is(BlockTags.ANIMALS_SPAWNABLE_ON) && world.getRawBrightness(pos, 0) > 8),
                RegisterSpawnPlacementsEvent.Operation.REPLACE);

        event.register(ModEntities.WHITE_RABBIT_MAID.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (entityType, world, reason, pos, random) -> (world.getBlockState(pos.below()).is(BlockTags.ANIMALS_SPAWNABLE_ON) && world.getRawBrightness(pos, 0) > 8),
                RegisterSpawnPlacementsEvent.Operation.REPLACE);

        event.register(ModEntities.BLACK_CAT_LOBBY_BOY.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (entityType, world, reason, pos, random) -> (world.getBlockState(pos.below()).is(BlockTags.ANIMALS_SPAWNABLE_ON) && world.getRawBrightness(pos, 0) > 8),
                RegisterSpawnPlacementsEvent.Operation.REPLACE);

        event.register(ModEntities.AIR_FLOW_CARP.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (entityType, world, reason, pos, random) -> (world.getBlockState(pos.below()).is(BlockTags.ANIMALS_SPAWNABLE_ON) && world.getRawBrightness(pos, 0) > 8),
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }
}
