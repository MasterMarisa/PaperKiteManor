package com.kazi_cat.papercraft_magic_decoration.crafting.serializer;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.kazi_cat.papercraft_magic_decoration.crafting.recipe.DistillationRecipe;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.jetbrains.annotations.Nullable;
import net.minecraft.network.RegistryFriendlyByteBuf;
import com.mojang.serialization.JsonOps;
import com.modporter.generated.papercraft_magic_decoration.compat.LegacyRecipeCodecs;



public class DistillationRecipeSerializer implements RecipeSerializer<DistillationRecipe> {

    @Override
    public com.mojang.serialization.MapCodec<DistillationRecipe> codec() {
        return LegacyRecipeCodecs.codec(this::fromJson, null);
    }

    @Override
    public net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, DistillationRecipe> streamCodec() {
        return LegacyRecipeCodecs.streamCodec(this::toNetwork, this::fromNetwork);
    }

    
    public DistillationRecipe fromJson(ResourceLocation recipeId, JsonObject json) {
        Ingredient wineBase = Ingredient.CODEC_NONEMPTY.parse(JsonOps.INSTANCE, GsonHelper.getAsJsonObject(json, "wineBase")).getOrThrow();
        JsonArray ingredients = GsonHelper.getAsJsonArray(json, "ingredients");
        NonNullList<Ingredient> inputs = NonNullList.create();
        for (JsonElement e : ingredients) {
            inputs.add(Ingredient.CODEC_NONEMPTY.parse(JsonOps.INSTANCE, e).getOrThrow());
        }
        ItemStack result = ItemStack.CODEC.parse(JsonOps.INSTANCE, GsonHelper.getAsJsonObject(json, "result")).getOrThrow();
        int time = GsonHelper.getAsInt(json, "time");
        return new DistillationRecipe(recipeId, wineBase, inputs, result, time);
    }

    @Override
    public @Nullable DistillationRecipe fromNetwork(ResourceLocation recipeId, RegistryFriendlyByteBuf buf) {
        int time = buf.readInt();
        int ingredientSize = buf.readInt();
        Ingredient wineBase = Ingredient.CONTENTS_STREAM_CODEC.decode(buf);
        NonNullList<Ingredient> ingredients = NonNullList.withSize(ingredientSize, Ingredient.EMPTY);
        for (int i = 0; i < ingredientSize; i++) {
            ingredients.set(i, Ingredient.CONTENTS_STREAM_CODEC.decode(buf));
        }
        ItemStack result = ItemStack.OPTIONAL_STREAM_CODEC.decode(buf);
        return new DistillationRecipe(recipeId, wineBase, ingredients, result, time);
    }

    
    public void toNetwork(RegistryFriendlyByteBuf buf, DistillationRecipe recipe) {
        buf.writeInt(recipe.time());
        buf.writeInt(recipe.getIngredients().size());
        net.minecraft.world.item.crafting.Ingredient.CONTENTS_STREAM_CODEC.encode((net.minecraft.network.RegistryFriendlyByteBuf) (buf), recipe.wineBase());
        recipe.getIngredients().forEach(i -> net.minecraft.world.item.crafting.Ingredient.CONTENTS_STREAM_CODEC.encode((net.minecraft.network.RegistryFriendlyByteBuf) (buf), i));
        ItemStack.OPTIONAL_STREAM_CODEC.encode(buf, recipe.result());
    }
}
