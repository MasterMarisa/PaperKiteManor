package com.kazi_cat.papercraft_magic_decoration.entity.base;

import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.RawAnimation;

public record AnimationSet(
        RawAnimation idle,
        @Nullable RawAnimation walk,
        @Nullable RawAnimation swim,
        @Nullable RawAnimation fly,
        @Nullable RawAnimation attack,
        @Nullable RawAnimation sitDown,
        @Nullable RawAnimation sit) {

    public static AnimationSet of(String idle) {
        return of(idle, null, null);
    }

    public static AnimationSet of(String idle, @Nullable String walk) {
        return of(idle, walk, null);
    }

    public static AnimationSet of(String idle, @Nullable String walk, @Nullable String swim) {
        return new AnimationSet(
                GeoAnimations.loop(idle),
                loopOrNull(walk),
                loopOrNull(swim),
                null,
                null,
                null,
                null);
    }

    public AnimationSet withFly(String fly) {
        return new AnimationSet(idle, walk, swim, GeoAnimations.loop(fly), attack, sitDown, sit);
    }

    public AnimationSet withAttack(String attack) {
        return new AnimationSet(idle, walk, swim, fly, GeoAnimations.play(attack), sitDown, sit);
    }

    public AnimationSet withSit(String sit) {
        return new AnimationSet(idle, walk, swim, fly, attack, null, GeoAnimations.play(sit));
    }

    public AnimationSet withSit(String sitDown, String sit) {
        return new AnimationSet(
                idle, walk, swim, fly, attack,
                GeoAnimations.playThenLoop(sitDown, sit),
                GeoAnimations.loop(sit));
    }

    @Nullable
    private static RawAnimation loopOrNull(@Nullable String name) {
        return name == null ? null : GeoAnimations.loop(name);
    }
}
