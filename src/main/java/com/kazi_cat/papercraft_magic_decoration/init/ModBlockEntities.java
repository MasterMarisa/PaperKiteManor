package com.kazi_cat.papercraft_magic_decoration.init;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.blockentity.*;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
@SuppressWarnings("DataFlowIssue")
public interface ModBlockEntities {
    DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, PaperKiteManor.MOD_ID);

    DeferredHolder<BlockEntityType<?>, BlockEntityType<SmeltableBlockEntity>> SMELTABLE_BE = BLOCK_ENTITIES.register(
            "smeltable_block", () -> BlockEntityType.Builder
                    .of(SmeltableBlockEntity::new,
                            ModBlocks.SALMON_HEAD.get(),
                            ModBlocks.CHUNKY_SALMON.get(),
                            ModBlocks.MONSTER_STEAK.get()
                    ).build(null));

    DeferredHolder<BlockEntityType<?>, BlockEntityType<AnimatedSmeltableBlockEntity>> ANIMATED_SMELTABLE_BE = BLOCK_ENTITIES.register(
            "animated_smeltable_block", () -> BlockEntityType.Builder
                    .of(AnimatedSmeltableBlockEntity::new,
                            ModBlocks.SAUSAGE_MACE_WEAPON_BLOCK.get(),
                            ModBlocks.MANGA_MEAT.get()
                    ).build(null));

    DeferredHolder<BlockEntityType<?>, BlockEntityType<CopperBartenderBlockEntity>> COPPER_BARTENDER_BE = BLOCK_ENTITIES.register(
            "copper_bartender_block", () -> BlockEntityType.Builder.of(CopperBartenderBlockEntity::new, ModBlocks.COPPER_BARTENDER.get()).build(null));

    DeferredHolder<BlockEntityType<?>, BlockEntityType<CopperStillBlockEntity>> COPPER_STILL_BE = BLOCK_ENTITIES.register(
            "copper_still", () -> BlockEntityType.Builder.of(CopperStillBlockEntity::new, ModBlocks.COPPER_STILL.get()).build(null));

    DeferredHolder<BlockEntityType<?>, BlockEntityType<PaperCuttingTableBlockEntity>> PAPER_CUTTING_TABLE_BE = BLOCK_ENTITIES.register(
            "paper_cutting_table", () -> BlockEntityType.Builder.of(PaperCuttingTableBlockEntity::new, ModBlocks.PAPER_CUTTING_TABLE.get()).build(null));

    DeferredHolder<BlockEntityType<?>, BlockEntityType<MochaPotBlockEntity>> MOCHA_POT_BE = BLOCK_ENTITIES.register(
            "mocha_pot", () -> BlockEntityType.Builder.of(MochaPotBlockEntity::new, ModBlocks.MOCHA_POT.get()).build(null));

    DeferredHolder<BlockEntityType<?>, BlockEntityType<ChocolateInMoldBlockEntity>> CHOCOLATE_IN_MOLD_BE = BLOCK_ENTITIES.register(
            "melted_cocoa_in_mold_be", () -> BlockEntityType.Builder
                    .of(ChocolateInMoldBlockEntity::new,
                            ModBlocks.TRUFFLE_CHOCOLATE_IN_MOLD.get(),
                            ModBlocks.MILK_CHOCOLATE_IN_MOLD.get(),
                            ModBlocks.PRALINE_CHOCOLATE_IN_MOLD.get()
                    ).build(null));

    DeferredHolder<BlockEntityType<?>, BlockEntityType<DirtHoleBlockEntity>> DIRT_HOLE_BE = BLOCK_ENTITIES.register(
            "dirt_hole", () -> BlockEntityType.Builder.of(DirtHoleBlockEntity::new, ModBlocks.DIRT_HOLE.get()).build(null));

    DeferredHolder<BlockEntityType<?>, BlockEntityType<KaziLuckyCatBlockEntity>> KAZI_LUCKY_CAT_BE = BLOCK_ENTITIES.register(
            "kazi_lucky_cat", () -> BlockEntityType.Builder.of(KaziLuckyCatBlockEntity::new, ModBlocks.KAZI_LUCKY_CAT.get()).build(null));

    DeferredHolder<BlockEntityType<?>, BlockEntityType<SimpleAnimatedBlockEntity>> SIMPLE_ANIMATED_BE = BLOCK_ENTITIES.register(
            "simple_animated", () -> BlockEntityType.Builder
                    .of(SimpleAnimatedBlockEntity::new,
                            ModBlocks.LOUD_BUTTON.get(),
                            ModBlocks.GIFT_FROM_KAZI_MANOR.get(),
                            ModBlocks.KEY_UNDER_THE_LAKE.get(),
                            ModBlocks.LOW_CABINET_WITH_TABLECLOTH.get(),
                            ModBlocks.WOODEN_BARREL_BOOKSHELF.get(),
                            ModBlocks.WOODWORKING_TABLE.get(),
                            ModBlocks.LONG_STORAGE_TABLE.get(),
                            ModBlocks.EDGED_CHALKBOARD.get()
                    ).build(null));

    DeferredHolder<BlockEntityType<?>, BlockEntityType<OldOrganBlockEntity>> OLD_ORGAN_BE = BLOCK_ENTITIES.register(
            "old_organ", () -> BlockEntityType.Builder.of(OldOrganBlockEntity::new, ModBlocks.OLD_ORGAN.get()).build(null));
}
