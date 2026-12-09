package com.kazi_cat.papercraft_magic_decoration.crafting.serializer;

import com.google.gson.JsonObject;
import com.kazi_cat.papercraft_magic_decoration.crafting.recipe.PaperCuttingRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.jetbrains.annotations.Nullable;
import net.minecraft.network.RegistryFriendlyByteBuf;
import com.mojang.serialization.JsonOps;
import com.modporter.generated.papercraft_magic_decoration.compat.LegacyRecipeCodecs;



public class PaperCuttingRecipeSerializer implements RecipeSerializer<PaperCuttingRecipe> {

    @Override
    public com.mojang.serialization.MapCodec<PaperCuttingRecipe> codec() {
        return LegacyRecipeCodecs.codec(this::fromJson, null);
    }

    @Override
    public net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, PaperCuttingRecipe> streamCodec() {
        return LegacyRecipeCodecs.streamCodec(this::toNetwork, this::fromNetwork);
    }

    
    public PaperCuttingRecipe fromJson(ResourceLocation recipeId, JsonObject json) {
        Ingredient ingredient = Ingredient.CODEC_NONEMPTY.parse(JsonOps.INSTANCE, json.getAsJsonObject("ingredient")).getOrThrow();
        ItemStack result = ItemStack.CODEC.parse(JsonOps.INSTANCE, GsonHelper.getAsJsonObject(json, "result")).getOrThrow();
        return new PaperCuttingRecipe(recipeId, ingredient, result);
    }

    @Override
    public @Nullable PaperCuttingRecipe fromNetwork(ResourceLocation recipeId, RegistryFriendlyByteBuf buf) {
        Ingredient ingredient = Ingredient.CONTENTS_STREAM_CODEC.decode(buf);
        ItemStack result = ItemStack.OPTIONAL_STREAM_CODEC.decode(buf);
        return new PaperCuttingRecipe(recipeId, ingredient, result);
    }

    
    public void toNetwork(RegistryFriendlyByteBuf buf, PaperCuttingRecipe recipe) {
        net.minecraft.world.item.crafting.Ingredient.CONTENTS_STREAM_CODEC.encode((net.minecraft.network.RegistryFriendlyByteBuf) (buf), recipe.getIngredient());
        ItemStack.OPTIONAL_STREAM_CODEC.encode(buf, recipe.getResult());
    }
}
