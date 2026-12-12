package tech.thatgravyboat.creeperoverhaul.client.renderer;

import net.minecraft.resources.Identifier;
import software.bernie.geckolib.constant.dataticket.DataTicket;

/** Data captured from the creeper entity for use during GeckoLib 5's render-state based rendering. */
public final class CreeperDataTickets {

    public static final DataTicket<Float> SWELLING = DataTicket.create("creeperoverhaul_swelling", Float.class);
    public static final DataTicket<Boolean> POWERED = DataTicket.create("creeperoverhaul_powered", Boolean.class);
    public static final DataTicket<Identifier> MODEL = DataTicket.create("creeperoverhaul_model", Identifier.class);
    public static final DataTicket<Identifier> TEXTURE = DataTicket.create("creeperoverhaul_texture", Identifier.class);
    public static final DataTicket<Identifier> GLOW_TEXTURE = DataTicket.create("creeperoverhaul_glow_texture", Identifier.class);
    public static final DataTicket<Identifier> CHARGED_TEXTURE = DataTicket.create("creeperoverhaul_charged_texture", Identifier.class);

    private CreeperDataTickets() {}
}
