package com.kazi_cat.papercraft_magic_decoration.client.render.entity;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.client.model.EntityGeoModel;
import com.kazi_cat.papercraft_magic_decoration.client.render.entity.layer.EyesGlowLayer;
import com.kazi_cat.papercraft_magic_decoration.entity.BlackCatLobbyBoyEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class BlackCatLobbyBoyRenderer extends GeoEntityRenderer<BlackCatLobbyBoyEntity> {
    @SuppressWarnings("this-escape")
    public BlackCatLobbyBoyRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new EntityGeoModel<>(
                PaperKiteManor.modLoc("geo/black_cat_lobby_boy.geo.json"),
                PaperKiteManor.modLoc("textures/entities/black_cat_lobby_boy.png"),
                PaperKiteManor.modLoc("animations/black_cat_lobby_boy.animation.json"),
                "head"));
        this.shadowRadius = 0.5f;
        this.addRenderLayer(new EyesGlowLayer<>(this, PaperKiteManor.modLoc("textures/entities/black_cat_lobby_boy_glow.png")));
    }
}
