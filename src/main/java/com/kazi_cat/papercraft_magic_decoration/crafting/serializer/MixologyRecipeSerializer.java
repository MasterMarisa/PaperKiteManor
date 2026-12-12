package com.kazi_cat.papercraft_magic_decoration.crafting.serializer;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.kazi_cat.papercraft_magic_decoration.crafting.recipe.MixologyRecipe;
import net.minecraft.core.NonNullList;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.network.RegistryFriendlyByteBuf;
import com.mojang.serialization.JsonOps;



public class MixologyRecipeSerializer implements RecipeSerializer<MixologyRecipe> {

    @Override
    public com.mojang.serialization.MapCodec<MixologyRecipe> codec() {
        return RecipeCodecs.codec(this::fromJson, this::toJson);
    }

    @Override
    public net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, MixologyRecipe> streamCodec() {
        return RecipeCodecs.streamCodec(this::toNetwork, this::fromNetwork);
    }


    public void toJson(JsonObject json, MixologyRecipe recipe) {
        JsonArray ingredients = new JsonArray();
        for (Ingredient ingredient : recipe.getIngredients()) {
            ingredients.add(Ingredient.CODEC.encodeStart(JsonOps.INSTANCE, ingredient).getOrThrow());
        }
        json.add("ingredients", ingredients);
        json.add("result", ItemStack.CODEC.encodeStart(JsonOps.INSTANCE, recipe.result()).getOrThrow());
    }

    public MixologyRecipe fromJson(JsonObject json) {
        JsonArray ingredients = GsonHelper.getAsJsonArray(json, "ingredients");
        NonNullList<Ingredient> inputs = NonNullList.createWithCapacity(4);
        for (JsonElement e : ingredients) {
            inputs.add(Ingredient.CODEC_NONEMPTY.parse(JsonOps.INSTANCE, e).getOrThrow());
        }
        ItemStack result = ItemStack.CODEC.parse(JsonOps.INSTANCE, GsonHelper.getAsJsonObject(json, "result")).getOrThrow();
        return new MixologyRecipe(inputs, result);
    }

    public MixologyRecipe fromNetwork(RegistryFriendlyByteBuf buf) {
        NonNullList<Ingredient> inputs = NonNullList.createWithCapacity(4);
        for (int i = 0; i < 4; i++) {
            inputs.add(Ingredient.CONTENTS_STREAM_CODEC.decode(buf));
        }
        ItemStack result = ItemStack.OPTIONAL_STREAM_CODEC.decode(buf);
        return new MixologyRecipe(inputs, result);
    }


    public void toNetwork(RegistryFriendlyByteBuf buf, MixologyRecipe recipe) {
        for (int i = 0; i < 4; i++) {
            net.minecraft.world.item.crafting.Ingredient.CONTENTS_STREAM_CODEC.encode((net.minecraft.network.RegistryFriendlyByteBuf) (buf), recipe.getIngredients().get(i));
        }
        ItemStack.OPTIONAL_STREAM_CODEC.encode(buf, recipe.result());
    }
}
