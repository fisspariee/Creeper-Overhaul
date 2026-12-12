# Creeper Overhaul (unofficial Fabric 1.21.11 port)

This is an unofficial fork of [Creeper Overhaul](https://github.com/bonsaistudi0s/Creeper-Overhaul) by ThatGravyBoat and Joosh,
ported to **Minecraft 1.21.11 on Fabric** for use on a private server. All credit for the mod, models, textures and sounds goes to the original authors.
The original mod is All Rights Reserved; this fork exists so the source of the built jar can be reviewed. It is not published on any mod platform.

The port lives on the `1.21.11-fabric` branch.

## Requirements (server and every client)

- Fabric Loader 0.18+
- Fabric API for 1.21.11
- GeckoLib 5.4.6+ (Fabric, 1.21.11)
- Resourceful Config 3.11+ (Fabric, 1.21.11)

ResourcefulLib is no longer required. The mod adds new entities and items, so clients need it installed too.

## Changes compared to the 1.21.1 version

- Fabric only, single Loom project. Client code is in a separate source set, so nothing client-only is loaded on a dedicated server.
- Updated to the 1.21.11 APIs (Mojang mappings, data components, new NBT/value I/O, explosions, game rules).
- Renderers rewritten for GeckoLib 5. Custom shaders replaced with vanilla energy swirl / emissive render types.
- The cosmetics system (external web service, login UI, networking) has been removed.
- Spawn eggs got item textures because 1.21.5+ no longer tints a template egg.

## Spawning in modded biomes

Spawning is driven by biome tags in `data/creeperoverhaul/tags/worldgen/biome/`, built from the common `c:` convention tags
(`c:is_jungle`, `c:is_desert`, `c:is_taiga`, ...). Biomes O' Plenty and most other biome mods fill those tags, so their biomes get the matching creeper.

Server owners can adjust spawning with a datapack:

| Tag | Meaning |
| --- | --- |
| `creeperoverhaul:spawns_<type>_creeper` | Biomes where that creeper spawns (`jungle`, `bamboo`, `desert`, `badlands`, `hills`, `savannah`, `mushroom`, `swamp`, `dripstone`, `cave`, `dark_oak`, `spruce`, `beach`, `snowy`, `ocean`, `birch`) |
| `creeperoverhaul:removes_vanilla_creeper` | Biomes where the vanilla creeper is removed |
| `creeperoverhaul:never_spawns_creepers` | Biomes excluded from all of the above |

Biome spawn lists are built at server start, so a restart is needed after changing these tags.

## Building

Requires JDK 25 to run Gradle (the mod itself targets Java 21).

```
./gradlew build
```

The jar is written to `build/libs/`.
