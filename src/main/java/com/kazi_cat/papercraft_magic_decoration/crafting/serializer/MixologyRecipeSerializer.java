package com.kazi_cat.papercraft_magic_decoration.crafting.serializer;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.kazi_cat.papercraft_magic_decoration.crafting.recipe.MixologyRecipe;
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



public class MixologyRecipeSerializer implements RecipeSerializer<MixologyRecipe> {

    @Override
    public com.mojang.serialization.MapCodec<MixologyRecipe> codec() {
        return LegacyRecipeCodecs.codec(this::fromJson, null);
    }

    @Override
    public net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, MixologyRecipe> streamCodec() {
        return LegacyRecipeCodecs.streamCodec(this::toNetwork, this::fromNetwork);
    }

    
    public MixologyRecipe fromJson(ResourceLocation recipeId, JsonObject json) {
        JsonArray ingredients = GsonHelper.getAsJsonArray(json, "ingredients");
        NonNullList<Ingredient> inputs = NonNullList.createWithCapacity(4);
        for (JsonElement e : ingredients) {
            inputs.add(Ingredient.CODEC_NONEMPTY.parse(JsonOps.INSTANCE, e).getOrThrow());
        }
        ItemStack result = ItemStack.CODEC.parse(JsonOps.INSTANCE, GsonHelper.getAsJsonObject(json, "result")).getOrThrow();
        return new MixologyRecipe(recipeId, inputs, result);
    }

    @Override
    public @Nullable MixologyRecipe fromNetwork(ResourceLocation recipeId, RegistryFriendlyByteBuf buf) {
        NonNullList<Ingredient> inputs = NonNullList.createWithCapacity(4);
        for (int i = 0; i < 4; i++) {
            inputs.add(Ingredient.CONTENTS_STREAM_CODEC.decode(buf));
        }
        ItemStack result = ItemStack.OPTIONAL_STREAM_CODEC.decode(buf);
        return new MixologyRecipe(recipeId, inputs, result);
    }

    
    public void toNetwork(RegistryFriendlyByteBuf buf, MixologyRecipe recipe) {
        for (int i = 0; i < 4; i++) {
            net.minecraft.world.item.crafting.Ingredient.CONTENTS_STREAM_CODEC.encode((net.minecraft.network.RegistryFriendlyByteBuf) (buf), recipe.getIngredients().get(i));
        }
        ItemStack.OPTIONAL_STREAM_CODEC.encode(buf, recipe.result());
    }
}
