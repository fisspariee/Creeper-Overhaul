package tech.thatgravyboat.creeperoverhaul.client.renderer;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.renderer.base.GeoRenderState;
import software.bernie.geckolib.renderer.base.GeoRenderer;
import software.bernie.geckolib.renderer.base.RenderPassInfo;

public final class CreeperRenderUtils {

    private CreeperRenderUtils() {}

    /** Same white flashing as vanilla's creeper while it is about to explode. */
    public static float getSwellOverlay(float swelling) {
        return (int) (swelling * 10.0F) % 2 == 0 ? 0.0F : Mth.clamp(swelling, 0.5F, 1.0F);
    }

    /** Scale factors used by vanilla's creeper renderer while it swells: {width, height}. */
    public static float[] getSwellScale(float swelling) {
        float f1 = 1.0F + Mth.sin(swelling * 100.0F) * swelling * 0.01F;
        float f = Mth.clamp(swelling, 0.0F, 1.0F);
        f = f * f;
        f = f * f;
        return new float[] { (1.0F + f * 0.4F) * f1, (1.0F + f * 0.1F) / f1 };
    }

    /**
     * Re-submits the current model with another render type, colour and no hurt overlay.
     */
    public static <R extends GeoRenderState> void submitOverlayPass(GeoRenderer<?, ?, R> renderer, RenderPassInfo<R> info,
                                                                    SubmitNodeCollector tasks, RenderType type, int color) {
        if (!info.willRender()) return;
        R state = info.renderState();
        Integer oldColor = state.getGeckolibData(DataTickets.RENDER_COLOR);
        Integer oldOverlay = state.getGeckolibData(DataTickets.PACKED_OVERLAY);
        state.addGeckolibData(DataTickets.RENDER_COLOR, color);
        state.addGeckolibData(DataTickets.PACKED_OVERLAY, OverlayTexture.NO_OVERLAY);
        try {
            renderer.submitRenderTasks(info, tasks.order(1), type);
        } finally {
            state.addGeckolibData(DataTickets.RENDER_COLOR, oldColor == null ? 0xFFFFFFFF : oldColor);
            state.addGeckolibData(DataTickets.PACKED_OVERLAY, oldOverlay == null ? OverlayTexture.NO_OVERLAY : oldOverlay);
        }
    }
}
