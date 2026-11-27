package com.kazi_cat.papercraft_magic_decoration.client.gui;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.entity.trade.Offer;
import com.kazi_cat.papercraft_magic_decoration.inventory.container.LobbyBoyBackpackContainer;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class LobbyBoyBackpackScreen extends AbstractContainerScreen<LobbyBoyBackpackContainer> {
    public static final ResourceLocation backgroundImage = PaperKiteManor.modLoc("textures/screens/lobby_boy_backpack.png");

    private static final String PRICE_KEY = "gui.papercraft_magic_decoration.lobby_boy.price";
    private static final String LIMIT_KEY = "gui.papercraft_magic_decoration.lobby_boy.limit";

    public LobbyBoyBackpackScreen(LobbyBoyBackpackContainer container, Inventory inventory, Component title) {
        super(container, inventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        renderBackground(graphics);
        graphics.blit(backgroundImage, this.leftPos, this.topPos, 0, 0, 176, 166, 176, 166);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        if (this.hoveredSlot instanceof LobbyBoyBackpackContainer.TradeSlot tradeSlot && !tradeSlot.getOffer().isEmpty()) {
            ItemStack stack = tradeSlot.getItem();
            Offer offer = tradeSlot.getOffer();
            List<Component> tooltip = this.getTooltipFromContainerItem(stack);
            tooltip.add(Component.translatable(PRICE_KEY, offer.price()).withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable(LIMIT_KEY, offer.limit()).withStyle(ChatFormatting.GOLD));
            graphics.renderTooltip(this.font, tooltip, stack.getTooltipImage(), stack, mouseX, mouseY);
        } else {
            this.renderTooltip(graphics, mouseX, mouseY);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {}
}
