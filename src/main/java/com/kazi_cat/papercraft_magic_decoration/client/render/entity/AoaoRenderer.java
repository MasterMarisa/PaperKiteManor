package com.kazi_cat.papercraft_magic_decoration.client.render.entity;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.client.model.EntityGeoModel;
import com.kazi_cat.papercraft_magic_decoration.client.render.entity.layer.EyesGlowLayer;
import com.kazi_cat.papercraft_magic_decoration.entity.AoaoEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class AoaoRenderer extends GeoEntityRenderer<AoaoEntity> {
    @SuppressWarnings("this-escape")
    public AoaoRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new EntityGeoModel<>(
                PaperKiteManor.modLoc("geo/aoao.geo.json"),
                PaperKiteManor.modLoc("textures/entities/aoao.png"),
                PaperKiteManor.modLoc("animations/aoao.animation.json"),
                "head"));
        this.shadowRadius = 0.5f;
        this.addRenderLayer(new EyesGlowLayer<>(this, PaperKiteManor.modLoc("textures/entities/aoao_glow.png")));
    }
}
