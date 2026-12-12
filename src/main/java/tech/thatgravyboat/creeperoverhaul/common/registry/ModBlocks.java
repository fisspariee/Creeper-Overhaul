package tech.thatgravyboat.creeperoverhaul.common.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerPotBlock;
import tech.thatgravyboat.creeperoverhaul.common.block.TinyCactusBlock;

public class ModBlocks {

    public static final ModRegistry<Block> BLOCKS = ModRegistry.create(BuiltInRegistries.BLOCK);

    public static final ModRegistry.Entry<Block> TINY_CACTUS = BLOCKS.register("tiny_cactus",
            key -> new TinyCactusBlock(TinyCactusBlock.defaultProperties().setId(key)));
    public static final ModRegistry.Entry<Block> POTTED_TINY_CACTUS = BLOCKS.register("potted_tiny_cactus",
            key -> new FlowerPotBlock(TINY_CACTUS.get(), Blocks.flowerPotProperties().setId(key)));
}
