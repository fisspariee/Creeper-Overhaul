package tech.thatgravyboat.creeperoverhaul.client.renderer.normal;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import software.bernie.geckolib.renderer.base.GeoRenderState;
import software.bernie.geckolib.renderer.base.GeoRenderer;
import software.bernie.geckolib.renderer.base.RenderPassInfo;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;
import tech.thatgravyboat.creeperoverhaul.client.renderer.CreeperDataTickets;
import tech.thatgravyboat.creeperoverhaul.client.renderer.CreeperRenderUtils;
import tech.thatgravyboat.creeperoverhaul.common.entity.base.BaseCreeper;

public class CreeperGlowLayer<E extends BaseCreeper, R extends GeoRenderState> extends GeoRenderLayer<E, Void, R> {

    public CreeperGlowLayer(GeoRenderer<E, Void, R> renderer) {
        super(renderer);
    }

    @Override
    public void submitRenderTask(RenderPassInfo<R> info, SubmitNodeCollector tasks) {
        Identifier texture = info.getGeckolibData(CreeperDataTickets.GLOW_TEXTURE);
        if (texture == null) return;
        float f = info.getOrDefaultGeckolibData(CreeperDataTickets.SWELLING, 0f);
        boolean powered = info.getOrDefaultGeckolibData(CreeperDataTickets.POWERED, false);
        if (f > 0f || powered) {
            if (powered) f = 1f;
            int color = 0xFFFFFF | Mth.ceil(Mth.clamp(f, 0f, 1f) * 240) << 24;
            CreeperRenderUtils.submitOverlayPass(getRenderer(), info, tasks, RenderTypes.breezeEyes(texture), color);
        }
    }
}
