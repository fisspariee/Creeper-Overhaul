package tech.thatgravyboat.creeperoverhaul.client.renderer.replaced;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.monster.Creeper;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.renderer.GeoReplacedEntityRenderer;
import software.bernie.geckolib.renderer.base.BoneSnapshots;
import software.bernie.geckolib.renderer.base.GeoRenderState;
import software.bernie.geckolib.renderer.base.GeoRenderer;
import software.bernie.geckolib.renderer.base.RenderPassInfo;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;
import tech.thatgravyboat.creeperoverhaul.Creepers;
import tech.thatgravyboat.creeperoverhaul.client.renderer.CreeperDataTickets;
import tech.thatgravyboat.creeperoverhaul.client.renderer.CreeperRenderUtils;
import tech.thatgravyboat.creeperoverhaul.common.entity.ReplacedCreeper;
import tech.thatgravyboat.creeperoverhaul.common.utils.Events;

/** Renders the vanilla creeper with the overhauled plains creeper model. */
public class ReplacedCreeperRenderer<R extends LivingEntityRenderState & GeoRenderState> extends GeoReplacedEntityRenderer<ReplacedCreeper, Creeper, R> {

    private static final Identifier PLAINS_GLOW_TEXTURE = Creepers.id("textures/entity/plains/plains_creeper_glow.png");
    private static final Identifier APRIL_GLOW_TEXTURE = Creepers.id("textures/entity/plains/plains_creeper_glow_aprilfools.png");
    private static final Identifier CHARGED_TEXTURE = Creepers.id("textures/entity/armor/creeper_armor.png");

    public ReplacedCreeperRenderer(EntityRendererProvider.Context context) {
        super(context, new ReplacedCreeperModel(), new ReplacedCreeper());
        withRenderLayer(new GlowLayer<>(this));
        withRenderLayer(new PowerLayer<>(this));
    }

    @Override
    public void addRenderData(ReplacedCreeper animatable, @Nullable Creeper creeper, R state, float partialTick) {
        if (creeper == null) return;
        state.addGeckolibData(CreeperDataTickets.SWELLING, creeper.getSwelling(partialTick));
        state.addGeckolibData(CreeperDataTickets.POWERED, creeper.isPowered());
    }

    @Override
    public int getPackedOverlay(ReplacedCreeper animatable, Creeper creeper, float u, float partialTick) {
        return super.getPackedOverlay(animatable, creeper, CreeperRenderUtils.getSwellOverlay(creeper.getSwelling(partialTick)), partialTick);
    }

    @Override
    public void scaleModelForRender(RenderPassInfo<R> info, float widthScale, float heightScale) {
        float[] scale = CreeperRenderUtils.getSwellScale(info.getOrDefaultGeckolibData(CreeperDataTickets.SWELLING, 0f));
        super.scaleModelForRender(info, widthScale * scale[0], heightScale * scale[1]);
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo<R> info, BoneSnapshots snapshots) {
        float headYaw = info.getOrDefaultGeckolibData(DataTickets.ENTITY_YAW, 0f);
        snapshots.ifPresent("head", head -> head.setRotY(headYaw * ((float) Math.PI / 180F)));
    }

    @Override
    public @Nullable RenderType getRenderType(R state, Identifier texture) {
        if (state.isInvisible) return super.getRenderType(state, texture);
        return RenderTypes.entityTranslucent(texture);
    }

    private static class GlowLayer<R extends GeoRenderState> extends GeoRenderLayer<ReplacedCreeper, Creeper, R> {
        GlowLayer(GeoRenderer<ReplacedCreeper, Creeper, R> renderer) {
            super(renderer);
        }

        @Override
        public void submitRenderTask(RenderPassInfo<R> info, SubmitNodeCollector tasks) {
            float f = info.getOrDefaultGeckolibData(CreeperDataTickets.SWELLING, 0f);
            boolean powered = info.getOrDefaultGeckolibData(CreeperDataTickets.POWERED, false);
            if (f > 0f || powered) {
                if (powered) f = 1f;
                Identifier texture = Creepers.EVENT == Events.APRIL_FOOLS ? APRIL_GLOW_TEXTURE : PLAINS_GLOW_TEXTURE;
                int color = 0xFFFFFF | (int) (Mth.clamp(f, 0f, 1f) * 240) << 24;
                CreeperRenderUtils.submitOverlayPass(getRenderer(), info, tasks, RenderTypes.breezeEyes(texture), color);
            }
        }
    }

    private static class PowerLayer<R extends GeoRenderState> extends GeoRenderLayer<ReplacedCreeper, Creeper, R> {
        PowerLayer(GeoRenderer<ReplacedCreeper, Creeper, R> renderer) {
            super(renderer);
        }

        @Override
        public void submitRenderTask(RenderPassInfo<R> info, SubmitNodeCollector tasks) {
            if (!info.getOrDefaultGeckolibData(CreeperDataTickets.POWERED, false)) return;
            float f = (float) info.renderState().getAnimatableAge();
            float offset = f * 0.005F % 1F;
            CreeperRenderUtils.submitOverlayPass(getRenderer(), info, tasks, RenderTypes.energySwirl(CHARGED_TEXTURE, offset, offset), 0xFFFFFFFF);
        }
    }
}
