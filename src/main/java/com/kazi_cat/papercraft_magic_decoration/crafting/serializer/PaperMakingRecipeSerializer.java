package com.kazi_cat.papercraft_magic_decoration.crafting.serializer;

import com.google.gson.JsonObject;
import com.kazi_cat.papercraft_magic_decoration.crafting.recipe.PaperMakingRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.jetbrains.annotations.Nullable;
import net.minecraft.network.RegistryFriendlyByteBuf;
import com.mojang.serialization.JsonOps;
import com.modporter.generated.papercraft_magic_decoration.compat.LegacyRecipeCodecs;



public class PaperMakingRecipeSerializer implements RecipeSerializer<PaperMakingRecipe> {

    @Override
    public com.mojang.serialization.MapCodec<PaperMakingRecipe> codec() {
        return LegacyRecipeCodecs.codec(this::fromJson, null);
    }

    @Override
    public net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, PaperMakingRecipe> streamCodec() {
        return LegacyRecipeCodecs.streamCodec(this::toNetwork, this::fromNetwork);
    }

    
    public PaperMakingRecipe fromJson(ResourceLocation recipeId, JsonObject json) {
        Ingredient ingredient = Ingredient.CODEC_NONEMPTY.parse(JsonOps.INSTANCE, json.getAsJsonObject("ingredient")).getOrThrow();
        ItemStack result = ItemStack.CODEC.parse(JsonOps.INSTANCE, GsonHelper.getAsJsonObject(json, "result")).getOrThrow();
        return new PaperMakingRecipe(recipeId, ingredient, result);
    }

    @Override
    public @Nullable PaperMakingRecipe fromNetwork(ResourceLocation recipeId, RegistryFriendlyByteBuf buf) {
        Ingredient ingredient = Ingredient.CONTENTS_STREAM_CODEC.decode(buf);
        ItemStack result = ItemStack.OPTIONAL_STREAM_CODEC.decode(buf);
        return new PaperMakingRecipe(recipeId, ingredient, result);
    }

    
    public void toNetwork(RegistryFriendlyByteBuf buf, PaperMakingRecipe recipe) {
        net.minecraft.world.item.crafting.Ingredient.CONTENTS_STREAM_CODEC.encode((net.minecraft.network.RegistryFriendlyByteBuf) (buf), recipe.getIngredient());
        ItemStack.OPTIONAL_STREAM_CODEC.encode(buf, recipe.getResult());
    }
}
