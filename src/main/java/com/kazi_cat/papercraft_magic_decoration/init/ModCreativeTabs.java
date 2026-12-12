package com.kazi_cat.papercraft_magic_decoration.init;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.block.food.OversizedBoxOfChocolatesBlock;
import com.kazi_cat.papercraft_magic_decoration.init.registry.DrinkRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;
public interface ModCreativeTabs {
    DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PaperKiteManor.MOD_ID);

    DeferredHolder<CreativeModeTab, CreativeModeTab> MANOR_MAIN_TAB = TABS.register("manor_main", () -> CreativeModeTab.builder()
            .title(Component.translatable("item_group.papercraft_magic_decoration.manor_main.name"))
            .icon(ModItems.AMETHYST_SCISSORS.get()::getDefaultInstance)
            .displayItems((par, output) -> {
                output.accept(ModItems.KAZI_STAR.get());

                output.accept(ModItems.AMETHYST_SCISSORS.get());
                output.accept(ModItems.GARDEN_TROWEL.get());

                output.accept(ModItems.PAPER_CUTTING_TABLE.get());
                output.accept(ModItems.COPPER_BARTENDER.get());
                output.accept(ModItems.MOCHA_POT.get());
                output.accept(ModItems.SPORES_COLLECTION_PLATE.get());
                output.accept(ModItems.COPPER_STILL.get());

                output.accept(ModItems.BLACK_PAPER.get());
                output.accept(ModItems.BLUE_PAPER.get());
                output.accept(ModItems.COTTON_SERGE.get());
                output.accept(ModItems.DEWY_MEMBRANE.get());
                output.accept(ModItems.RED_PAPER.get());
                output.accept(ModItems.WHITE_PAPER.get());
                output.accept(ModItems.YELLOW_PAPER.get());

                output.accept(ModItems.BLACK_PAPER_BLOCK.get());
                output.accept(ModItems.BLUE_PAPER_BLOCK.get());
                output.accept(ModItems.COTTON_SERGE_BLOCK.get());
                output.accept(ModItems.DEWY_MEMBRANE_BLOCK.get());
                output.accept(ModItems.RED_PAPER_BLOCK.get());
                output.accept(ModItems.WHITE_PAPER_BLOCK.get());
                output.accept(ModItems.YELLOW_PAPER_BLOCK.get());

                output.accept(ModItems.VITALITY_SPORES.get());
                output.accept(ModItems.WHISKEY_RAW.get());
                output.accept(ModItems.COFFEE_FRUIT.get());
                output.accept(ModItems.GOLDEN_COFFEE_FRUIT.get());

                output.accept(ModItems.LOW_CABINET_WITH_TABLECLOTH_ORIGAMI.get());
                output.accept(ModItems.WOODEN_BARREL_BOOKSHELF_ORIGAMI.get());
                output.accept(ModItems.WOODWORKING_TABLE_ORIGAMI.get());
                output.accept(ModItems.LONG_STORAGE_TABLE_ORIGAMI.get());
                output.accept(ModItems.EDGED_CHALKBOARD_ORIGAMI.get());
                output.accept(ModItems.CUPBOARD_ORIGAMI.get());
                output.accept(ModItems.FIREPLACE_DECORATION_ORIGAMI.get());
                output.accept(ModItems.LARGE_DINING_TABLE_ORIGAMI.get());
                output.accept(ModItems.RED_VELVET_CHAISE_LONGUE_ORIGAMI.get());
                output.accept(ModItems.OLD_ORGAN_ORIGAMI.get());
                output.accept(ModItems.PAPER_FOLD_TIGER.get());
                output.accept(ModItems.DUSTY_PAINTING.get());
            }).build());

    DeferredHolder<CreativeModeTab, CreativeModeTab> MANOR_FOOD_TAB = TABS.register("manor_food", () -> CreativeModeTab.builder()
            .title(Component.translatable("item_group.papercraft_magic_decoration.manor_food.name"))
            .icon(DrinkRegistry.getItem(DrinkRegistry.LAND_NO1)::getDefaultInstance)
            .displayItems((par, output) -> {
                DrinkRegistry.DRINK_DATA_MAP.keySet().forEach(key -> {
                    Item item = BuiltInRegistries.ITEM.get(key);
                    if (item != null) {
                        output.accept(item);
                    }
                });

                output.accept(ModItems.BOTTLE_OF_BLAZE_WHISKEY.get());
                output.accept(ModItems.BOTTLE_OF_FERRY_WHISKEY.get());
                output.accept(ModItems.BOTTLE_OF_FLY_WHISKEY.get());
                output.accept(ModItems.BOTTLE_OF_LAND_NO1.get());
                output.accept(ModItems.BOTTLE_OF_LUCKY_CACTUS.get());
                output.accept(ModItems.BOTTLE_OF_POISON_RUM.get());
                output.accept(ModItems.PACK_OF_GUANG_S.get());

                output.accept(ModItems.COFFEE_PASTINACA_SATIVA_TUBER.get());
                output.accept(ModItems.GLOW_CASHEWS.get());

                output.accept(ModItems.BREADED_RAW_CHICKEN.get());
                output.accept(ModItems.BUCKET_OF_FRIED_CHICKEN.get());
                output.accept(ModItems.FRIED_CHICKEN_LEG.get());

                output.accept(ModItems.RAW_SAUSAGE_MACE_WEAPON.get());
                output.accept(ModItems.SAUSAGE_MACE_WEAPON.get());
                output.accept(ModItems.CUBED_SAUSAGE.get());
                output.accept(ModItems.JUMBO_SALMON.get());
                output.accept(ModItems.CHUNKY_SALMON.get());
                output.accept(ModItems.CHUNKY_SMOKED_SALMON.get());
                output.accept(ModItems.SMOKED_SALMON_HEAD.get());
                output.accept(ModItems.RAW_MANGA_MEAT.get());
                output.accept(ModItems.MANGA_MEAT.get());
                output.accept(ModItems.MONSTER_STEAK.get());
                output.accept(ModItems.LARGE_STEAK.get());

                output.accept(ModItems.DARK_COCOA_IN_MOLD.get());
                output.accept(ModItems.MILK_COCOA_IN_MOLD.get());
                output.accept(ModItems.PRALINE_COCOA_IN_MOLD.get());
                output.accept(ModItems.MELTED_DARK_COCOA_IN_MOLD.get());
                output.accept(ModItems.MELTED_MILK_COCOA_IN_MOLD.get());
                output.accept(ModItems.MELTED_PRALINE_COCOA_IN_MOLD.get());
                output.accept(ModItems.TRUFFLE_CHOCOLATE.get());
                output.accept(ModItems.MILK_CHOCOLATE.get());
                output.accept(ModItems.PRALINE_CHOCOLATE.get());

                ItemStack chocolateBox = ModItems.OVERSIZED_BOX_OF_CHOCOLATES.get().getDefaultInstance();
                OversizedBoxOfChocolatesBlock.setContent(chocolateBox, new int[] {1,2,3,2,3,1});
                output.accept(chocolateBox);
            }).withTabsBefore(PaperKiteManor.modLoc("manor_main")).build());

    DeferredHolder<CreativeModeTab, CreativeModeTab> MANOR_DECORATION_TAB = TABS.register("manor_decoration", () -> CreativeModeTab.builder()
            .title(Component.translatable("item_group.papercraft_magic_decoration.manor_decoration.name"))
            .icon(ModItems.ROSES_IN_WATER_BOTTLE.get()::getDefaultInstance)
            .displayItems((par, output) -> {
                output.accept(ModItems.WINE_AROMA_RED_WALLPAPER_WALL.get());
                output.accept(ModItems.WINE_AROMA_BLUE_WALLPAPER_WALL.get());
                output.accept(ModItems.UNDERGROUND_WALLPAPER_WALL.get());
                output.accept(ModItems.RUSTIC_BLUE_WALLPAPER_WALL.get());
                output.accept(ModItems.BLACK_AND_WHITE_CHECKER_BOARD_TILE.get());
                output.accept(ModItems.BLUE_AND_WHITE_CHECKER_BOARD_TILE.get());
                output.accept(ModItems.EMERALD_BLUE_EARTH_TILE.get());
                output.accept(ModItems.STAR_EMBELLISHED_CEILING.get());

                output.accept(ModItems.UNDERGROUND_PANELLING.get());
                output.accept(ModItems.RUSTIC_PANELLING.get());
                output.accept(ModItems.UNDERGROUND_DOOR_FRAMES.get());

                output.accept(ModItems.ROSES_IN_WATER_BOTTLE.get());
                output.accept(ModItems.KNITTED_LEOPARD_RUG.get());
                output.accept(ModItems.FOAM_BOX_WITH_DIRT.get());

                output.accept(ModItems.GIFT_FROM_KAZI_MANOR.get());
                output.accept(ModItems.KEY_UNDER_THE_LAKE.get());
                output.accept(ModItems.LOUD_BUTTON.get());
                output.accept(ModItems.KAZI_LUCKY_CAT.get());
                output.accept(ModItems.LOW_CABINET_WITH_TABLECLOTH.get());
                output.accept(ModItems.WOODEN_BARREL_BOOKSHELF.get());
                output.accept(ModItems.WOODWORKING_TABLE.get());
                output.accept(ModItems.LONG_STORAGE_TABLE.get());
                output.accept(ModItems.EDGED_CHALKBOARD.get());
                output.accept(ModItems.CUPBOARD.get());
                output.accept(ModItems.FIREPLACE_DECORATION.get());
                output.accept(ModItems.OLD_ORGAN.get());
                output.accept(ModItems.LARGE_DINING_TABLE.get());
                output.accept(ModItems.RED_VELVET_CHAISE_LONGUE.get());
                output.accept(ModItems.PAINTING_NO1_BUNNY_MAID.get());
                output.accept(ModItems.PAINTING_NO2_AOAO.get());

                output.accept(ModItems.MINI_PALM_TREE.get());
                output.accept(ModItems.PALM_TREE_CROWN.get());
                output.accept(ModItems.PALM_TREE_TOP.get());
                output.accept(ModItems.PALM_TREE_TRUNK_TOP.get());
                output.accept(ModItems.PALM_TREE_TRUNK.get());
                output.accept(ModItems.ROUGH_PALM_TREE_TRUNK.get());

                output.accept(ModItems.MINI_CANOPY_TREE.get());
                output.accept(ModItems.CANOPY_TREE_FOLIAGE.get());
                output.accept(ModItems.CANOPY_TREE_FERN.get());
                output.accept(ModItems.CANOPY_TREE_DROOPING_ROOT.get());
                output.accept(ModItems.CANOPY_TREE_LIMB.get());
                output.accept(ModItems.CANOPY_TREE_TRUNK.get());
                output.accept(ModItems.CANOPY_TREE_MUSHROOM.get());
            }).withTabsBefore(PaperKiteManor.modLoc("manor_food")).build());
}
