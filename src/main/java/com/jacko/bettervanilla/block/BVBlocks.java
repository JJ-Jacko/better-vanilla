package com.jacko.bettervanilla.block;

import java.util.function.Function;

import com.jacko.bettervanilla.BVCommon;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class BVBlocks {
    private static Block register(
            final ResourceKey<Block> id,
            final Function<BlockBehaviour.Properties, Block> blockFactory,
            final BlockBehaviour.Properties properties
    ) {
        Block block = blockFactory.apply(properties.setId(id));
        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    private static Block register(
            final BlockItemId id,
            final Function<BlockBehaviour.Properties, Block> blockFactory,
            final BlockBehaviour.Properties properties
    ) {
        return register(id.block(), blockFactory, properties);
    }

    private static Block register(
            final BlockItemId id,
            final BlockBehaviour.Properties properties
    ) {
        return register(id, Block::new, properties);
    }

    public static void init() {
        BVCommon.LOGGER.info("Initializing blocks...");
    }
}
