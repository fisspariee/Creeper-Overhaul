package tech.thatgravyboat.creeperoverhaul.common.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class ModItems {

    public static final ModRegistry<Item> ITEMS = ModRegistry.create(BuiltInRegistries.ITEM);

    // egg colors: 0x507541 / 0x59461A
    public static final ModRegistry.Entry<SpawnEggItem> JUNGLE_SPAWN_EGG = ITEMS.register("jungle_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.JUNGLE_CREEPER.get())));

    // egg colors: 0x599003 / 0x1F3322
    public static final ModRegistry.Entry<SpawnEggItem> BAMBOO_SPAWN_EGG = ITEMS.register("bamboo_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.BAMBOO_CREEPER.get())));

    // egg colors: 0xD1BA8A / 0x966E3D
    public static final ModRegistry.Entry<SpawnEggItem> DESERT_SPAWN_EGG = ITEMS.register("desert_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.DESERT_CREEPER.get())));

    // egg colors: 0xA36C4B / 0xE8C943
    public static final ModRegistry.Entry<SpawnEggItem> BADLANDS_SPAWN_EGG = ITEMS.register("badlands_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.BADLANDS_CREEPER.get())));

    // egg colors: 0x9A9B88 / 0x4F5E53
    public static final ModRegistry.Entry<SpawnEggItem> HILLS_SPAWN_EGG = ITEMS.register("hills_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.HILLS_CREEPER.get())));

    // egg colors: 0xAD5D32 / 0x6E3A29
    public static final ModRegistry.Entry<SpawnEggItem> SAVANNAH_SPAWN_EGG = ITEMS.register("savannah_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.SAVANNAH_CREEPER.get())));

    // egg colors: 0x60526A / 0xD15A4B
    public static final ModRegistry.Entry<SpawnEggItem> MUSHROOM_SPAWN_EGG = ITEMS.register("mushroom_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.MUSHROOM_CREEPER.get())));

    // egg colors: 0x4F5835 / 0x1B2824
    public static final ModRegistry.Entry<SpawnEggItem> SWAMP_SPAWN_EGG = ITEMS.register("swamp_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.SWAMP_CREEPER.get())));

    // egg colors: 0x836356 / 0xA08D71
    public static final ModRegistry.Entry<SpawnEggItem> DRIPSTONE_SPAWN_EGG = ITEMS.register("dripstone_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.DRIPSTONE_CREEPER.get())));

    // egg colors: 0x7E847C / 0x3A3F3E
    public static final ModRegistry.Entry<SpawnEggItem> CAVE_SPAWN_EGG = ITEMS.register("cave_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.CAVE_CREEPER.get())));

    // egg colors: 0x3F311D / 0x1E1519
    public static final ModRegistry.Entry<SpawnEggItem> DARK_OAK_SPAWN_EGG = ITEMS.register("dark_oak_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.DARK_OAK_CREEPER.get())));

    // egg colors: 0x888788 / 0x738552
    public static final ModRegistry.Entry<SpawnEggItem> SPRUCE_SPAWN_EGG = ITEMS.register("spruce_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.SPRUCE_CREEPER.get())));

    // egg colors: 0xDAC896 / 0x704E3A
    public static final ModRegistry.Entry<SpawnEggItem> BEACH_SPAWN_EGG = ITEMS.register("beach_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.BEACH_CREEPER.get())));

    // egg colors: 0xBECDD8 / 0xE8F8F9
    public static final ModRegistry.Entry<SpawnEggItem> SNOWY_SPAWN_EGG = ITEMS.register("snowy_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.SNOWY_CREEPER.get())));

    // egg colors: 0x84D89E / 0xEFA662
    public static final ModRegistry.Entry<SpawnEggItem> OCEAN_SPAWN_EGG = ITEMS.register("ocean_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.OCEAN_CREEPER.get())));

    // egg colors: 0xE1D6C9 / 0x36342A
    public static final ModRegistry.Entry<SpawnEggItem> BIRCH_SPAWN_EGG = ITEMS.register("birch_creeper_spawn_egg",
            key -> new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(ModEntities.BIRCH_CREEPER.get())));

    public static final ModRegistry.Entry<Item> TINY_CACTUS = ITEMS.register("tiny_cactus",
            key -> new BlockItem(ModBlocks.TINY_CACTUS.get(), new Item.Properties().setId(key).useBlockDescriptionPrefix().equippable(EquipmentSlot.HEAD)));
}
