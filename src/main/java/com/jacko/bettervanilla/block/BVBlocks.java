package com.jacko.bettervanilla.block;

import java.util.function.Function;

import com.jacko.bettervanilla.BVCommon;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class BVBlocks {
    public static final Block SUGAR_CANE_BLOCK = register(
        BVBlockItemIds.SUGAR_CANE_BLOCK,
        RotatedPillarBlock::new,
        Blocks.logProperties(MapColor.COLOR_LIGHT_GREEN, MapColor.PLANT, SoundType.GRASS)
            .strength(1.0F)
    );
    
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
