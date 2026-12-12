package tech.thatgravyboat.creeperoverhaul.common.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import tech.thatgravyboat.creeperoverhaul.Creepers;
import tech.thatgravyboat.creeperoverhaul.common.entity.CreeperTypes;
import tech.thatgravyboat.creeperoverhaul.common.entity.base.BaseCreeper;
import tech.thatgravyboat.creeperoverhaul.common.entity.base.NeutralCreeper;
import tech.thatgravyboat.creeperoverhaul.common.entity.base.PassiveCreeper;
import tech.thatgravyboat.creeperoverhaul.common.entity.custom.PufferfishCreeper;

import java.util.function.Supplier;

public class ModEntities {

    public static final ModRegistry<EntityType<?>> ENTITIES = ModRegistry.create(BuiltInRegistries.ENTITY_TYPE);

    public static final Supplier<EntityType<BaseCreeper>> JUNGLE_CREEPER = ENTITIES.register("jungle_creeper", key -> EntityType.Builder.of(BaseCreeper.of(CreeperTypes.JUNGLE), MobCategory.MONSTER).sized(0.6F, 1.7F)
                    .clientTrackingRange(8).build(key));

    public static final Supplier<EntityType<NeutralCreeper>> BAMBOO_CREEPER = ENTITIES.register("bamboo_creeper", key -> EntityType.Builder.of(BaseCreeper.ofNeutral(CreeperTypes.BAMBOO), MobCategory.MONSTER).sized(0.6F, 2F)
                    .clientTrackingRange(8).build(key));

    public static final Supplier<EntityType<BaseCreeper>> DESERT_CREEPER = ENTITIES.register("desert_creeper", key -> EntityType.Builder.of(BaseCreeper.of(CreeperTypes.DESERT), MobCategory.MONSTER).sized(0.6F, 1.7F)
                    .clientTrackingRange(8).build(key));

    public static final Supplier<EntityType<BaseCreeper>> BADLANDS_CREEPER = ENTITIES.register("badlands_creeper", key -> EntityType.Builder.of(BaseCreeper.of(CreeperTypes.BADLANDS), MobCategory.MONSTER).sized(1F, 1.8F)
                    .clientTrackingRange(8).build(key));

    public static final Supplier<EntityType<NeutralCreeper>> HILLS_CREEPER = ENTITIES.register("hills_creeper", key -> EntityType.Builder.of(BaseCreeper.ofNeutral(CreeperTypes.HILLS), MobCategory.MONSTER).sized(0.6F, 1.7F)
                    .clientTrackingRange(8).build(key));

    public static final Supplier<EntityType<NeutralCreeper>> SAVANNAH_CREEPER = ENTITIES.register("savannah_creeper", key -> EntityType.Builder.of(BaseCreeper.ofNeutral(CreeperTypes.SAVANNAH), MobCategory.MONSTER).sized(0.6F, 2.2F)
                    .clientTrackingRange(8).build(key));

    public static final Supplier<EntityType<PassiveCreeper>> MUSHROOM_CREEPER = ENTITIES.register("mushroom_creeper", key -> EntityType.Builder.of(BaseCreeper.ofPassive(CreeperTypes.MUSHROOM), MobCategory.CREATURE).sized(1F, 1.7F)
                    .clientTrackingRange(8).build(key));

    public static final Supplier<EntityType<BaseCreeper>> SWAMP_CREEPER = ENTITIES.register("swamp_creeper", key -> EntityType.Builder.of(BaseCreeper.of(CreeperTypes.SWAMP), MobCategory.MONSTER).sized(0.7F, 1.7F)
                    .clientTrackingRange(8).build(key));

    public static final Supplier<EntityType<BaseCreeper>> DRIPSTONE_CREEPER = ENTITIES.register("dripstone_creeper", key -> EntityType.Builder.of(BaseCreeper.of(CreeperTypes.DRIPSTONE), MobCategory.MONSTER).sized(0.6F, 1.7F)
                    .clientTrackingRange(8).build(key));

    public static final Supplier<EntityType<BaseCreeper>> CAVE_CREEPER = ENTITIES.register("cave_creeper", key -> EntityType.Builder.of(BaseCreeper.of(CreeperTypes.CAVE), MobCategory.MONSTER).sized(0.7F, 1.7F)
                    .clientTrackingRange(8).build(key));

    public static final Supplier<EntityType<BaseCreeper>> DARK_OAK_CREEPER = ENTITIES.register("dark_oak_creeper", key -> EntityType.Builder.of(BaseCreeper.of(CreeperTypes.DARK_OAK), MobCategory.MONSTER).sized(0.7F, 1.7F)
                    .clientTrackingRange(8).build(key));

    public static final Supplier<EntityType<BaseCreeper>> SPRUCE_CREEPER = ENTITIES.register("spruce_creeper", key -> EntityType.Builder.of(BaseCreeper.of(CreeperTypes.SPRUCE), MobCategory.MONSTER).sized(0.6F, 1.7F)
                    .clientTrackingRange(8).build(key));

    public static final Supplier<EntityType<BaseCreeper>> BEACH_CREEPER = ENTITIES.register("beach_creeper", key -> EntityType.Builder.of(BaseCreeper.of(CreeperTypes.BEACH), MobCategory.MONSTER).sized(0.6F, 1.7F)
                    .clientTrackingRange(8).build(key));

    public static final Supplier<EntityType<NeutralCreeper>> SNOWY_CREEPER = ENTITIES.register("snowy_creeper", key -> EntityType.Builder.of(BaseCreeper.ofNeutral(CreeperTypes.SNOWY), MobCategory.MONSTER).sized(0.7F, 1.7F)
                    .clientTrackingRange(8).build(key));

    public static final Supplier<EntityType<PufferfishCreeper>> OCEAN_CREEPER = ENTITIES.register("ocean_creeper", key -> EntityType.Builder.of(PufferfishCreeper.ofPufferfish(CreeperTypes.OCEAN), MobCategory.MONSTER).sized(0.7F, 1.7F)
                    .clientTrackingRange(8).build(key));

    public static final Supplier<EntityType<BaseCreeper>> BIRCH_CREEPER = ENTITIES.register("birch_creeper", key -> EntityType.Builder.of(BaseCreeper.of(CreeperTypes.BIRCH), MobCategory.MONSTER).sized(0.6F, 1.7F)
                    .clientTrackingRange(8).build(key));
}
