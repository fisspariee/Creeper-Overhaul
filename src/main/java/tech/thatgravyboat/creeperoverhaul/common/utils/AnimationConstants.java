package tech.thatgravyboat.creeperoverhaul.common.utils;

import software.bernie.geckolib.animation.RawAnimation;

public final class AnimationConstants {

    public static final String WALK_NAME = "animation.creeper.walk";
    public static final String IDLE_NAME = "animation.creeper.idle";
    public static final String ATTACK_NAME = "animation.creeper.attack";
    public static final String FLOP_NAME = "animation.creeper.flop";
    public static final String SWIM_NAME = "animation.creeper.swim";

    public static final RawAnimation WALK = RawAnimation.begin().thenLoop(WALK_NAME);
    public static final RawAnimation IDLE = RawAnimation.begin().thenLoop(IDLE_NAME);
    public static final RawAnimation ATTACK = RawAnimation.begin().thenPlay(ATTACK_NAME);
    public static final RawAnimation FLOP = RawAnimation.begin().thenLoop(FLOP_NAME);
    public static final RawAnimation SWIM = RawAnimation.begin().thenLoop(SWIM_NAME);

}
