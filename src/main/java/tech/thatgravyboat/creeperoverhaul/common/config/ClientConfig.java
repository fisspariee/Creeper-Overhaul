package tech.thatgravyboat.creeperoverhaul.common.config;

import com.teamresourceful.resourcefulconfig.api.annotations.*;

@Config("crepperoverhaul-client")
@ConfigInfo(
    icon = "creeper",
    title = "Creeper Overhaul Client",
    description = "Client side configuration for Creeper Overhaul"
)
public final class ClientConfig {

    @ConfigEntry(id = "replaceDefaultCreeper", translation = "Replace Default Creeper")
    @Comment("""
    Change the Vanilla Creeper to a new and improved texture with better animations.
    §cNote: Restart required to see changes.
    """)
    public static boolean replaceDefaultCreeper = true;
}
