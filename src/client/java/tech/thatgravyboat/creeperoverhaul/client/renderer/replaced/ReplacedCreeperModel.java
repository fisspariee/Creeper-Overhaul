package tech.thatgravyboat.creeperoverhaul.client.renderer.replaced;

import net.minecraft.resources.Identifier;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.base.GeoRenderState;
import tech.thatgravyboat.creeperoverhaul.Creepers;
import tech.thatgravyboat.creeperoverhaul.common.entity.ReplacedCreeper;
import tech.thatgravyboat.creeperoverhaul.common.utils.Events;

import java.util.Locale;

public class ReplacedCreeperModel extends GeoModel<ReplacedCreeper> {

    private static final Identifier ANIMATION = Creepers.id("creeper");

    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        if (Creepers.EVENT == Events.NONE) {
            return Creepers.id("plains");
        }
        return Creepers.id("events/" + Creepers.EVENT.name().toLowerCase(Locale.ROOT));
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        if (Creepers.EVENT == Events.NONE) {
            return Creepers.id("textures/entity/plains/plains_creeper.png");
        }
        return Creepers.id("textures/entity/events/" + Creepers.EVENT.name().toLowerCase(Locale.ROOT) + ".png");
    }

    @Override
    public Identifier getAnimationResource(ReplacedCreeper animatable) {
        return ANIMATION;
    }
}
