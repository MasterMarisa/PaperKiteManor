package com.kazi_cat.papercraft_magic_decoration.datagen.recipe;

import com.google.common.collect.Lists;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;

import java.util.List;
import java.util.function.Consumer;
import net.minecraft.core.HolderLookup;
import java.util.concurrent.CompletableFuture;



public class ModRecipeGenerator extends ModRecipeProvider {
    private final List<ModRecipeProvider> providers = Lists.newArrayList();

    public ModRecipeGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
        providers.add(new ShapedRecipeProvider(output, lookupProvider));
        providers.add(new ShapelessRecipeProvider(output, lookupProvider));
        providers.add(new SingleItemRecipeProvider(output, lookupProvider));
        providers.add(new PaperMakingRecipeProvider(output, lookupProvider));
        providers.add(new PaperCuttingRecipeProvider(output, lookupProvider));
        providers.add(new MixologyRecipeProvider(output, lookupProvider));
        providers.add(new DistillationRecipeProvider(output, lookupProvider));
    }

    @Override
    public void buildRecipes(RecipeOutput consumer) {
        for (ModRecipeProvider provider : providers) {
            provider.buildRecipes(consumer);
        }
    }
}
