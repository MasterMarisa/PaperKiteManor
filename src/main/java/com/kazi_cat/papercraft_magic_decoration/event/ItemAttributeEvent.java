package com.kazi_cat.papercraft_magic_decoration.event;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.init.ModItems;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;

import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber(modid = PaperKiteManor.MOD_ID)
public class ItemAttributeEvent {
    private static final net.minecraft.resources.ResourceLocation ATTACK_DAMAGE_UUID = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(PaperKiteManor.MOD_ID, "attack_damage");
    private static final net.minecraft.resources.ResourceLocation ATTACK_SPEED_UUID = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(PaperKiteManor.MOD_ID, "attack_speed");

    @SubscribeEvent
    static void onItemAttributeModifier(ItemAttributeModifierEvent event) {
        if (event.getItemStack().is(ModItems.SAUSAGE_MACE_WEAPON.get())) {
            event.addModifier(
                    Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(PaperKiteManor.MOD_ID, "papercraft_magic_decoration_attack_damage_modifier"), 7.0, AttributeModifier.Operation.ADD_VALUE),
                    net.minecraft.world.entity.EquipmentSlotGroup.MAINHAND
            );

            event.addModifier(
                    Attributes.ATTACK_SPEED,
                    new AttributeModifier(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(PaperKiteManor.MOD_ID, "papercraft_magic_decoration_weapon_speed_modifier"), -2.8, AttributeModifier.Operation.ADD_VALUE),
                    net.minecraft.world.entity.EquipmentSlotGroup.MAINHAND
            );
        }
    }
}
