package com.kazi_cat.papercraft_magic_decoration.datagen.builder;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.crafting.recipe.MixologyRecipe;
import net.minecraft.advancements.Criterion;
import net.minecraft.core.NonNullList;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;

public class MixologyBuilder implements RecipeBuilder {
    private static final String NAME = "mixology";

    private final NonNullList<Ingredient> ingredients = NonNullList.withSize(4, Ingredient.EMPTY);
    private int currentIndex;
    private ItemStack result = ItemStack.EMPTY;

    public static MixologyBuilder builder() {
        return new MixologyBuilder();
    }

    public MixologyBuilder addIngredient(ItemLike itemLike) {
        this.ingredients.set(currentIndex, Ingredient.of(itemLike));
        currentIndex++;
        return this;
    }

    public MixologyBuilder addIngredient(TagKey<Item> itemLike) {
        this.ingredients.set(currentIndex, Ingredient.of(itemLike));
        currentIndex++;
        return this;
    }

    public MixologyBuilder setResult(ItemStack itemStack) {
        this.result = itemStack;
        return this;
    }

    public MixologyBuilder setResult(ItemLike itemLike) {
        this.result = new ItemStack(itemLike);
        return this;
    }

    @Override
    public RecipeBuilder unlockedBy(String name, Criterion<?> trigger) {
        return this;
    }

    @Override
    public RecipeBuilder group(@Nullable String groupName) {
        return this;
    }

    @Override
    public Item getResult() { return this.result.getItem(); }

    @Override
    public void save(RecipeOutput output) {
        String path = RecipeBuilder.getDefaultRecipeId(this.getResult()).getPath();
        this.save(output, PaperKiteManor.modLoc(NAME + "/" + path));
    }

    @Override
    public void save(RecipeOutput output, String recipeId) {
        this.save(output, PaperKiteManor.modLoc(NAME + "/" + recipeId));
    }

    @Override
    public void save(RecipeOutput recipeOutput, ResourceLocation id) {
        NonNullList<Ingredient> inputs = NonNullList.create();
        inputs.addAll(this.ingredients);
        recipeOutput.accept(id, new MixologyRecipe(inputs, this.result), null);
    }
}
