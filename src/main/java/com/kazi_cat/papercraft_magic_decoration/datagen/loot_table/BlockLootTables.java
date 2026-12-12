package com.kazi_cat.papercraft_magic_decoration.datagen.loot_table;

import com.kazi_cat.papercraft_magic_decoration.api.block.SmeltableBlock;
import com.kazi_cat.papercraft_magic_decoration.block.food.ChocolateInMoldBlock;
import com.kazi_cat.papercraft_magic_decoration.init.ModBlocks;
import com.kazi_cat.papercraft_magic_decoration.init.ModItems;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.ExplosionCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.core.HolderLookup;


public class BlockLootTables extends BlockLootSubProvider {
    public final Set<Block> knownBlocks = new HashSet<>();

    public BlockLootTables(HolderLookup.Provider registries) {
		super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
	}

    @Override
    public void generate() {
        dropSelf(ModBlocks.TRUFFLE_CHOCOLATE.get());
        dropSelf(ModBlocks.MILK_CHOCOLATE.get());
        dropSelf(ModBlocks.PRALINE_CHOCOLATE.get());
        dropSelf(ModBlocks.WHITE_PAPER_BLOCK.get());
        dropSelf(ModBlocks.BLUE_PAPER_BLOCK.get());
        dropSelf(ModBlocks.BLACK_PAPER_BLOCK.get());
        dropSelf(ModBlocks.RED_PAPER_BLOCK.get());
        dropSelf(ModBlocks.YELLOW_PAPER_BLOCK.get());
        dropSelf(ModBlocks.DEWY_MEMBRANE_BLOCK.get());
        dropSelf(ModBlocks.COTTON_SERGE_BLOCK.get());
        dropSelf(ModBlocks.BUCKET_OF_FRIED_CHICKEN.get());
        dropSelf(ModBlocks.BOTTLE_OF_BLAZE_WHISKEY.get());
        dropSelf(ModBlocks.BOTTLE_OF_FERRY_WHISKEY.get());
        dropSelf(ModBlocks.BOTTLE_OF_FLY_WHISKEY.get());
        dropSelf(ModBlocks.BOTTLE_OF_LAND_NO1.get());
        dropSelf(ModBlocks.BOTTLE_OF_LUCKY_CACTUS.get());
        dropSelf(ModBlocks.BOTTLE_OF_POISON_RUM.get());
        dropSelf(ModBlocks.PAPER_CUTTING_TABLE.get());
        dropSelf(ModBlocks.COPPER_BARTENDER.get());
        dropSelf(ModBlocks.KAZI_LUCKY_CAT.get());
        dropSelf(ModBlocks.COPPER_STILL.get());
        dropSelf(ModBlocks.SPORES_COLLECTION_PLATE.get());
        dropSelf(ModBlocks.MOCHA_POT.get());
        dropSelf(ModBlocks.MINI_PALM_TREE.get());
        dropSelf(ModBlocks.PALM_TREE_CROWN.get());
        dropSelf(ModBlocks.PALM_TREE_TRUNK.get());
        dropSelf(ModBlocks.PALM_TREE_TOP.get());
        dropSelf(ModBlocks.PALM_TREE_TRUNK_TOP.get());
        dropSelf(ModBlocks.ROUGH_PALM_TREE_TRUNK.get());
        dropSelf(ModBlocks.UMBRELLA_CASHEW.get());
        dropSelf(ModBlocks.MINI_CANOPY_TREE.get());
        dropSelf(ModBlocks.CANOPY_TREE_DROOPING_ROOT.get());
        dropSelf(ModBlocks.CANOPY_TREE_FERN.get());
        dropSelf(ModBlocks.CANOPY_TREE_FOLIAGE.get());
        dropSelf(ModBlocks.CANOPY_TREE_MUSHROOM.get());
        dropSelf(ModBlocks.CANOPY_TREE_TRUNK.get());
        dropSelf(ModBlocks.CANOPY_TREE_LIMB.get());
        dropSelf(ModBlocks.WINE_AROMA_RED_WALLPAPER_WALL.get());
        dropSelf(ModBlocks.WINE_AROMA_BLUE_WALLPAPER_WALL.get());
        dropSelf(ModBlocks.BLACK_AND_WHITE_CHECKER_BOARD_TILE.get());
        dropSelf(ModBlocks.BLUE_AND_WHITE_CHECKER_BOARD_TILE.get());
        dropSelf(ModBlocks.UNDERGROUND_WALLPAPER_WALL.get());
        dropSelf(ModBlocks.RUSTIC_BLUE_WALLPAPER_WALL.get());
        dropSelf(ModBlocks.EMERALD_BLUE_EARTH_TILE.get());
        dropSelf(ModBlocks.UNDERGROUND_PANELLING.get());
        dropSelf(ModBlocks.RUSTIC_PANELLING.get());
        dropSelf(ModBlocks.UNDERGROUND_DOOR_FRAMES.get());
        dropSelf(ModBlocks.ROSES_IN_WATER_BOTTLE.get());
        dropSelf(ModBlocks.STAR_EMBELLISHED_CEILING.get());
        dropSelf(ModBlocks.KNITTED_LEOPARD_RUG.get());
        dropSelf(ModBlocks.FOAM_BOX_WITH_DIRT.get());
        dropSelf(ModBlocks.LOUD_BUTTON.get());
        dropSelf(ModBlocks.GIFT_FROM_KAZI_MANOR.get());
        dropSelf(ModBlocks.KEY_UNDER_THE_LAKE.get());
        dropSelf(ModBlocks.LOW_CABINET_WITH_TABLECLOTH.get());
        dropSelf(ModBlocks.WOODEN_BARREL_BOOKSHELF.get());
        dropSelf(ModBlocks.WOODWORKING_TABLE.get());
        dropSelf(ModBlocks.LONG_STORAGE_TABLE.get());
        dropSelf(ModBlocks.EDGED_CHALKBOARD.get());
        dropSelf(ModBlocks.CUPBOARD.get());
        dropSelf(ModBlocks.FIREPLACE_DECORATION.get());
        dropSelf(ModBlocks.OLD_ORGAN.get());
        dropSelf(ModBlocks.LARGE_DINING_TABLE.get());
        dropSelf(ModBlocks.RED_VELVET_CHAISE_LONGUE.get());
        dropSelf(ModBlocks.PAINTING_NO1_BUNNY_MAID.get());
        dropSelf(ModBlocks.PAINTING_NO2_AOAO.get());

        dropOther(ModBlocks.DIRT_HOLE.get(), Items.DIRT);
        dropOther(ModBlocks.COFFEE_PASTINACA_SATIVA.get(), ModItems.COFFEE_FRUIT.get());
        dropOther(ModBlocks.COFFEE_PASTINACA_SATIVA_CORE.get(), ModItems.COFFEE_PASTINACA_SATIVA_TUBER.get());
        dropOther(ModBlocks.COFFEE_PASTINACA_SATIVA_RIM.get(), ModItems.COFFEE_PASTINACA_SATIVA_TUBER.get());

        dropSmeltable(ModBlocks.SAUSAGE_MACE_WEAPON_BLOCK.get(), List.of(ModItems.RAW_SAUSAGE_MACE_WEAPON.get()), List.of(ModItems.SAUSAGE_MACE_WEAPON.get()));
        dropSmeltable(ModBlocks.MANGA_MEAT.get(), List.of(ModItems.RAW_MANGA_MEAT.get()), List.of(ModItems.MANGA_MEAT.get()));
        dropSmeltable(ModBlocks.SALMON_HEAD.get(), List.of(Items.SALMON), List.of(ModItems.SMOKED_SALMON_HEAD.get()));
        dropSmeltable(ModBlocks.CHUNKY_SALMON.get(), List.of(ModItems.CHUNKY_SALMON.get()), List.of(ModItems.CHUNKY_SMOKED_SALMON.get()));
        dropSmeltable(ModBlocks.MONSTER_STEAK.get(), List.of(ModItems.MONSTER_STEAK.get()), List.of(ModItems.LARGE_STEAK.get()));

        dropChocolateInMold(ModBlocks.TRUFFLE_CHOCOLATE_IN_MOLD.get());
        dropChocolateInMold(ModBlocks.MILK_CHOCOLATE_IN_MOLD.get());
        dropChocolateInMold(ModBlocks.PRALINE_CHOCOLATE_IN_MOLD.get());
    }

    public void dropSmeltable(Block block, List<ItemLike> rawLoot, List<ItemLike> cookedLoot) {
        ConstantValue exactly = ConstantValue.exactly(1);
        StatePropertiesPredicate.Builder cooked = StatePropertiesPredicate.Builder.properties().hasProperty(SmeltableBlock.COOKED, true);
        LootItemCondition.Builder builder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(block).setProperties(cooked);

        LootTable.Builder lootTable = LootTable.lootTable();
        for (int i = 0; i < cookedLoot.size(); i++) {
            ItemLike cookedItem = cookedLoot.get(i);
            LootPool.Builder rolls = LootPool.lootPool().setRolls(exactly).when(ExplosionCondition.survivesExplosion());
            if (i < rawLoot.size()) {
                ItemLike rawItem = rawLoot.get(i);
                rolls.add(LootItem.lootTableItem(cookedItem).when(builder).otherwise(LootItem.lootTableItem(rawItem)));
            } else {
                rolls.add(LootItem.lootTableItem(cookedItem).when(builder).otherwise(EmptyLootItem.emptyItem()));
            }
            lootTable.withPool(rolls);
        }

        if (cookedLoot.size() < rawLoot.size()) {
            for (int i = cookedLoot.size(); i < rawLoot.size(); i++) {
                ItemLike rawItem = rawLoot.get(i);
                LootPool.Builder rolls = LootPool.lootPool().setRolls(exactly).when(ExplosionCondition.survivesExplosion());
                rolls.add(EmptyLootItem.emptyItem().when(builder).otherwise(LootItem.lootTableItem(rawItem)));
                lootTable.withPool(rolls);
            }
        }

        this.add(block, lootTable);
    }

    public void dropChocolateInMold(Block block) {
        if (!(block instanceof ChocolateInMoldBlock chocolate)) {
            return;
        }
        ConstantValue exactly = ConstantValue.exactly(1);
        StatePropertiesPredicate.Builder melted = StatePropertiesPredicate.Builder.properties().hasProperty(ChocolateInMoldBlock.MELTED, true);
        LootItemCondition.Builder builder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(block).setProperties(melted);

        LootTable.Builder lootTable = LootTable.lootTable();
        LootPool.Builder rolls = LootPool.lootPool().setRolls(exactly).when(ExplosionCondition.survivesExplosion());
        rolls.add(LootItem.lootTableItem(block.asItem()).when(builder).otherwise(LootItem.lootTableItem(chocolate.getChocolate().get())));
        LootPool.Builder rolls1 = LootPool.lootPool().setRolls(exactly).when(ExplosionCondition.survivesExplosion());
        rolls1.add(EmptyLootItem.emptyItem().when(builder).otherwise(LootItem.lootTableItem(Items.BUCKET)));
        lootTable.withPool(rolls);
        lootTable.withPool(rolls1);

        this.add(block, lootTable);
    }

    @Override
    public void add(Block block, LootTable.Builder builder) {
        this.knownBlocks.add(block);
        super.add(block, builder);
    }

    @Override
    public Iterable<Block> getKnownBlocks() {
        return this.knownBlocks;
    }
}
