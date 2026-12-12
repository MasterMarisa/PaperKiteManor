package com.kazi_cat.papercraft_magic_decoration.crafting.serializer;

import com.google.gson.JsonObject;
import com.kazi_cat.papercraft_magic_decoration.crafting.recipe.PaperCuttingRecipe;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.network.RegistryFriendlyByteBuf;
import com.mojang.serialization.JsonOps;



public class PaperCuttingRecipeSerializer implements RecipeSerializer<PaperCuttingRecipe> {

    @Override
    public com.mojang.serialization.MapCodec<PaperCuttingRecipe> codec() {
        return RecipeCodecs.codec(this::fromJson, this::toJson);
    }

    @Override
    public net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, PaperCuttingRecipe> streamCodec() {
        return RecipeCodecs.streamCodec(this::toNetwork, this::fromNetwork);
    }


    public void toJson(JsonObject json, PaperCuttingRecipe recipe) {
        json.add("ingredient", Ingredient.CODEC.encodeStart(JsonOps.INSTANCE, recipe.getIngredient()).getOrThrow());
        json.add("result", ItemStack.CODEC.encodeStart(JsonOps.INSTANCE, recipe.getResult()).getOrThrow());
    }

    public PaperCuttingRecipe fromJson(JsonObject json) {
        Ingredient ingredient = Ingredient.CODEC_NONEMPTY.parse(JsonOps.INSTANCE, json.getAsJsonObject("ingredient")).getOrThrow();
        ItemStack result = ItemStack.CODEC.parse(JsonOps.INSTANCE, GsonHelper.getAsJsonObject(json, "result")).getOrThrow();
        return new PaperCuttingRecipe(ingredient, result);
    }

    public PaperCuttingRecipe fromNetwork(RegistryFriendlyByteBuf buf) {
        Ingredient ingredient = Ingredient.CONTENTS_STREAM_CODEC.decode(buf);
        ItemStack result = ItemStack.OPTIONAL_STREAM_CODEC.decode(buf);
        return new PaperCuttingRecipe(ingredient, result);
    }


    public void toNetwork(RegistryFriendlyByteBuf buf, PaperCuttingRecipe recipe) {
        net.minecraft.world.item.crafting.Ingredient.CONTENTS_STREAM_CODEC.encode((net.minecraft.network.RegistryFriendlyByteBuf) (buf), recipe.getIngredient());
        ItemStack.OPTIONAL_STREAM_CODEC.encode(buf, recipe.getResult());
    }
}
