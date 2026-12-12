package com.kazi_cat.papercraft_magic_decoration.client.render.entity;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.client.model.EntityGeoModel;
import com.kazi_cat.papercraft_magic_decoration.entity.AirFlowCarpEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class AirFlowCarpRenderer extends GeoEntityRenderer<AirFlowCarpEntity> {
    public AirFlowCarpRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new EntityGeoModel<>(
                PaperKiteManor.modLoc("geo/air_flow_carp.geo.json"),
                PaperKiteManor.modLoc("textures/entities/air_flow_carp.png"),
                PaperKiteManor.modLoc("animations/air_flow_carp.animation.json")));
        this.shadowRadius = 0.5f;
    }
}
