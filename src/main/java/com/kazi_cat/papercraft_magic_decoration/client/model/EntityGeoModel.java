package com.kazi_cat.papercraft_magic_decoration.client.model;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.data.EntityModelData;

public class EntityGeoModel<T extends Entity & GeoAnimatable> extends RecordGeoModel<T> {
    @Nullable
    private final String headBone;

    public EntityGeoModel(ResourceLocation model, ResourceLocation texture, ResourceLocation animation) {
        this(model, texture, animation, null);
    }

    public EntityGeoModel(ResourceLocation model, ResourceLocation texture, ResourceLocation animation,
                          @Nullable String headBone) {
        super(model, texture, animation);
        this.headBone = headBone;
    }

    @Override
    public RenderType getRenderType(T animatable, ResourceLocation texture) {
        return RenderType.entityTranslucent(texture);
    }

    @Override
    public void setCustomAnimations(T animatable, long instanceId, AnimationState<T> animationState) {
        if (this.headBone == null) {
            return;
        }
        CoreGeoBone head = getAnimationProcessor().getBone(this.headBone);
        if (head == null) {
            return;
        }
        EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
        head.setRotX(entityData.headPitch() * Mth.DEG_TO_RAD);
        head.setRotY(entityData.netHeadYaw() * Mth.DEG_TO_RAD);
    }
}
