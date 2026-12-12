package com.kazi_cat.papercraft_magic_decoration.crafting.container;

import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.crafting.RecipeInput;

/** Four-slot bartender input, exposed to the 1.21.1 recipe API. */
public class MixologyContainer extends SimpleContainer implements RecipeInput {
    public MixologyContainer() {
        super(4);
    }

    @Override
    public int size() {
        return this.getContainerSize();
    }
}
