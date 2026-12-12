package tech.thatgravyboat.creeperoverhaul.common.utils;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;
import tech.thatgravyboat.creeperoverhaul.common.config.CreepersConfig;
import tech.thatgravyboat.creeperoverhaul.common.registry.fabric.FabricAttributes;

public class PlatformUtils {

    public static Level.ExplosionInteraction getInteractionForCreeper(ServerLevel level) {
        boolean destroyBlocks = level.getGameRules().get(GameRules.MOB_GRIEFING) && CreepersConfig.destroyBlocks;
        return destroyBlocks ? Level.ExplosionInteraction.MOB : Level.ExplosionInteraction.NONE;
    }

    @Contract(pure = true)
    public static boolean isShears(ItemStack stack) {
        return stack.getItem() instanceof ShearsItem || stack.is(ConventionalItemTags.SHEAR_TOOLS);
    }

    @Contract(pure = true)
    public static boolean isFlintAndSteel(ItemStack stack) {
        return stack.getItem() instanceof FlintAndSteelItem || stack.is(ItemTags.CREEPER_IGNITERS);
    }

    @Nullable
    public static Holder<Attribute> getModAttribute(String name) {
        if ("swim_speed".equals(name)) {
            return FabricAttributes.getSwimSpeed();
        }
        return null;
    }
}
