package com.kazi_cat.papercraft_magic_decoration.datagen.recipe;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.init.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;

import java.util.Objects;
import java.util.function.Consumer;
import net.minecraft.core.HolderLookup;
import java.util.concurrent.CompletableFuture;



public class SingleItemRecipeProvider extends ModRecipeProvider {
    public SingleItemRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    public void buildRecipes(RecipeOutput consumer) {
        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.KEY_UNDER_THE_LAKE.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.BLACK_AND_WHITE_CHECKER_BOARD_TILE.get(),
                        8)
                .unlockedBy("has_key_under_the_lake", has(ModItems.KEY_UNDER_THE_LAKE.get()))
                .save(consumer, stoneCuttingLoc(ModItems.BLACK_AND_WHITE_CHECKER_BOARD_TILE.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.KEY_UNDER_THE_LAKE.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.BLUE_AND_WHITE_CHECKER_BOARD_TILE.get(),
                        8)
                .unlockedBy("has_key_under_the_lake", has(ModItems.KEY_UNDER_THE_LAKE.get()))
                .save(consumer, stoneCuttingLoc(ModItems.BLUE_AND_WHITE_CHECKER_BOARD_TILE.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.KEY_UNDER_THE_LAKE.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.EMERALD_BLUE_EARTH_TILE.get(),
                        8)
                .unlockedBy("has_key_under_the_lake", has(ModItems.KEY_UNDER_THE_LAKE.get()))
                .save(consumer, stoneCuttingLoc(ModItems.EMERALD_BLUE_EARTH_TILE.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.KEY_UNDER_THE_LAKE.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.WINE_AROMA_RED_WALLPAPER_WALL.get(),
                        8)
                .unlockedBy("has_key_under_the_lake", has(ModItems.KEY_UNDER_THE_LAKE.get()))
                .save(consumer, stoneCuttingLoc(ModItems.WINE_AROMA_RED_WALLPAPER_WALL.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.KEY_UNDER_THE_LAKE.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.WINE_AROMA_BLUE_WALLPAPER_WALL.get(),
                        8)
                .unlockedBy("has_key_under_the_lake", has(ModItems.KEY_UNDER_THE_LAKE.get()))
                .save(consumer, stoneCuttingLoc(ModItems.WINE_AROMA_BLUE_WALLPAPER_WALL.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.KEY_UNDER_THE_LAKE.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.UNDERGROUND_WALLPAPER_WALL.get(),
                        8)
                .unlockedBy("has_key_under_the_lake", has(ModItems.KEY_UNDER_THE_LAKE.get()))
                .save(consumer, stoneCuttingLoc(ModItems.UNDERGROUND_WALLPAPER_WALL.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.KEY_UNDER_THE_LAKE.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.RUSTIC_BLUE_WALLPAPER_WALL.get(),
                        8)
                .unlockedBy("has_key_under_the_lake", has(ModItems.KEY_UNDER_THE_LAKE.get()))
                .save(consumer, stoneCuttingLoc(ModItems.RUSTIC_BLUE_WALLPAPER_WALL.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.KEY_UNDER_THE_LAKE.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.RUSTIC_PANELLING.get(),
                        8)
                .unlockedBy("has_key_under_the_lake", has(ModItems.KEY_UNDER_THE_LAKE.get()))
                .save(consumer, stoneCuttingLoc(ModItems.RUSTIC_PANELLING.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.KEY_UNDER_THE_LAKE.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.UNDERGROUND_PANELLING.get(),
                        8)
                .unlockedBy("has_key_under_the_lake", has(ModItems.KEY_UNDER_THE_LAKE.get()))
                .save(consumer, stoneCuttingLoc(ModItems.UNDERGROUND_PANELLING.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.KEY_UNDER_THE_LAKE.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.UNDERGROUND_DOOR_FRAMES.get(),
                        8)
                .unlockedBy("has_key_under_the_lake", has(ModItems.KEY_UNDER_THE_LAKE.get()))
                .save(consumer, stoneCuttingLoc(ModItems.UNDERGROUND_DOOR_FRAMES.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.KEY_UNDER_THE_LAKE.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.STAR_EMBELLISHED_CEILING.get(),
                        4)
                .unlockedBy("has_key_under_the_lake", has(ModItems.KEY_UNDER_THE_LAKE.get()))
                .save(consumer, stoneCuttingLoc(ModItems.STAR_EMBELLISHED_CEILING.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.GIFT_FROM_KAZI_MANOR.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.KAZI_LUCKY_CAT.get())
                .unlockedBy("has_gift_from_kazi_manor", has(ModItems.GIFT_FROM_KAZI_MANOR.get()))
                .save(consumer, stoneCuttingLoc(ModItems.KAZI_LUCKY_CAT.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.GIFT_FROM_KAZI_MANOR.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.KEY_UNDER_THE_LAKE.get(),
                        8)
                .unlockedBy("has_gift_from_kazi_manor", has(ModItems.GIFT_FROM_KAZI_MANOR.get()))
                .save(consumer, stoneCuttingLoc(ModItems.KEY_UNDER_THE_LAKE.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.GIFT_FROM_KAZI_MANOR.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.LOUD_BUTTON.get(), 4)
                .unlockedBy("has_gift_from_kazi_manor", has(ModItems.GIFT_FROM_KAZI_MANOR.get()))
                .save(consumer, stoneCuttingLoc(ModItems.LOUD_BUTTON.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.GIFT_FROM_KAZI_MANOR.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.ROSES_IN_WATER_BOTTLE.get())
                .unlockedBy("has_gift_from_kazi_manor", has(ModItems.GIFT_FROM_KAZI_MANOR.get()))
                .save(consumer, stoneCuttingLoc(ModItems.ROSES_IN_WATER_BOTTLE.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.GIFT_FROM_KAZI_MANOR.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.KNITTED_LEOPARD_RUG.get(), 2)
                .unlockedBy("has_gift_from_kazi_manor", has(ModItems.GIFT_FROM_KAZI_MANOR.get()))
                .save(consumer, stoneCuttingLoc(ModItems.KNITTED_LEOPARD_RUG.get()));

        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModItems.DARK_COCOA_IN_MOLD.get()),
                        RecipeCategory.FOOD,
                        ModItems.MELTED_DARK_COCOA_IN_MOLD.get(),
                        0.1f,
                        200)
                .unlockedBy("has_dark_cocoa_in_mold", has(ModItems.DARK_COCOA_IN_MOLD.get()))
                .save(consumer, smeltingLoc(ModItems.MELTED_DARK_COCOA_IN_MOLD.get()));

        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModItems.MILK_COCOA_IN_MOLD.get()),
                        RecipeCategory.FOOD,
                        ModItems.MELTED_MILK_COCOA_IN_MOLD.get(),
                        0.1f,
                        200)
                .unlockedBy("has_milk_cocoa_in_mold", has(ModItems.MILK_COCOA_IN_MOLD.get()))
                .save(consumer, smeltingLoc(ModItems.MELTED_MILK_COCOA_IN_MOLD.get()));

        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModItems.PRALINE_COCOA_IN_MOLD.get()),
                        RecipeCategory.FOOD,
                        ModItems.MELTED_PRALINE_COCOA_IN_MOLD.get(),
                        0.1f,
                        200)
                .unlockedBy("has_praline_cocoa_in_mold", has(ModItems.PRALINE_COCOA_IN_MOLD.get()))
                .save(consumer, smeltingLoc(ModItems.MELTED_PRALINE_COCOA_IN_MOLD.get()));

        SingleItemRecipeBuilder.stonecutting(
                Ingredient.of(ModItems.DUSTY_PAINTING.get()),
                RecipeCategory.DECORATIONS,
                ModItems.PAINTING_NO1_BUNNY_MAID.get())
                .unlockedBy("has_dusty_painting", has(ModItems.DUSTY_PAINTING.get()))
                .save(consumer, stoneCuttingLoc(ModItems.PAINTING_NO1_BUNNY_MAID.get()));

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(ModItems.DUSTY_PAINTING.get()),
                        RecipeCategory.DECORATIONS,
                        ModItems.PAINTING_NO2_AOAO.get())
                .unlockedBy("has_dusty_painting", has(ModItems.DUSTY_PAINTING.get()))
                .save(consumer, stoneCuttingLoc(ModItems.PAINTING_NO2_AOAO.get()));
    }

    private ResourceLocation stoneCuttingLoc(Item item) {
        return PaperKiteManor.modLoc("stonecutting/%s".formatted(Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item)).getPath()));
    }

    private ResourceLocation smeltingLoc(Item item) {
        return PaperKiteManor.modLoc("smelting/%s".formatted(Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item)).getPath()));
    }
}
