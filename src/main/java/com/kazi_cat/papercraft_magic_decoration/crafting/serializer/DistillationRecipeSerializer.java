package com.kazi_cat.papercraft_magic_decoration.crafting.serializer;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.kazi_cat.papercraft_magic_decoration.crafting.recipe.DistillationRecipe;
import net.minecraft.core.NonNullList;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.network.RegistryFriendlyByteBuf;
import com.mojang.serialization.JsonOps;



public class DistillationRecipeSerializer implements RecipeSerializer<DistillationRecipe> {

    @Override
    public com.mojang.serialization.MapCodec<DistillationRecipe> codec() {
        return RecipeCodecs.codec(this::fromJson, this::toJson);
    }

    @Override
    public net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, DistillationRecipe> streamCodec() {
        return RecipeCodecs.streamCodec(this::toNetwork, this::fromNetwork);
    }


    public void toJson(JsonObject json, DistillationRecipe recipe) {
        json.add("wineBase", Ingredient.CODEC.encodeStart(JsonOps.INSTANCE, recipe.wineBase()).getOrThrow());
        JsonArray ingredients = new JsonArray();
        for (Ingredient ingredient : recipe.getIngredients()) {
            ingredients.add(Ingredient.CODEC.encodeStart(JsonOps.INSTANCE, ingredient).getOrThrow());
        }
        json.add("ingredients", ingredients);
        json.add("result", ItemStack.CODEC.encodeStart(JsonOps.INSTANCE, recipe.result()).getOrThrow());
        json.addProperty("time", recipe.time());
    }

    public DistillationRecipe fromJson(JsonObject json) {
        Ingredient wineBase = Ingredient.CODEC_NONEMPTY.parse(JsonOps.INSTANCE, GsonHelper.getAsJsonObject(json, "wineBase")).getOrThrow();
        JsonArray ingredients = GsonHelper.getAsJsonArray(json, "ingredients");
        NonNullList<Ingredient> inputs = NonNullList.create();
        for (JsonElement e : ingredients) {
            inputs.add(Ingredient.CODEC_NONEMPTY.parse(JsonOps.INSTANCE, e).getOrThrow());
        }
        ItemStack result = ItemStack.CODEC.parse(JsonOps.INSTANCE, GsonHelper.getAsJsonObject(json, "result")).getOrThrow();
        int time = GsonHelper.getAsInt(json, "time");
        return new DistillationRecipe(wineBase, inputs, result, time);
    }

    public DistillationRecipe fromNetwork(RegistryFriendlyByteBuf buf) {
        int time = buf.readInt();
        int ingredientSize = buf.readInt();
        Ingredient wineBase = Ingredient.CONTENTS_STREAM_CODEC.decode(buf);
        NonNullList<Ingredient> ingredients = NonNullList.withSize(ingredientSize, Ingredient.EMPTY);
        for (int i = 0; i < ingredientSize; i++) {
            ingredients.set(i, Ingredient.CONTENTS_STREAM_CODEC.decode(buf));
        }
        ItemStack result = ItemStack.OPTIONAL_STREAM_CODEC.decode(buf);
        return new DistillationRecipe(wineBase, ingredients, result, time);
    }


    public void toNetwork(RegistryFriendlyByteBuf buf, DistillationRecipe recipe) {
        buf.writeInt(recipe.time());
        buf.writeInt(recipe.getIngredients().size());
        net.minecraft.world.item.crafting.Ingredient.CONTENTS_STREAM_CODEC.encode((net.minecraft.network.RegistryFriendlyByteBuf) (buf), recipe.wineBase());
        recipe.getIngredients().forEach(i -> net.minecraft.world.item.crafting.Ingredient.CONTENTS_STREAM_CODEC.encode((net.minecraft.network.RegistryFriendlyByteBuf) (buf), i));
        ItemStack.OPTIONAL_STREAM_CODEC.encode(buf, recipe.result());
    }
}
