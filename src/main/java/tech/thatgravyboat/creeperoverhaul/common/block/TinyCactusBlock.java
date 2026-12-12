package tech.thatgravyboat.creeperoverhaul.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

public class TinyCactusBlock extends VegetationBlock {

    private static final VoxelShape SHAPE = Block.box(6, 0, 6, 10, 4, 10);
    private static final MapCodec<TinyCactusBlock> CODEC = simpleCodec(TinyCactusBlock::new);

    public TinyCactusBlock(Properties properties) {
        super(properties);
    }

    public static Properties defaultProperties() {
        return Properties.of().strength(0.4F).sound(SoundType.WOOL).dynamicShape().offsetType(OffsetType.XZ);
    }

    @Override
    protected @NotNull VoxelShape getShape(BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos, @NotNull CollisionContext ctx) {
        Vec3 vec3 = state.getOffset(pos);
        return SHAPE.move(vec3.x, vec3.y, vec3.z);
    }

    @Override
    protected @NotNull MapCodec<? extends VegetationBlock> codec() {
        return CODEC;
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos) {
        return state.is(BlockTags.SAND) || state.is(Blocks.CACTUS) || state.is(BlockTags.TERRACOTTA) || state.is(BlockTags.DIRT);
    }
}
