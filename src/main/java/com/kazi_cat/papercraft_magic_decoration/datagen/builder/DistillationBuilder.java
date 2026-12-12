package com.kazi_cat.papercraft_magic_decoration.datagen.builder;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.crafting.recipe.DistillationRecipe;
import net.minecraft.advancements.Criterion;
import net.minecraft.core.NonNullList;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import org.apache.commons.compress.utils.Lists;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class DistillationBuilder implements RecipeBuilder {
    private static final String NAME = "distillation";

    private Ingredient wineBase;
    private List<Ingredient> ingredients = Lists.newArrayList();
    private ItemStack result = ItemStack.EMPTY;
    private int time;

    public static DistillationBuilder builder() { return new DistillationBuilder(); }

    public DistillationBuilder setWineBase(Ingredient wineBase) {
        this.wineBase = wineBase;
        return this;
    }

    public DistillationBuilder setIngredients(List<Ingredient> ingredients) {
        this.ingredients = ingredients;
        return this;
    }

    public DistillationBuilder setResult(ItemStack itemStack) {
        this.result = itemStack;
        return this;
    }

    public DistillationBuilder setResult(ItemLike itemLike) {
        this.result = new ItemStack(itemLike);
        return this;
    }

    public DistillationBuilder setTime(int time) {
        this.time = time;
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
        recipeOutput.accept(id, new DistillationRecipe(this.wineBase, inputs, this.result, this.time), null);
    }
}
