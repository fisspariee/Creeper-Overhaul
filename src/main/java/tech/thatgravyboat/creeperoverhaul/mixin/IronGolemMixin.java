package tech.thatgravyboat.creeperoverhaul.mixin;

import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.animal.golem.IronGolem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import tech.thatgravyboat.creeperoverhaul.common.entity.base.BaseCreeper;
import tech.thatgravyboat.creeperoverhaul.common.entity.base.PassiveCreeper;

@Mixin(IronGolem.class)
public abstract class IronGolemMixin {

    /**
     * Iron golems ignore creepers by default. Let them attack Creeper Overhaul's
     * melee (non-exploding, non-passive) creepers.
     */
    @ModifyArg(
            method = "registerGoals",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/ai/goal/target/NearestAttackableTargetGoal;<init>(Lnet/minecraft/world/entity/Mob;Ljava/lang/Class;IZZLnet/minecraft/world/entity/ai/targeting/TargetingConditions$Selector;)V",
                    ordinal = 1
            ),
            index = 5
    )
    private TargetingConditions.Selector creeperoverhaul$wrapEnemySelector(TargetingConditions.Selector original) {
        return (entity, level) -> {
            if (entity instanceof BaseCreeper creeper) {
                return !(creeper instanceof PassiveCreeper) && !creeper.canSwell();
            }
            return original != null && original.test(entity, level);
        };
    }
}
