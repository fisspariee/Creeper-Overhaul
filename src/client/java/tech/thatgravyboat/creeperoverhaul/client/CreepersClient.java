package tech.thatgravyboat.creeperoverhaul.client;

import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.EntityType;
import tech.thatgravyboat.creeperoverhaul.Creepers;
import tech.thatgravyboat.creeperoverhaul.client.renderer.normal.CreeperModel;
import tech.thatgravyboat.creeperoverhaul.client.renderer.normal.CreeperRenderer;
import tech.thatgravyboat.creeperoverhaul.client.renderer.replaced.ReplacedCreeperRenderer;
import tech.thatgravyboat.creeperoverhaul.common.config.ClientConfig;
import tech.thatgravyboat.creeperoverhaul.common.entity.CreeperTypes;
import tech.thatgravyboat.creeperoverhaul.common.entity.base.BaseCreeper;
import tech.thatgravyboat.creeperoverhaul.common.entity.base.CreeperType;
import tech.thatgravyboat.creeperoverhaul.common.registry.ModBlocks;
import tech.thatgravyboat.creeperoverhaul.common.registry.ModEntities;

import java.util.function.Supplier;

public class CreepersClient {

    public static void init() {
        Creepers.CONFIGURATOR.register(ClientConfig.class);
    }

    public static void registerRenderers() {
        register(ModEntities.JUNGLE_CREEPER, CreeperTypes.JUNGLE);
        register(ModEntities.BAMBOO_CREEPER, CreeperTypes.BAMBOO);
        register(ModEntities.DESERT_CREEPER, CreeperTypes.DESERT);
        register(ModEntities.BADLANDS_CREEPER, CreeperTypes.BADLANDS);
        register(ModEntities.HILLS_CREEPER, CreeperTypes.HILLS);
        register(ModEntities.SAVANNAH_CREEPER, CreeperTypes.SAVANNAH);
        register(ModEntities.MUSHROOM_CREEPER, CreeperTypes.MUSHROOM);
        register(ModEntities.SWAMP_CREEPER, CreeperTypes.SWAMP);
        register(ModEntities.DRIPSTONE_CREEPER, CreeperTypes.DRIPSTONE);
        register(ModEntities.CAVE_CREEPER, CreeperTypes.CAVE);
        register(ModEntities.DARK_OAK_CREEPER, CreeperTypes.DARK_OAK);
        register(ModEntities.SPRUCE_CREEPER, CreeperTypes.SPRUCE);
        register(ModEntities.BEACH_CREEPER, CreeperTypes.BEACH);
        register(ModEntities.SNOWY_CREEPER, CreeperTypes.SNOWY);
        register(ModEntities.OCEAN_CREEPER, CreeperTypes.OCEAN);
        register(ModEntities.BIRCH_CREEPER, CreeperTypes.BIRCH);
        if (ClientConfig.replaceDefaultCreeper) {
            EntityRendererRegistry.register(EntityType.CREEPER, ReplacedCreeperRenderer::new);
        }
        BlockRenderLayerMap.putBlocks(ChunkSectionLayer.CUTOUT, ModBlocks.TINY_CACTUS.get(), ModBlocks.POTTED_TINY_CACTUS.get());
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static <E extends BaseCreeper> void register(Supplier<EntityType<E>> entity, CreeperType type) {
        EntityRendererProvider<E> provider = context -> new CreeperRenderer(context, new CreeperModel<E>(type));
        EntityRendererRegistry.register(entity.get(), provider);
    }
}
