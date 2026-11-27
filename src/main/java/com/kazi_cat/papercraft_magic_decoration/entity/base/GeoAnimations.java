package com.kazi_cat.papercraft_magic_decoration.entity.base;

import software.bernie.geckolib.core.animation.RawAnimation;

public final class GeoAnimations {
    private GeoAnimations() {}

    public static RawAnimation loop(String name) {
        return RawAnimation.begin().thenLoop(name);
    }

    public static RawAnimation play(String name) {
        return RawAnimation.begin().thenPlay(name);
    }

    public static RawAnimation playThenLoop(String first, String loop) {
        return RawAnimation.begin().thenPlay(first).thenLoop(loop);
    }
}
