package tech.thatgravyboat.creeperoverhaul.fabric;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.Heightmap;
import tech.thatgravyboat.creeperoverhaul.Creepers;
import tech.thatgravyboat.creeperoverhaul.common.registry.ModEntities;
import tech.thatgravyboat.creeperoverhaul.common.registry.ModSpawns;
import tech.thatgravyboat.creeperoverhaul.common.registry.fabric.FabricAttributes;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class CreepersFabric implements ModInitializer {

    /*
     * Spawning is driven by the biome tags in data/creeperoverhaul/tags/worldgen/biome.
     * They are built from the common "c:" convention tags, which Biomes O' Plenty and most
     * other biome mods fill in, so modded biomes get the matching creeper automatically.
     * Server owners can add or exclude biomes with a datapack:
     *   creeperoverhaul:spawns_<type>_creeper  - biomes where that creeper spawns
     *   creeperoverhaul:removes_vanilla_creeper - biomes where the vanilla creeper is removed
     *   creeperoverhaul:never_spawns_creepers   - biomes excluded from all of the above
     */
    private static final TagKey<Biome> NEVER_SPAWNS = biomeTag("never_spawns_creepers");
    private static final TagKey<Biome> REMOVES_VANILLA = biomeTag("removes_vanilla_creeper");

    @Override
    public void onInitialize() {
        FabricAttributes.register();
        Creepers.init();
        Map<EntityType<? extends LivingEntity>, AttributeSupplier.Builder> attributes = new HashMap<>();
        Creepers.registerAttributes(attributes);
        attributes.forEach(FabricDefaultAttributeRegistry::register);
        addCreepers();
        removeCreepers();
        ModSpawns.addSpawnRules(new ModSpawns.Registrar() {
            @Override
            public <T extends Mob> void register(Supplier<EntityType<T>> entityType, SpawnPlacementType type, Heightmap.Types types, SpawnPlacements.SpawnPredicate<T> spawnPredicate) {
                SpawnPlacements.register(entityType.get(), type, types, spawnPredicate);
            }
        });

        ServerLifecycleEvents.SERVER_STARTING.register(event -> PluginLoader.load());
    }

    private static TagKey<Biome> biomeTag(String path) {
        return TagKey.create(Registries.BIOME, Creepers.id(path));
    }

    private static Predicate<BiomeSelectionContext> overworld() {
        return BiomeSelectors.foundInOverworld().or(BiomeSelectors.tag(ConventionalBiomeTags.IS_OVERWORLD));
    }

    private static Predicate<BiomeSelectionContext> spawns(String type) {
        return BiomeSelectors.tag(biomeTag("spawns_" + type + "_creeper"))
                .and(overworld())
                .and(BiomeSelectors.tag(NEVER_SPAWNS).negate());
    }

    private static Predicate<BiomeSelectionContext> monsters(Predicate<BiomeSelectionContext> selector) {
        return selector.and(BiomeSelectors.tag(ConventionalBiomeTags.NO_DEFAULT_MONSTERS).negate());
    }

    public void addCreepers() {
        addCreeper(monsters(spawns("beach")), ModEntities.BEACH_CREEPER);
        addCreeper(monsters(spawns("snowy")), ModEntities.SNOWY_CREEPER);
        addCreeper(monsters(spawns("desert")), ModEntities.DESERT_CREEPER);
        addCreeper(monsters(spawns("hills")), ModEntities.HILLS_CREEPER);
        addCreeper(monsters(spawns("savannah")), ModEntities.SAVANNAH_CREEPER);
        addCreeper(monsters(spawns("badlands")), ModEntities.BADLANDS_CREEPER);
        addCreeper(monsters(spawns("spruce")), ModEntities.SPRUCE_CREEPER);
        addCreeper(monsters(spawns("dripstone")), ModEntities.DRIPSTONE_CREEPER);
        addCreeper(monsters(spawns("bamboo")), ModEntities.BAMBOO_CREEPER);
        addCreeper(monsters(spawns("jungle")), ModEntities.JUNGLE_CREEPER);
        addCreeper(monsters(spawns("swamp")), ModEntities.SWAMP_CREEPER);
        addCreeper(monsters(spawns("dark_oak")), ModEntities.DARK_OAK_CREEPER);
        addCreeper(monsters(spawns("birch")), ModEntities.BIRCH_CREEPER);
        addCreeper(monsters(spawns("cave")), ModEntities.CAVE_CREEPER, 50);

        BiomeModifications.addSpawn(spawns("mushroom"), ModEntities.MUSHROOM_CREEPER.get().getCategory(), ModEntities.MUSHROOM_CREEPER.get(), 10, 1, 2);
        BiomeModifications.addSpawn(monsters(spawns("ocean")), ModEntities.OCEAN_CREEPER.get().getCategory(), ModEntities.OCEAN_CREEPER.get(), 2, 1, 1);
    }

    public void removeCreepers() {
        Predicate<BiomeSelectionContext> selector = BiomeSelectors.tag(REMOVES_VANILLA)
                .and(overworld())
                .and(BiomeSelectors.tag(NEVER_SPAWNS).negate());

        BiomeModifications.create(Creepers.id("remove_vanilla_creeper")).add(ModificationPhase.REMOVALS, selector,
                context -> context.getSpawnSettings().removeSpawnsOfEntityType(EntityType.CREEPER));
    }

    private <E extends Mob> void addCreeper(Predicate<BiomeSelectionContext> selectors, Supplier<EntityType<E>> entityType) {
        addCreeper(selectors, entityType, 75);
    }

    private <E extends Mob> void addCreeper(Predicate<BiomeSelectionContext> selectors, Supplier<EntityType<E>> entityType, int weight) {
        BiomeModifications.addSpawn(selectors, entityType.get().getCategory(), entityType.get(), weight, 2, 2);
    }
}
