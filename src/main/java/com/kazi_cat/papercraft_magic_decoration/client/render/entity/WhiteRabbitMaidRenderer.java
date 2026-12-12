package com.kazi_cat.papercraft_magic_decoration.client.render.entity;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.client.model.EntityGeoModel;
import com.kazi_cat.papercraft_magic_decoration.client.render.entity.layer.EyesGlowLayer;
import com.kazi_cat.papercraft_magic_decoration.entity.WhiteRabbitMaidEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class WhiteRabbitMaidRenderer extends GeoEntityRenderer<WhiteRabbitMaidEntity> {
    @SuppressWarnings("this-escape")
    public WhiteRabbitMaidRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new EntityGeoModel<>(
                PaperKiteManor.modLoc("geo/white_rabbit_maid.geo.json"),
                PaperKiteManor.modLoc("textures/entities/white_rabbit_maid.png"),
                PaperKiteManor.modLoc("animations/white_rabbit_maid.animation.json"),
                "head"));
        this.shadowRadius = 0.5f;
        this.addRenderLayer(new EyesGlowLayer<>(this, PaperKiteManor.modLoc("textures/entities/white_rabbit_maid_glow.png")));
    }
}
