package com.kazi_cat.papercraft_magic_decoration.init;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.block.base.decoration.*;
import com.kazi_cat.papercraft_magic_decoration.block.drink.BottleDrinkBlock;
import com.kazi_cat.papercraft_magic_decoration.block.food.*;
import com.kazi_cat.papercraft_magic_decoration.block.functional.*;
import com.kazi_cat.papercraft_magic_decoration.block.furniture.*;
import com.kazi_cat.papercraft_magic_decoration.block.plant.*;
import com.kazi_cat.papercraft_magic_decoration.init.registry.DrinkRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.Shapes;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import java.util.Collections;
import java.util.List;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.world.level.block.Block;


public interface ModBlocks {
    DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, PaperKiteManor.MOD_ID);

    DeferredHolder<Block, Block> SAUSAGE_MACE_WEAPON_BLOCK = BLOCKS.register("sausage_mace_weapon", () -> new SausageMaceWeaponBlock(
            BlockBehaviour.Properties.of()
                    .sound(SoundType.SHROOMLIGHT)
                    .strength(1f, 4f)
                    .noOcclusion()));

    DeferredHolder<Block, Block> MANGA_MEAT = BLOCKS.register("manga_meat", () -> new MangaMeatBlock(
            BlockBehaviour.Properties.of()
                    .sound(SoundType.SHROOMLIGHT)
                    .strength(1f, 4f)
                    .noOcclusion()));

    DeferredHolder<Block, Block> SALMON_HEAD = BLOCKS.register("salmon_head", () -> new SalmonHeadBlock(
            BlockBehaviour.Properties.of()
                    .sound(SoundType.SHROOMLIGHT)
                    .strength(1f, 4f)
                    .noOcclusion(),
            Block.box(0, 0, 0, 16, 20, 16),
            Block.box(0, 0, 0, 16, 20, 16)));

    DeferredHolder<Block, Block> CHUNKY_SALMON = BLOCKS.register("chunky_salmon", () -> new ChunkySalmonBlock(
            BlockBehaviour.Properties.of()
                    .sound(SoundType.SHROOMLIGHT)
                    .strength(1f, 4f)
                    .noOcclusion()));

    DeferredHolder<Block, Block> MONSTER_STEAK = BLOCKS.register("monster_steak", () -> new MonsterSteakBlock(
            BlockBehaviour.Properties.of()
                    .sound(SoundType.SHROOMLIGHT)
                    .strength(1f, 4f)
                    .noOcclusion()));

    DeferredHolder<Block, Block> BUCKET_OF_FRIED_CHICKEN = BLOCKS.register("bucket_of_fried_chicken", () -> new PickableDecorationBlock(
            BlockBehaviour.Properties.of()
                    .sound(SoundType.SNOW)
                    .strength(1f, 4f)
                    .noOcclusion(),
            () -> List.of(new ItemStack(ModItems.FRIED_CHICKEN_LEG.get(), 4)),
            Block.box(2, 0, 2, 14, 14, 14)));

    DeferredHolder<Block, Block> BOTTLE_OF_BLAZE_WHISKEY = BLOCKS.register("bottle_of_blaze_whiskey", () -> new BottleDrinkBlock(
            () -> Collections.singletonList(new ItemStack(DrinkRegistry.getItem(DrinkRegistry.BLAZE_WHISKEY), 4)),
            Block.box(2, 0, 2, 14, 22, 14)));

    DeferredHolder<Block, Block> BOTTLE_OF_FERRY_WHISKEY = BLOCKS.register("bottle_of_ferry_whiskey", () -> new BottleDrinkBlock(
            () -> Collections.singletonList(new ItemStack(DrinkRegistry.getItem(DrinkRegistry.FERRY_WHISKEY), 4)),
            Block.box(2, 0, 2, 14, 20, 14)));

    DeferredHolder<Block, Block> BOTTLE_OF_FLY_WHISKEY = BLOCKS.register("bottle_of_fly_whiskey", () -> new BottleDrinkBlock(
            () -> Collections.singletonList(new ItemStack(DrinkRegistry.getItem(DrinkRegistry.FLY_WHISKEY), 4)),
            Block.box(2, 0, 2, 14, 20, 14)));

    DeferredHolder<Block, Block> BOTTLE_OF_LAND_NO1 = BLOCKS.register("bottle_of_land_no1", () -> new BottleDrinkBlock(
            () -> Collections.singletonList(new ItemStack(DrinkRegistry.getItem(DrinkRegistry.LAND_NO1), 4)),
            Block.box(2, 0, 2, 14, 20, 14)));

    DeferredHolder<Block, Block> BOTTLE_OF_LUCKY_CACTUS = BLOCKS.register("bottle_of_lucky_cactus", () -> new BottleDrinkBlock(
            () -> Collections.singletonList(new ItemStack(DrinkRegistry.getItem(DrinkRegistry.LUCKY_CACTUS), 4)),
            Block.box(2, 0, 2, 14, 20, 14)));

    DeferredHolder<Block, Block> BOTTLE_OF_POISON_RUM = BLOCKS.register("bottle_of_poison_rum", () -> new BottleDrinkBlock(
            () -> Collections.singletonList(new ItemStack(DrinkRegistry.getItem(DrinkRegistry.POISON_RUM), 4)),
            Block.box(2, 0, 2, 14, 20, 14)));

    DeferredHolder<Block, Block> COPPER_BARTENDER = BLOCKS.register("copper_bartender", () -> new CopperBartenderBlock());

    DeferredHolder<Block, Block> COPPER_STILL = BLOCKS.register("copper_still", () -> new CopperStillBlock());

    DeferredHolder<Block, Block> PAPER_CUTTING_TABLE = BLOCKS.register("paper_cutting_table", () -> new PaperCuttingTableBlock());

    DeferredHolder<Block, Block> SPORES_COLLECTION_PLATE = BLOCKS.register("spores_collection_plate", () -> new SporesCollectionPlateBlock());

    DeferredHolder<Block, Block> MOCHA_POT = BLOCKS.register("mocha_pot", () -> new MochaPotBlock());

    DeferredHolder<Block, Block> TRUFFLE_CHOCOLATE = BLOCKS.register("truffle_chocolate", () -> new PickableDecorationBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .strength(0.5f, 2f)
                    .sound(SoundType.BONE_BLOCK),
            () -> List.of(ModItems.TRUFFLE_CHOCOLATE.get().getDefaultInstance()),
            Block.box(1.5, 0 ,1.5, 14.5, 8, 14.5)));

    DeferredHolder<Block, Block> MILK_CHOCOLATE = BLOCKS.register("milk_chocolate", () -> new PickableDecorationBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .strength(0.5f, 2f)
                    .sound(SoundType.BONE_BLOCK),
            () -> List.of(ModItems.MILK_CHOCOLATE.get().getDefaultInstance()),
            Block.box(1.5, 0 ,1.5, 14.5, 8, 14.5)));

    DeferredHolder<Block, Block> PRALINE_CHOCOLATE = BLOCKS.register("praline_chocolate", () -> new PickableDecorationBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .strength(0.5f, 2f)
                    .sound(SoundType.BONE_BLOCK),
            () -> List.of(ModItems.PRALINE_CHOCOLATE.get().getDefaultInstance()),
            Block.box(1.5, 0 ,1.5, 14.5, 8, 14.5)));

    DeferredHolder<Block, Block> TRUFFLE_CHOCOLATE_IN_MOLD = BLOCKS.register("truffle_chocolate_in_mold", () -> new ChocolateInMoldBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .sound(SoundType.LANTERN)
                    .strength(1f, 4f),
            ModItems.TRUFFLE_CHOCOLATE));

    DeferredHolder<Block, Block> MILK_CHOCOLATE_IN_MOLD = BLOCKS.register("milk_chocolate_in_mold", () -> new ChocolateInMoldBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .sound(SoundType.LANTERN)
                    .strength(1f, 4f),
            ModItems.MILK_CHOCOLATE));

    DeferredHolder<Block, Block> PRALINE_CHOCOLATE_IN_MOLD = BLOCKS.register("praline_chocolate_in_mold", () -> new ChocolateInMoldBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .sound(SoundType.LANTERN)
                    .strength(1f, 4f),
            ModItems.PRALINE_CHOCOLATE));

    DeferredHolder<Block, Block> OVERSIZED_BOX_OF_CHOCOLATES = BLOCKS.register("oversized_box_of_chocolates", () -> new OversizedBoxOfChocolatesBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .sound(SoundType.BAMBOO_WOOD)
                    .strength(1f, 4f)));

    DeferredHolder<Block, Block> WHITE_PAPER_BLOCK = BLOCKS.register("white_paper_block", () -> new Block(
            BlockBehaviour.Properties.of()
                    .instabreak()
                    .ignitedByLava()
                    .sound(SoundType.METAL)
                    .mapColor(MapColor.SNOW)
                    .instrument(NoteBlockInstrument.BASS)));

    DeferredHolder<Block, Block> BLUE_PAPER_BLOCK = BLOCKS.register("blue_paper_block", () -> new Block(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .instrument(NoteBlockInstrument.BASS)
                    .mapColor(MapColor.COLOR_BLUE)
                    .sound(SoundType.WOOD)
                    .instabreak()));

    DeferredHolder<Block, Block> BLACK_PAPER_BLOCK = BLOCKS.register("black_paper_block", () -> new Block(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .instrument(NoteBlockInstrument.BASS)
                    .mapColor(MapColor.COLOR_BLACK)
                    .sound(SoundType.LILY_PAD)
                    .instabreak()));

    DeferredHolder<Block, Block> RED_PAPER_BLOCK = BLOCKS.register("red_paper_block", () -> new Block(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .instrument(NoteBlockInstrument.BASS)
                    .mapColor(MapColor.COLOR_RED)
                    .sound(SoundType.AMETHYST)
                    .instabreak()
                    .lightLevel(s -> 6)
                    .hasPostProcess((bs, br, bp) -> true)
                    .emissiveRendering((bs, br, bp) -> true)));

    DeferredHolder<Block, Block> YELLOW_PAPER_BLOCK = BLOCKS.register("yellow_paper_block", () -> new Block(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .instrument(NoteBlockInstrument.BASS)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .sound(SoundType.SOUL_SAND)
                    .instabreak()
                    .lightLevel((s) -> 10)));

    DeferredHolder<Block, Block> DEWY_MEMBRANE_BLOCK = BLOCKS.register("dewy_membrane_block", () -> new TransparentBlock(
            BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.HAT)
                    .mapColor(MapColor.COLOR_GREEN)
                    .sound(SoundType.LILY_PAD)
                    .instabreak()
                    .noOcclusion()
                    .isRedstoneConductor(ModBlocks::never)
                    .isSuffocating(ModBlocks::never)
                    .isViewBlocking(ModBlocks::never)));

    DeferredHolder<Block, Block> COTTON_SERGE_BLOCK = BLOCKS.register("cotton_serge_block", () -> new Block(
            BlockBehaviour.Properties.of()
                    .ignitedByLava().
                    instrument(NoteBlockInstrument.BASS)
                    .mapColor(MapColor.SNOW)
                    .sound(SoundType.SNOW)
                    .instabreak()));

    DeferredHolder<Block, Block> COFFEE_PASTINACA_SATIVA = BLOCKS.register("coffee_pastinaca_sativa", () -> new CoffeeCropBlock());

    DeferredHolder<Block, Block> COFFEE_PASTINACA_SATIVA_FRUITING_STEM = BLOCKS.register("coffee_pastinaca_sativa_fruiting_stem", () -> new CoffeeFruitingStemBlock(
            BlockBehaviour.Properties.of()
                    .instabreak()
                    .replaceable()
                    .noCollission()
                    .ignitedByLava()
                    .sound(SoundType.LILY_PAD)
                    .pushReaction(PushReaction.DESTROY),
            Block.box(0, 0, 0, 16, 16, 16)));

    DeferredHolder<Block, Block> COFFEE_PASTINACA_SATIVA_CORE = BLOCKS.register("coffee_pastinaca_sativa_core", () -> new Block(
            BlockBehaviour.Properties.of()
                    .forceSolidOn()
                    .ignitedByLava()
                    .strength(2f, 10f)));

    DeferredHolder<Block, Block> COFFEE_PASTINACA_SATIVA_RIM = BLOCKS.register("coffee_pastinaca_sativa_rim", ()-> new HorizontalPairDecorationBlock(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .strength(2f, 10f),
            Block.box(0, 0, 0, 8, 16, 16),
            Block.box(0, 0, 0, 8, 16, 8)));

    DeferredHolder<Block, Block> COFFEE_PASTINACA_SATIVA_FLOWERS = BLOCKS.register("coffee_pastinaca_sativa_flowers", () -> new CoffeeFlowersBlock(
            BlockBehaviour.Properties.of()
                    .instabreak()
                    .replaceable()
                    .noCollission()
                    .ignitedByLava()
                    .sound(SoundType.LILY_PAD)
                    .pushReaction(PushReaction.DESTROY)));

    DeferredHolder<Block, Block> MINI_PALM_TREE = BLOCKS.register("mini_palm_tree", () -> new MiniPalmTreeBlock(
            BlockBehaviour.Properties.of()
                    .instabreak()
                    .randomTicks()
                    .noOcclusion()
                    .noCollission()
                    .ignitedByLava()
                    .sound(SoundType.GRASS)
                    .mapColor(MapColor.COLOR_GREEN),
            TemplateSaplingBlock.Entry.of(PaperKiteManor.modLoc("palm_tree_a"), 12, 0),
            TemplateSaplingBlock.Entry.of(PaperKiteManor.modLoc("palm_tree_b"), 16, 0),
            TemplateSaplingBlock.Entry.of(PaperKiteManor.modLoc("palm_tree_c"), 18, 0),
            TemplateSaplingBlock.Entry.of(PaperKiteManor.modLoc("palm_tree_d"), 20, 0),
            TemplateSaplingBlock.Entry.of(PaperKiteManor.modLoc("palm_tree_e"), 22, 0),
            TemplateSaplingBlock.Entry.of(PaperKiteManor.modLoc("palm_tree_f"), 23, 0)));

    DeferredHolder<Block, Block> PALM_TREE_CROWN = BLOCKS.register("palm_tree_crown", () -> new SimpleDecorationBlock(
            BlockBehaviour.Properties.of()
                    .instabreak()
                    .noOcclusion()
                    .noCollission()
                    .ignitedByLava()
                    .mapColor(MapColor.PLANT)
                    .sound(SoundType.AZALEA_LEAVES)
                    .instrument(NoteBlockInstrument.BASS),
            Block.box(-16, -16, -16, 16, 32, 16)));

    DeferredHolder<Block, Block> PALM_TREE_TOP = BLOCKS.register("palm_tree_top", () -> new Block(
            BlockBehaviour.Properties.of()
                    .instabreak()
                    .noOcclusion()
                    .ignitedByLava()
                    .sound(SoundType.WOOD)
                    .mapColor(MapColor.PLANT)
                    .instrument(NoteBlockInstrument.BASS)));

    DeferredHolder<Block, Block> PALM_TREE_TRUNK_TOP = BLOCKS.register("palm_tree_trunk_top", () -> new Block(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .ignitedByLava()
                    .sound(SoundType.WOOD)
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2f, 10f)));

    DeferredHolder<Block, Block> PALM_TREE_TRUNK = BLOCKS.register("palm_tree_trunk", () -> new WaterloggedDecorationBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .ignitedByLava()
                    .sound(SoundType.WOOD)
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2f, 10f),
            Block.box(3, 0, 3, 13, 16, 13)));

    DeferredHolder<Block, Block> ROUGH_PALM_TREE_TRUNK = BLOCKS.register("rough_palm_tree_trunk", () -> new WaterloggedDecorationBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .ignitedByLava()
                    .sound(SoundType.WOOD)
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2f, 10f),
            Block.box(2, 0, 2, 14, 16, 14)));

    DeferredHolder<Block, Block> UMBRELLA_CASHEW = BLOCKS.register("umbrella_cashew", () -> new UmbrellaCashewBlock());

    DeferredHolder<Block, Block> MINI_CANOPY_TREE = BLOCKS.register("mini_canopy_tree", () -> new TemplateSaplingBlock(
            BlockBehaviour.Properties.of()
                    .randomTicks()
                    .noOcclusion()
                    .noCollission()
                    .ignitedByLava()
                    .sound(SoundType.GRASS)
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(0.5f, 10f),
            TemplateSaplingBlock.Entry.of(PaperKiteManor.modLoc("canopy_tree_a"), 36, 1),
            TemplateSaplingBlock.Entry.of(PaperKiteManor.modLoc("canopy_tree_b"), 37, 1),
            TemplateSaplingBlock.Entry.of(PaperKiteManor.modLoc("canopy_tree_c"), 34, 1),
            TemplateSaplingBlock.Entry.of(PaperKiteManor.modLoc("canopy_tree_d"), 34, 1),
            TemplateSaplingBlock.Entry.of(PaperKiteManor.modLoc("canopy_tree_e"), 30, 1),
            TemplateSaplingBlock.Entry.of(PaperKiteManor.modLoc("canopy_tree_f"), 29, 1)));

    DeferredHolder<Block, Block> CANOPY_TREE_LIMB = BLOCKS.register("canopy_tree_limb", () -> new RotatedPillarBlock(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .sound(SoundType.WOOD)
                    .strength(2.0F)
                    .mapColor(MapColor.COLOR_BROWN)
                    .instrument(NoteBlockInstrument.BASS)));

    DeferredHolder<Block, Block> CANOPY_TREE_FOLIAGE = BLOCKS.register("canopy_tree_foliage", () -> new CanopyFoliageBlock(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .mapColor(MapColor.PLANT)
                    .sound(SoundType.AZALEA_LEAVES)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(0.5f, 0.2f)));

    DeferredHolder<Block, Block> CANOPY_TREE_FERN = BLOCKS.register("canopy_tree_fern", () -> new CanopyFernBlock(
            BlockBehaviour.Properties.of()
                    .sound(SoundType.MOSS)
                    .strength(0.1F)
                    .mapColor(MapColor.COLOR_GREEN)
                    .pushReaction(PushReaction.DESTROY)));

    DeferredHolder<Block, Block> CANOPY_TREE_TRUNK = BLOCKS.register("canopy_tree_trunk", () -> new SimpleDecorationBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .ignitedByLava()
                    .sound(SoundType.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2f, 10f),
            Block.box(0, 0, 4, 12, 16, 16)));

    DeferredHolder<Block, Block> CANOPY_TREE_MUSHROOM = BLOCKS.register("canopy_tree_mushroom", () -> new CustomShapeBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .ignitedByLava()
                    .sound(SoundType.SHROOMLIGHT)
                    .lightLevel(s -> 5)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(0.5f, 0.2f),
            Shapes.or(Block.box(-4, 8, -4, 20, 16, 20), Block.box(-10, 0, -10, 26, 8, 26))));

    DeferredHolder<Block, Block> CANOPY_TREE_DROOPING_ROOT = BLOCKS.register("canopy_tree_drooping_root", () -> new Block(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .sound(SoundType.WOOD)
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(0.5f, 10f)));


    DeferredHolder<Block, Block> DIRT_HOLE = BLOCKS.register("dirt_hole", () -> new DirtHoleBlock());

    DeferredHolder<Block, Block> KAZI_LUCKY_CAT = BLOCKS.register("kazi_lucky_cat", () -> new KaziLuckyCatBlock());

    DeferredHolder<Block, Block> TRAY_BLOCK = BLOCKS.register("tray", () -> new VariantDecorationBlock(
            BlockBehaviour.Properties.of()
                    .strength(0.5f, 10f)
                    .noOcclusion()
                    .noLootTable(),
            Block.box(0, 0, 0, 16, 2, 16), 2));

    DeferredHolder<Block, Block> WINE_AROMA_RED_WALLPAPER_WALL = BLOCKS.register("wine_aroma_red_wallpaper_wall", () -> new Block(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .instrument(NoteBlockInstrument.BASS)
                    .mapColor(MapColor.COLOR_RED)
                    .sound(SoundType.WOOD)
                    .strength(2f, 6f)));

    DeferredHolder<Block, Block> WINE_AROMA_BLUE_WALLPAPER_WALL = BLOCKS.register("wine_aroma_blue_wallpaper_wall", () -> new Block(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .instrument(NoteBlockInstrument.BASS)
                    .mapColor(MapColor.COLOR_BLUE)
                    .sound(SoundType.WOOD)
                    .strength(2f, 6f)));

    DeferredHolder<Block, Block> BLACK_AND_WHITE_CHECKER_BOARD_TILE = BLOCKS.register("black_and_white_checker_board_tile", () -> new Block(
            BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.COLOR_BLACK).sound(SoundType.STONE)
                    .strength(3f, 15f)
                    .requiresCorrectToolForDrops()));

    DeferredHolder<Block, Block> BLUE_AND_WHITE_CHECKER_BOARD_TILE = BLOCKS.register("blue_and_white_checker_board_tile", () -> new Block(
            BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .sound(SoundType.STONE).strength(3f, 15f)
                    .requiresCorrectToolForDrops()));

    DeferredHolder<Block, Block> UNDERGROUND_WALLPAPER_WALL = BLOCKS.register("underground_wallpaper_wall", () -> new Block(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .instrument(NoteBlockInstrument.BASS)
                    .mapColor(MapColor.COLOR_GREEN).sound(SoundType.WOOD)
                    .strength(2f, 3f)));

    DeferredHolder<Block, Block> RUSTIC_BLUE_WALLPAPER_WALL = BLOCKS.register("rustic_blue_wallpaper_wall", () -> new Block(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .instrument(NoteBlockInstrument.BASS)
                    .mapColor(MapColor.COLOR_BLUE).sound(SoundType.WOOD)
                    .strength(2f, 3f)));

    DeferredHolder<Block, Block> EMERALD_BLUE_EARTH_TILE = BLOCKS.register("emerald_blue_earth_tile", () -> new Block(
            BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.STONE)
                    .strength(1.5f, 10f)
                    .requiresCorrectToolForDrops()));

    DeferredHolder<Block, Block> UNDERGROUND_PANELLING = BLOCKS.register("underground_panelling", () -> new HorizontalDecorationBlock(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .instrument(NoteBlockInstrument.BASS)
                    .mapColor(MapColor.WOOD)
                    .sound(SoundType.WOOD)
                    .strength(2f, 10f)
                    .noOcclusion(),
            Block.box(0, 0, 1, 16, 16, 16)));

    DeferredHolder<Block, Block> RUSTIC_PANELLING = BLOCKS.register("rustic_panelling", () -> new HorizontalDecorationBlock(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)
                    .strength(1f, 3f),
            Block.box(0, 0, 1, 16, 16, 16)));

    DeferredHolder<Block, Block> UNDERGROUND_DOOR_FRAMES = BLOCKS.register("underground_door_frames", () -> new SimpleDecorationBlock(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .instrument(NoteBlockInstrument.BASS)
                    .mapColor(MapColor.WOOD)
                    .sound(SoundType.WOOD)
                    .strength(1f, 3f)
                    .noCollission()
                    .noOcclusion(),
            Block.box(-7, 8, 12, 23, 32, 16)));

    DeferredHolder<Block, Block> STAR_EMBELLISHED_CEILING = BLOCKS.register("star_embellished_ceiling", () -> new StarEmbellishedCeilingBlock(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)
                    .strength(2f, 10f)
                    .noOcclusion()));

    DeferredHolder<Block, Block> ROSES_IN_WATER_BOTTLE = BLOCKS.register("roses_in_water_bottle", () -> new RosesInWaterBottleBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
                    .sound(SoundType.GLASS),
            Block.box(5.5, 0, 5.5, 10.5, 16, 10.5),
            Block.box(0, 0, 0, 16, 8, 16)));

    DeferredHolder<Block, Block> KNITTED_LEOPARD_RUG = BLOCKS.register("knitted_leopard_rug", () -> new KnittedLeopardRugBlock(
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .sound(SoundType.SNOW)
                    .strength(0.5f, 10f)
                    .noCollission()
                    .noOcclusion(),
            Block.box(-16, 0, -16, 32, 0.5, 24)));

    DeferredHolder<Block, Block> FOAM_BOX_WITH_DIRT = BLOCKS.register("foam_box_with_dirt", () -> new FoamPlanterBlock(
            BlockBehaviour.Properties.of()
                    .sound(SoundType.SNOW)
                    .strength(0.5f)
                    .noOcclusion()));

    DeferredHolder<Block, Block> LOUD_BUTTON = BLOCKS.register("loud_button", () -> new LoudButtonBlock());

    DeferredHolder<Block, Block> GIFT_FROM_KAZI_MANOR = BLOCKS.register("gift_from_kazi_manor", () -> new AnimatedDecorationBlock(
                    BlockBehaviour.Properties.of()
                            .noOcclusion()
                            .sound(SoundType.SNOW)
                            .strength(1f, 5f),
                    Block.box(2, 0, 2, 14, 10, 14)));

    DeferredHolder<Block, Block> KEY_UNDER_THE_LAKE = BLOCKS.register("key_under_the_lake", () -> new AnimatedDecorationBlock(
                    BlockBehaviour.Properties.of()
                            .noOcclusion()
                            .sound(SoundType.METAL)
                            .strength(1f, 5f),
                    Block.box(1, 0, 1, 15, 7, 15)));

    DeferredHolder<Block, Block> LOW_CABINET_WITH_TABLECLOTH = BLOCKS.register("low_cabinet_with_tablecloth", () -> new AnimatedDecorationBlock(
                    BlockBehaviour.Properties.of()
                            .noOcclusion()
                            .sound(SoundType.WOOD)
                            .mapColor(MapColor.COLOR_RED)
                            .strength(2f, 10f),
                    Block.box(0, 0, 0, 16, 15, 16)));

    DeferredHolder<Block, Block> WOODEN_BARREL_BOOKSHELF = BLOCKS.register("wooden_barrel_bookshelf", () -> new WoodenBarrelBookshelfBlock(
                    BlockBehaviour.Properties.of()
                            .noOcclusion()
                            .sound(SoundType.WOOD)
                            .mapColor(MapColor.COLOR_BROWN)
                            .strength(2f, 10f),
                    Block.box(0, 0, 0, 14, 16, 16)));

    DeferredHolder<Block, Block> WOODWORKING_TABLE = BLOCKS.register("woodworking_table", () -> new WoodworkingTableBlock(
                    BlockBehaviour.Properties.of()
                            .noOcclusion()
                            .sound(SoundType.WOOD)
                            .mapColor(MapColor.COLOR_BROWN)
                            .strength(2f, 10f),
                    Block.box(1, 0, 0, 16, 16, 16),
                    Block.box(0, 0, 0, 15, 16, 16)));

    DeferredHolder<Block, Block> LONG_STORAGE_TABLE = BLOCKS.register("long_storage_table", () -> new LongStorageTableBlock(
                    BlockBehaviour.Properties.of()
                            .noOcclusion()
                            .sound(SoundType.WOOD)
                            .mapColor(MapColor.COLOR_BROWN)
                            .strength(2f, 10f),
                    Block.box(1, 0, 0, 16, 15, 16),
                    Block.box(0, 0, 0, 16, 15, 16),
                    Block.box(0, 0, 0, 15, 15, 16)));

    DeferredHolder<Block, Block> EDGED_CHALKBOARD = BLOCKS.register("edged_chalkboard", () -> new AnimatedWallPanelBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .sound(SoundType.WOOD)
                    .strength(2f, 10f),
            Block.box(0, 0, 13, 16, 16, 16)));

    DeferredHolder<Block, Block> CUPBOARD = BLOCKS.register("cupboard", () -> new WallPanelBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .ignitedByLava()
                    .sound(SoundType.WOOD)
                    .mapColor(MapColor.COLOR_BROWN)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2f, 10f),
            Block.box(0, 0, 12, 16, 16, 16)));

    DeferredHolder<Block, Block> FIREPLACE_DECORATION = BLOCKS.register("fireplace_decoration", () -> new WallPanelBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .sound(SoundType.WOOD)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .strength(3f, 15f),
            Block.box(0, 0, 9, 15, 16, 16),
            Block.box(0, 0, 0, 0, 0, 0),
            Block.box(1, 0, 9, 16, 16, 16),
            Shapes.or(Block.box(0, 0, 9, 15, 16, 16), Block.box(0, 10, 2, 16, 16, 16)),
            Shapes.or(Block.box(0, 0, 9, 16, 16, 16), Block.box(0, 10, 2, 16, 16, 16)),
            Shapes.or(Block.box(1, 0, 9, 16, 16, 16), Block.box(0, 10, 2, 16, 16, 16))));

    DeferredHolder<Block, Block> OLD_ORGAN = BLOCKS.register("old_organ", () -> new OldOrganBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .sound(SoundType.WOOD)
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(1f, 10f),
            Block.box(0, 0, 4, 16, 16, 16)));

    DeferredHolder<Block, Block> LARGE_DINING_TABLE = BLOCKS.register("large_dining_table", () -> new LargeDiningTableBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .ignitedByLava()
                    .sound(SoundType.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2f, 10f),
            Block.box(0, 0, 0, 16, 15, 16)));

    DeferredHolder<Block, Block> RED_VELVET_CHAISE_LONGUE = BLOCKS.register("red_velvet_chaise_longue", () -> new RedVelvetChaiseLongueBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .ignitedByLava()
                    .sound(SoundType.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(1f, 10f)));

    DeferredHolder<Block, Block> PAINTING_NO1_BUNNY_MAID = BLOCKS.register("painting_no_1_bunny_maid", () -> new LargePaintingBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .sound(SoundType.WOOD)
                    .strength(1f, 4f),
            Block.box(0, 0, 14, 9, 16, 16),
            Block.box(0, 0, 14, 16, 16, 16),
            Block.box(7, 0, 14, 16, 16, 16),
            Block.box(0, 0, 14, 9, 16, 16),
            Block.box(0, 0, 14, 16, 16, 16),
            Block.box(7, 0, 14, 16, 16, 16),
            Block.box(0, 0, 14, 9, 16, 16),
            Block.box(0, 0, 14, 16, 16, 16),
            Block.box(7, 0, 14, 16, 16, 16)
    ));

    DeferredHolder<Block, Block> PAINTING_NO2_AOAO = BLOCKS.register("painting_no_2_aoao", () -> new LargePaintingBlock(
            BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .sound(SoundType.WOOD)
                    .strength(1f, 4f),
            Block.box(0, 6, 14, 10, 16, 16),
            Block.box(0, 6, 14, 16, 16, 16),
            Block.box(6, 6, 14, 16, 16, 16),
            Block.box(0, 0, 14, 10, 16, 16),
            Block.box(0, 0, 14, 16, 16, 16),
            Block.box(6, 0, 14, 16, 16, 16),
            Block.box(0, 0, 14, 10, 10, 16),
            Block.box(0, 0, 14, 16, 10, 16),
            Block.box(6, 0, 14, 16, 10, 16)
    ));

    DeferredHolder<Block, Block> VODKA = BLOCKS.register("vodka", () -> new Block(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.GLASS).strength(1f, 10f).noOcclusion()));
    DeferredHolder<Block, Block> FIRE_WHISKEY = BLOCKS.register("fire_whiskey", () -> new Block(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.GLASS).strength(1f, 10f).noOcclusion()));

    private static boolean never(BlockState state, BlockGetter getter, BlockPos pos) {
        return false;
    }
}
