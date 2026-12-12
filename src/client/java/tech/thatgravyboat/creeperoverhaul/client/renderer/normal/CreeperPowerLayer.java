package tech.thatgravyboat.creeperoverhaul.client.renderer.normal;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import software.bernie.geckolib.renderer.base.GeoRenderState;
import software.bernie.geckolib.renderer.base.GeoRenderer;
import software.bernie.geckolib.renderer.base.RenderPassInfo;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;
import tech.thatgravyboat.creeperoverhaul.client.renderer.CreeperDataTickets;
import tech.thatgravyboat.creeperoverhaul.client.renderer.CreeperRenderUtils;
import tech.thatgravyboat.creeperoverhaul.common.entity.base.BaseCreeper;

public class CreeperPowerLayer<E extends BaseCreeper, R extends GeoRenderState> extends GeoRenderLayer<E, Void, R> {

    public CreeperPowerLayer(GeoRenderer<E, Void, R> renderer) {
        super(renderer);
    }

    @Override
    public void submitRenderTask(RenderPassInfo<R> info, SubmitNodeCollector tasks) {
        if (!info.getOrDefaultGeckolibData(CreeperDataTickets.POWERED, false)) return;
        Identifier texture = info.getGeckolibData(CreeperDataTickets.CHARGED_TEXTURE);
        if (texture == null) return;
        float f = (float) info.renderState().getAnimatableAge();
        float offset = f * 0.005F % 1F;
        CreeperRenderUtils.submitOverlayPass(getRenderer(), info, tasks, RenderTypes.energySwirl(texture, offset, offset), 0xFFFFFFFF);
    }
}
