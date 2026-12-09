package com.kazi_cat.papercraft_magic_decoration.init;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.item.*;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.world.item.Item;

public interface ModItems {
    DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, PaperKiteManor.MOD_ID);

    // 可烤制食物
    DeferredHolder<Item, Item> RAW_SAUSAGE_MACE_WEAPON = ITEMS.register("raw_sausage_mace_weapon", () -> new ItemNameGeoBlockItem(ModBlocks.SAUSAGE_MACE_WEAPON_BLOCK.get(), new Item.Properties()));
    DeferredHolder<Item, Item> SAUSAGE_MACE_WEAPON = ITEMS.register("sausage_mace_weapon", () -> new ItemNameGeoBlockItem(ModBlocks.SAUSAGE_MACE_WEAPON_BLOCK.get(), new Item.Properties().stacksTo(1)));
    DeferredHolder<Item, Item> CUBED_SAUSAGE = ITEMS.register("cubed_sausage", () -> new Item(new Item.Properties().food(ModFoods.CUBED_SAUSAGE)));
    DeferredHolder<Item, Item> SMOKED_SALMON_HEAD = ITEMS.register("smoked_salmon_head", () -> new ItemNameBlockItem(ModBlocks.SALMON_HEAD.get(), new Item.Properties().food(ModFoods.SMOKED_SALMON_HEAD)));
    DeferredHolder<Item, Item> CHUNKY_SALMON = ITEMS.register("chunky_salmon", () -> new ItemNameBlockItem(ModBlocks.CHUNKY_SALMON.get(), new Item.Properties().food(ModFoods.CHUNKY_SALMON)));
    DeferredHolder<Item, Item> CHUNKY_SMOKED_SALMON = ITEMS.register("chunky_smoked_salmon", () -> new ItemNameBlockItem(ModBlocks.CHUNKY_SALMON.get(), new Item.Properties().food(ModFoods.CHUNKY_SMOKED_SALMON)));
    DeferredHolder<Item, Item> JUMBO_SALMON = ITEMS.register("jumbo_salmon", () -> new JumboSalmonItem(new Item.Properties()));
    DeferredHolder<Item, Item> RAW_MANGA_MEAT = ITEMS.register("raw_manga_meat", () -> new ItemNameGeoBlockItem(ModBlocks.MANGA_MEAT.get(), new Item.Properties()));
    DeferredHolder<Item, Item> MANGA_MEAT = ITEMS.register("manga_meat", () -> new MangaMeatItem(ModBlocks.MANGA_MEAT.get(), new Item.Properties().food(ModFoods.MANGA_MEAT).durability(2).fireResistant()));
    DeferredHolder<Item, Item> MONSTER_STEAK = ITEMS.register("monster_steak", () -> new ItemNameBlockItem(ModBlocks.MONSTER_STEAK.get(), new Item.Properties().stacksTo(1)));
    DeferredHolder<Item, Item> LARGE_STEAK = ITEMS.register("large_steak", () -> new Item(new Item.Properties().food(ModFoods.LARGE_STEAK)));

    // 炸鸡桶
    DeferredHolder<Item, Item> BREADED_RAW_CHICKEN = ITEMS.register("breaded_raw_chicken", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> BUCKET_OF_FRIED_CHICKEN = ITEMS.register("bucket_of_fried_chicken", () -> new BlockItem(ModBlocks.BUCKET_OF_FRIED_CHICKEN.get(), new Item.Properties()));
    DeferredHolder<Item, Item> FRIED_CHICKEN_LEG = ITEMS.register("fried_chicken_leg", () -> new Item(new Item.Properties().food(ModFoods.FRIED_CHICKEN_LEG)));

    // 瓶装酒
    DeferredHolder<Item, Item> BOTTLE_OF_BLAZE_WHISKEY = ITEMS.register("bottle_of_blaze_whiskey", () -> new BlockItem(ModBlocks.BOTTLE_OF_BLAZE_WHISKEY.get(), new Item.Properties().stacksTo(16)));
    DeferredHolder<Item, Item> BOTTLE_OF_FERRY_WHISKEY = ITEMS.register("bottle_of_ferry_whiskey", () -> new BlockItem(ModBlocks.BOTTLE_OF_FERRY_WHISKEY.get(), new Item.Properties().stacksTo(16)));
    DeferredHolder<Item, Item> BOTTLE_OF_FLY_WHISKEY = ITEMS.register("bottle_of_fly_whiskey", () -> new BlockItem(ModBlocks.BOTTLE_OF_FLY_WHISKEY.get(), new Item.Properties().stacksTo(16)));
    DeferredHolder<Item, Item> BOTTLE_OF_LAND_NO1 = ITEMS.register("bottle_of_land_no1", () -> new BlockItem(ModBlocks.BOTTLE_OF_LAND_NO1.get(), new Item.Properties().stacksTo(16)));
    DeferredHolder<Item, Item> BOTTLE_OF_LUCKY_CACTUS = ITEMS.register("bottle_of_lucky_cactus", () -> new BlockItem(ModBlocks.BOTTLE_OF_LUCKY_CACTUS.get(), new Item.Properties().stacksTo(16)));
    DeferredHolder<Item, Item> BOTTLE_OF_POISON_RUM = ITEMS.register("bottle_of_poison_rum", () -> new BlockItem(ModBlocks.BOTTLE_OF_POISON_RUM.get(), new Item.Properties().stacksTo(16)));
    DeferredHolder<Item, Item> PACK_OF_GUANG_S = ITEMS.register("pack_of_guang_s", () -> new PackOfGuangSItem(new Item.Properties()));

    // 巧克力
    DeferredHolder<Item, Item> TRUFFLE_CHOCOLATE = ITEMS.register("truffle_chocolate", () -> new BlockItem(ModBlocks.TRUFFLE_CHOCOLATE.get(), new Item.Properties().food(ModFoods.TRUFFLE_CHOCOLATE)));
    DeferredHolder<Item, Item> MILK_CHOCOLATE = ITEMS.register("milk_chocolate", () -> new MilkChocolateItem(ModBlocks.MILK_CHOCOLATE.get(), new Item.Properties().food(ModFoods.MILK_CHOCOLATE)));
    DeferredHolder<Item, Item> PRALINE_CHOCOLATE = ITEMS.register("praline_chocolate", () -> new BlockItem(ModBlocks.PRALINE_CHOCOLATE.get(), new Item.Properties().food(ModFoods.PRALINE_CHOCOLATE)));
    DeferredHolder<Item, Item> DARK_COCOA_IN_MOLD = ITEMS.register("dark_cocoa_in_mold", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> MILK_COCOA_IN_MOLD = ITEMS.register("milk_cocoa_in_mold", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> PRALINE_COCOA_IN_MOLD = ITEMS.register("praline_cocoa_in_mold", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> MELTED_DARK_COCOA_IN_MOLD = ITEMS.register("melted_dark_cocoa_in_mold", () -> new MeltedCocoaInMoldBlockItem(ModBlocks.TRUFFLE_CHOCOLATE_IN_MOLD.get(), new Item.Properties(), 200));
    DeferredHolder<Item, Item> MELTED_MILK_COCOA_IN_MOLD = ITEMS.register("melted_milk_cocoa_in_mold", () -> new MeltedCocoaInMoldBlockItem(ModBlocks.MILK_CHOCOLATE_IN_MOLD.get(), new Item.Properties(), 200));
    DeferredHolder<Item, Item> MELTED_PRALINE_COCOA_IN_MOLD = ITEMS.register("melted_praline_cocoa_in_mold", () -> new MeltedCocoaInMoldBlockItem(ModBlocks.PRALINE_CHOCOLATE_IN_MOLD.get(), new Item.Properties(), 200));
    DeferredHolder<Item, Item> OVERSIZED_BOX_OF_CHOCOLATES = ITEMS.register("oversized_box_of_chocolates", () -> new BlockItem(ModBlocks.OVERSIZED_BOX_OF_CHOCOLATES.get(), new Item.Properties().stacksTo(1)));

    // 纸块
    DeferredHolder<Item, Item> WHITE_PAPER_BLOCK = ITEMS.register("white_paper_block", () -> new BlockItem(ModBlocks.WHITE_PAPER_BLOCK.get(), new Item.Properties()));
    DeferredHolder<Item, Item> BLUE_PAPER_BLOCK = ITEMS.register("blue_paper_block", () -> new BlockItem(ModBlocks.BLUE_PAPER_BLOCK.get(), new Item.Properties()));
    DeferredHolder<Item, Item> BLACK_PAPER_BLOCK = ITEMS.register("black_paper_block", () -> new BlockItem(ModBlocks.BLACK_PAPER_BLOCK.get(), new Item.Properties()));
    DeferredHolder<Item, Item> RED_PAPER_BLOCK = ITEMS.register("red_paper_block", () -> new BlockItem(ModBlocks.RED_PAPER_BLOCK.get(), new Item.Properties()));
    DeferredHolder<Item, Item> YELLOW_PAPER_BLOCK = ITEMS.register("yellow_paper_block", () -> new BlockItem(ModBlocks.YELLOW_PAPER_BLOCK.get(), new Item.Properties()));
    DeferredHolder<Item, Item> DEWY_MEMBRANE_BLOCK = ITEMS.register("dewy_membrane_block", () -> new BlockItem(ModBlocks.DEWY_MEMBRANE_BLOCK.get(), new Item.Properties()));
    DeferredHolder<Item, Item> COTTON_SERGE_BLOCK = ITEMS.register("cotton_serge_block", () -> new BlockItem(ModBlocks.COTTON_SERGE_BLOCK.get(), new Item.Properties()));

    // 纸
    DeferredHolder<Item, Item> WHITE_PAPER = ITEMS.register("white_paper", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> BLUE_PAPER = ITEMS.register("blue_paper", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> BLACK_PAPER = ITEMS.register("black_paper", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> RED_PAPER = ITEMS.register("red_paper", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> YELLOW_PAPER = ITEMS.register("yellow_paper", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> DEWY_MEMBRANE = ITEMS.register("dewy_membrane", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> COTTON_SERGE = ITEMS.register("cotton_serge", () -> new Item(new Item.Properties()));

    // 工具
    DeferredHolder<Item, Item> AMETHYST_SCISSORS = ITEMS.register("amethyst_scissors", () -> new AmethystScissorsItem(new Item.Properties().durability(250)));
    DeferredHolder<Item, Item> GARDEN_TROWEL = ITEMS.register("garden_trowel", () -> new GardenTrowelItem(Tiers.IRON, 0, -2.4F, new Item.Properties().durability(50)));

    // 基础素材
    DeferredHolder<Item, Item> VITALITY_SPORES = ITEMS.register("vitality_spores", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> WHISKEY_RAW = ITEMS.register("whiskey_raw", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> COFFEE_FRUIT = ITEMS.register("coffee_fruit", () -> new CoffeeFruitItem(ModBlocks.COFFEE_PASTINACA_SATIVA.get(), new Item.Properties()));
    DeferredHolder<Item, Item> GOLDEN_COFFEE_FRUIT = ITEMS.register("golden_coffee_fruit", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> COFFEE_PASTINACA_SATIVA_TUBER = ITEMS.register("coffee_pastinaca_sativa_tuber", () -> new Item(new Item.Properties().food(ModFoods.COFFEE_PASTINACA_SATIVA_TUBER)));

    // 功能方块
    DeferredHolder<Item, Item> PAPER_CUTTING_TABLE = ITEMS.register("paper_cutting_table", () -> new GeoBlockItem(ModBlocks.PAPER_CUTTING_TABLE.get(), new Item.Properties()));
    DeferredHolder<Item, Item> COPPER_BARTENDER = ITEMS.register("copper_bartender", () -> new GeoBlockItem(ModBlocks.COPPER_BARTENDER.get(), new Item.Properties()));
    DeferredHolder<Item, Item> COPPER_STILL = ITEMS.register("copper_still", () -> new BlockItem(ModBlocks.COPPER_STILL.get(), new Item.Properties()));
    DeferredHolder<Item, Item> SPORES_COLLECTION_PLATE = ITEMS.register("spores_collection_plate", () -> new BlockItem(ModBlocks.SPORES_COLLECTION_PLATE.get(), new Item.Properties()));
    DeferredHolder<Item, Item> MOCHA_POT = ITEMS.register("mocha_pot", MochaPotItem::new);

    // 棕榈树
    DeferredHolder<Item, Item> MINI_PALM_TREE = ITEMS.register("mini_palm_tree", () -> new BlockItem(ModBlocks.MINI_PALM_TREE.get(), new Item.Properties()));
    DeferredHolder<Item, Item> PALM_TREE_CROWN = ITEMS.register("palm_tree_crown", () -> new BlockItem(ModBlocks.PALM_TREE_CROWN.get(), new Item.Properties()));
    DeferredHolder<Item, Item> PALM_TREE_TOP = ITEMS.register("palm_tree_top", () -> new BlockItem(ModBlocks.PALM_TREE_TOP.get(), new Item.Properties()));
    DeferredHolder<Item, Item> PALM_TREE_TRUNK_TOP = ITEMS.register("palm_tree_trunk_top", () -> new BlockItem(ModBlocks.PALM_TREE_TRUNK_TOP.get(), new Item.Properties()));
    DeferredHolder<Item, Item> PALM_TREE_TRUNK = ITEMS.register("palm_tree_trunk", () -> new BlockItem(ModBlocks.PALM_TREE_TRUNK.get(), new Item.Properties()));
    DeferredHolder<Item, Item> ROUGH_PALM_TREE_TRUNK = ITEMS.register("rough_palm_tree_trunk", () -> new BlockItem(ModBlocks.ROUGH_PALM_TREE_TRUNK.get(), new Item.Properties()));

    // 荫幕树
    DeferredHolder<Item, Item> GLOW_CASHEWS = ITEMS.register("glow_cashews", () -> new ItemNameBlockItem(ModBlocks.UMBRELLA_CASHEW.get(), new Item.Properties().food(ModFoods.GLOW_CASHEWS)));
    DeferredHolder<Item, Item> MINI_CANOPY_TREE = ITEMS.register("mini_canopy_tree", () -> new BlockItem(ModBlocks.MINI_CANOPY_TREE.get(), new Item.Properties()));
    DeferredHolder<Item, Item> CANOPY_TREE_LIMB = ITEMS.register("canopy_tree_limb", () -> new BlockItem(ModBlocks.CANOPY_TREE_LIMB.get(), new Item.Properties()));
    DeferredHolder<Item, Item> CANOPY_TREE_FOLIAGE = ITEMS.register("canopy_tree_foliage", () -> new BlockItem(ModBlocks.CANOPY_TREE_FOLIAGE.get(), new Item.Properties()));
    DeferredHolder<Item, Item> CANOPY_TREE_FERN = ITEMS.register("canopy_tree_fern", () -> new BlockItem(ModBlocks.CANOPY_TREE_FERN.get(), new Item.Properties()));
    DeferredHolder<Item, Item> CANOPY_TREE_DROOPING_ROOT = ITEMS.register("canopy_tree_drooping_root", () -> new BlockItem(ModBlocks.CANOPY_TREE_DROOPING_ROOT.get(), new Item.Properties()));
    DeferredHolder<Item, Item> CANOPY_TREE_TRUNK = ITEMS.register("canopy_tree_trunk", () -> new BlockItem(ModBlocks.CANOPY_TREE_TRUNK.get(), new Item.Properties()));
    DeferredHolder<Item, Item> CANOPY_TREE_MUSHROOM = ITEMS.register("canopy_tree_mushroom", () -> new BlockItem(ModBlocks.CANOPY_TREE_MUSHROOM.get(), new Item.Properties()));

    // 装饰方块
    DeferredHolder<Item, Item> KAZI_LUCKY_CAT = ITEMS.register("kazi_lucky_cat", () -> new GeoBlockItem(ModBlocks.KAZI_LUCKY_CAT.get(), new Item.Properties()));
    DeferredHolder<Item, Item> WINE_AROMA_RED_WALLPAPER_WALL = ITEMS.register("wine_aroma_red_wallpaper_wall", () -> new BlockItem(ModBlocks.WINE_AROMA_RED_WALLPAPER_WALL.get(), new Item.Properties()));
    DeferredHolder<Item, Item> WINE_AROMA_BLUE_WALLPAPER_WALL = ITEMS.register("wine_aroma_blue_wallpaper_wall", () -> new BlockItem(ModBlocks.WINE_AROMA_BLUE_WALLPAPER_WALL.get(), new Item.Properties()));
    DeferredHolder<Item, Item> BLACK_AND_WHITE_CHECKER_BOARD_TILE = ITEMS.register("black_and_white_checker_board_tile", () -> new BlockItem(ModBlocks.BLACK_AND_WHITE_CHECKER_BOARD_TILE.get(), new Item.Properties()));
    DeferredHolder<Item, Item> BLUE_AND_WHITE_CHECKER_BOARD_TILE = ITEMS.register("blue_and_white_checker_board_tile", () -> new BlockItem(ModBlocks.BLUE_AND_WHITE_CHECKER_BOARD_TILE.get(), new Item.Properties()));
    DeferredHolder<Item, Item> UNDERGROUND_WALLPAPER_WALL = ITEMS.register("underground_wallpaper_wall", () -> new BlockItem(ModBlocks.UNDERGROUND_WALLPAPER_WALL.get(), new Item.Properties()));
    DeferredHolder<Item, Item> RUSTIC_BLUE_WALLPAPER_WALL = ITEMS.register("rustic_blue_wallpaper_wall", () -> new BlockItem(ModBlocks.RUSTIC_BLUE_WALLPAPER_WALL.get(), new Item.Properties()));
    DeferredHolder<Item, Item> EMERALD_BLUE_EARTH_TILE = ITEMS.register("emerald_blue_earth_tile", () -> new BlockItem(ModBlocks.EMERALD_BLUE_EARTH_TILE.get(), new Item.Properties()));
    DeferredHolder<Item, Item> UNDERGROUND_PANELLING = ITEMS.register("underground_panelling", () -> new BlockItem(ModBlocks.UNDERGROUND_PANELLING.get(), new Item.Properties()));
    DeferredHolder<Item, Item> RUSTIC_PANELLING = ITEMS.register("rustic_panelling", () -> new BlockItem(ModBlocks.RUSTIC_PANELLING.get(), new Item.Properties()));
    DeferredHolder<Item, Item> UNDERGROUND_DOOR_FRAMES = ITEMS.register("underground_door_frames", () -> new BlockItem(ModBlocks.UNDERGROUND_DOOR_FRAMES.get(), new Item.Properties()));
    DeferredHolder<Item, Item> ROSES_IN_WATER_BOTTLE = ITEMS.register("roses_in_water_bottle", () -> new BlockItem(ModBlocks.ROSES_IN_WATER_BOTTLE.get(), new Item.Properties()));
    DeferredHolder<Item, Item> STAR_EMBELLISHED_CEILING = ITEMS.register("star_embellished_ceiling", () -> new BlockItem(ModBlocks.STAR_EMBELLISHED_CEILING.get(), new Item.Properties()));
    DeferredHolder<Item, Item> KNITTED_LEOPARD_RUG = ITEMS.register("knitted_leopard_rug", () -> new BlockItem(ModBlocks.KNITTED_LEOPARD_RUG.get(), new Item.Properties()));
    DeferredHolder<Item, Item> FOAM_BOX_WITH_DIRT = ITEMS.register("foam_box_with_dirt", () -> new BlockItem(ModBlocks.FOAM_BOX_WITH_DIRT.get(), new Item.Properties()));

    DeferredHolder<Item, Item> LOUD_BUTTON = ITEMS.register("loud_button", () -> new GeoBlockItem(ModBlocks.LOUD_BUTTON.get(), new Item.Properties()));
    DeferredHolder<Item, Item> GIFT_FROM_KAZI_MANOR = ITEMS.register("gift_from_kazi_manor", () -> new BlockItem(ModBlocks.GIFT_FROM_KAZI_MANOR.get(), new Item.Properties()));
    DeferredHolder<Item, Item> KEY_UNDER_THE_LAKE = ITEMS.register("key_under_the_lake", () -> new BlockItem(ModBlocks.KEY_UNDER_THE_LAKE.get(), new Item.Properties()));
    DeferredHolder<Item, Item> LOW_CABINET_WITH_TABLECLOTH = ITEMS.register("low_cabinet_with_tablecloth", () -> new GeoBlockItem(ModBlocks.LOW_CABINET_WITH_TABLECLOTH.get(), new Item.Properties()));
    DeferredHolder<Item, Item> WOODEN_BARREL_BOOKSHELF = ITEMS.register("wooden_barrel_bookshelf", () -> new GeoBlockItem(ModBlocks.WOODEN_BARREL_BOOKSHELF.get(), new Item.Properties()));
    DeferredHolder<Item, Item> WOODWORKING_TABLE = ITEMS.register("woodworking_table", () -> new GeoBlockItem(ModBlocks.WOODWORKING_TABLE.get(), new Item.Properties()));
    DeferredHolder<Item, Item> LONG_STORAGE_TABLE = ITEMS.register("long_storage_table", () -> new GeoBlockItem(ModBlocks.LONG_STORAGE_TABLE.get(), new Item.Properties()));
    DeferredHolder<Item, Item> EDGED_CHALKBOARD = ITEMS.register("edged_chalkboard", () -> new GeoBlockItem(ModBlocks.EDGED_CHALKBOARD.get(), new Item.Properties()));
    DeferredHolder<Item, Item> CUPBOARD = ITEMS.register("cupboard", () -> new BlockItem(ModBlocks.CUPBOARD.get(), new Item.Properties()));
    DeferredHolder<Item, Item> FIREPLACE_DECORATION = ITEMS.register("fireplace_decoration", () -> new BlockItem(ModBlocks.FIREPLACE_DECORATION.get(), new Item.Properties()));
    DeferredHolder<Item, Item> OLD_ORGAN = ITEMS.register("old_organ", () -> new GeoBlockItem(ModBlocks.OLD_ORGAN.get(), new Item.Properties()));
    DeferredHolder<Item, Item> LARGE_DINING_TABLE = ITEMS.register("large_dining_table", () -> new BlockItem(ModBlocks.LARGE_DINING_TABLE.get(), new Item.Properties()));
    DeferredHolder<Item, Item> RED_VELVET_CHAISE_LONGUE = ITEMS.register("red_velvet_chaise_longue", () -> new BlockItem(ModBlocks.RED_VELVET_CHAISE_LONGUE.get(), new Item.Properties()));

    // 仅用于投掷物
    DeferredHolder<Item, Item> VODKA = ITEMS.register("vodka", () -> new BlockItem(ModBlocks.VODKA.get(), new Item.Properties()));
    DeferredHolder<Item, Item> FIRE_WHISKEY = ITEMS.register("fire_whiskey", () -> new BlockItem(ModBlocks.FIRE_WHISKEY.get(), new Item.Properties()));

    // 折纸
    DeferredHolder<Item, Item> LOW_CABINET_WITH_TABLECLOTH_ORIGAMI = ITEMS.register("low_cabinet_with_tablecloth_origami", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> WOODEN_BARREL_BOOKSHELF_ORIGAMI = ITEMS.register("wooden_barrel_bookshelf_origami", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> WOODWORKING_TABLE_ORIGAMI = ITEMS.register("woodworking_table_origami", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> LONG_STORAGE_TABLE_ORIGAMI = ITEMS.register("long_storage_table_origami", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> EDGED_CHALKBOARD_ORIGAMI = ITEMS.register("edged_chalkboard_origami", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> CUPBOARD_ORIGAMI = ITEMS.register("cupboard_origami", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> FIREPLACE_DECORATION_ORIGAMI = ITEMS.register("fireplace_decoration_origami", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> LARGE_DINING_TABLE_ORIGAMI = ITEMS.register("large_dining_table_origami", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> RED_VELVET_CHAISE_LONGUE_ORIGAMI = ITEMS.register("red_velvet_chaise_longue_origami", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> OLD_ORGAN_ORIGAMI = ITEMS.register("old_organ_origami", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> DUSTY_PAINTING = ITEMS.register("dusty_painting", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> PAPER_FOLD_TIGER = ITEMS.register("paper_fold_tiger", () -> new Item(new Item.Properties()));

    // 唱片
    DeferredHolder<Item, Item> KAZI_STAR = ITEMS.register("kazi_star", () -> com.modporter.generated.papercraft_magic_decoration.compat.LegacyRecordItems.create(0, ModSounds.KAZI_STAR, new Item.Properties().stacksTo(1), 1540, net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.JUKEBOX_SONG, net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(PaperKiteManor.MOD_ID, "kazi_star"))));

    // 刷怪蛋
    DeferredHolder<Item, Item> AOAO_SPAWN_EGG = ITEMS.register("aoao_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.AOAO, 0xFFFFFF, 0xFFFFFF, new Item.Properties()));
    DeferredHolder<Item, Item> WHITE_RABBIT_MAID_SPAWN_EGG = ITEMS.register("white_rabbit_maid_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.WHITE_RABBIT_MAID, 0xFFFFFF, 0xFFFFFF, new Item.Properties()));
    DeferredHolder<Item, Item> BLACK_CAT_LOBBY_BOY_SPAWN_EGG = ITEMS.register("black_cat_lobby_boy_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.BLACK_CAT_LOBBY_BOY, 0xFFFFFF, 0xFFFFFF, new Item.Properties()));
    DeferredHolder<Item, Item> AIR_FLOW_CARP_SPAWN_EGG = ITEMS.register("air_flow_carp_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.AIR_FLOW_CARP, 0xFFFFFF, 0xFFFFFF, new Item.Properties()));
    DeferredHolder<Item, Item> PAPER_TIGER_SPAWN_EGG = ITEMS.register("paper_tiger_spawn_egg", () -> new DeferredSpawnEggItem(ModEntities.PAPER_TIGER, 0xFFFFFF, 0xFFFFFF, new Item.Properties()));

    // 仅用于JEI显示
    DeferredHolder<Item, Item> SALMON_HEAD = ITEMS.register("salmon_head", () -> new Item(new Item.Properties()));
    DeferredHolder<Item, Item> THE_FINISHING_TOUCH = ITEMS.register("the_finishing_touch", () -> new Item(new Item.Properties()));
}
