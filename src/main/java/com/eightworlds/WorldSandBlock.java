package com.eightworlds;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class WorldSandBlock extends FallingBlock {
    public static final MapCodec<WorldSandBlock> CODEC = simpleCodec(WorldSandBlock::new);

    public WorldSandBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends FallingBlock> codec() {
        return CODEC;
    }
}
