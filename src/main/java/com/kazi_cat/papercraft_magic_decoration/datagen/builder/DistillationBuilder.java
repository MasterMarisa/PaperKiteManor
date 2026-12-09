package com.kazi_cat.papercraft_magic_decoration.datagen.builder;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.init.ModRecipes;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import org.apache.commons.compress.utils.Lists;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import net.minecraft.advancements.Criterion;
import com.mojang.serialization.JsonOps;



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
        ResourceLocation filePath = PaperKiteManor.modLoc(NAME + "/" + path);
        this.save(output, filePath);
    }

    @Override
    public void save(RecipeOutput output, String recipeId) {
        ResourceLocation filePath = PaperKiteManor.modLoc(NAME + "/" + recipeId);
        this.save(output, filePath);
    }

    @Override
    public void save(RecipeOutput recipeOutput, ResourceLocation id) {
        recipeOutput.accept(new DistillationBuilderFinishedRecipe(id, wineBase, ingredients, result, time));
    }

    public static class DistillationBuilderFinishedRecipe implements RecipeOutput {
        private final ResourceLocation id;
        private final Ingredient wineBase;
        private final List<Ingredient> ingredients;
        private final ItemStack result;
        private final int time;

        public DistillationBuilderFinishedRecipe(ResourceLocation id, Ingredient wineBase, List<Ingredient> ingredients, ItemStack result, int time) {
            this.id = id;
            this.wineBase = wineBase;
            this.ingredients = ingredients;
            this.result = result;
            this.time = time;
        }

        @Override
        public void serializeRecipeData(JsonObject json) {
            json.add("wineBase", net.minecraft.world.item.crafting.Ingredient.CODEC.encodeStart(com.mojang.serialization.JsonOps.INSTANCE, wineBase).getOrThrow());
            JsonArray ingredients = new JsonArray();
            for (Ingredient ingredient : this.ingredients) {
                ingredients.add(net.minecraft.world.item.crafting.Ingredient.CODEC.encodeStart(com.mojang.serialization.JsonOps.INSTANCE, ingredient).getOrThrow());
            }
            json.add("ingredients", ingredients);
            JsonObject resultJson = new JsonObject();
            resultJson.addProperty("item", Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(this.result.getItem())).toString());
            resultJson.addProperty("count", this.result.getCount());
            json.add("result", resultJson);
            json.addProperty("time", time);
        }

        public ResourceLocation getId() {
            return this.id;
        }

        public RecipeSerializer<?> getType() { return ModRecipes.DISTILLATION_SERIALIZER.get(); }

        @Override
        @Nullable
        public JsonObject serializeAdvancement() {
            return null;
        }

        @Override
        @Nullable
        public ResourceLocation getAdvancementId() {
            return null;
        }
    }
}
