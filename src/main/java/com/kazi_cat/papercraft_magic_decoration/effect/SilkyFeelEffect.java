package com.kazi_cat.papercraft_magic_decoration.effect;

import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class SilkyFeelEffect extends BaseEffect {
    @SuppressWarnings("this-escape")
    public SilkyFeelEffect(int color) {
        super(color);
        this.addAttributeModifier(Attributes.STEP_HEIGHT, net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(com.kazi_cat.papercraft_magic_decoration.PaperKiteManor.MOD_ID, "7641666d_31e7_4b43_95ab_d186054516d1"),
                0.5,
                AttributeModifier.Operation.ADD_VALUE
        );
    }
}
