package tech.thatgravyboat.creeperoverhaul.client.renderer.normal;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.base.BoneSnapshots;
import software.bernie.geckolib.renderer.base.GeoRenderState;
import software.bernie.geckolib.renderer.base.RenderPassInfo;
import tech.thatgravyboat.creeperoverhaul.client.renderer.CreeperDataTickets;
import tech.thatgravyboat.creeperoverhaul.client.renderer.CreeperRenderUtils;
import tech.thatgravyboat.creeperoverhaul.common.entity.base.BaseCreeper;
import tech.thatgravyboat.creeperoverhaul.common.entity.base.CreeperType;

public class CreeperRenderer<E extends BaseCreeper, R extends LivingEntityRenderState & GeoRenderState> extends GeoEntityRenderer<E, R> {

    private final CreeperModel<E> creeperModel;

    public CreeperRenderer(EntityRendererProvider.Context context, CreeperModel<E> model) {
        super(context, model);
        this.creeperModel = model;
        withRenderLayer(new CreeperGlowLayer<>(this));
        withRenderLayer(new CreeperPowerLayer<>(this));
    }

    @Override
    public void addRenderData(E creeper, @Nullable Void relatedObject, R state, float partialTick) {
        CreeperType type = creeperModel.type();
        state.addGeckolibData(CreeperDataTickets.SWELLING, creeper.getSwelling(partialTick));
        state.addGeckolibData(CreeperDataTickets.POWERED, creeper.isPowered());
        state.addGeckolibData(CreeperDataTickets.MODEL, creeperModel.resolveModel(creeper));
        state.addGeckolibData(CreeperDataTickets.TEXTURE, type.texture().apply(creeper));
        if (type.glowingTexture() != null) {
            state.addGeckolibData(CreeperDataTickets.GLOW_TEXTURE, type.glowingTexture().apply(creeper));
        }
        if (type.chargedTexture() != null) {
            state.addGeckolibData(CreeperDataTickets.CHARGED_TEXTURE, type.chargedTexture().apply(creeper));
        }
    }

    @Override
    public int getPackedOverlay(E creeper, @Nullable Void relatedObject, float u, float partialTick) {
        return super.getPackedOverlay(creeper, relatedObject, CreeperRenderUtils.getSwellOverlay(creeper.getSwelling(partialTick)), partialTick);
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
}
