package com.kazi_cat.papercraft_magic_decoration.client.render.entity;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.client.model.EntityGeoModel;
import com.kazi_cat.papercraft_magic_decoration.entity.PaperTigerEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class PaperTigerRenderer extends GeoEntityRenderer<PaperTigerEntity> {
    public PaperTigerRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new EntityGeoModel<>(
                PaperKiteManor.modLoc("geo/paper_tiger.geo.json"),
                PaperKiteManor.modLoc("textures/entities/paper_tiger.png"),
                PaperKiteManor.modLoc("animations/paper_tiger.animation.json")));
        this.shadowRadius = 1f;
    }
}
