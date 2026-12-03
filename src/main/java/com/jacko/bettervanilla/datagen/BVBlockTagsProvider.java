package com.jacko.bettervanilla.datagen;

import java.util.concurrent.CompletableFuture;

import com.jacko.bettervanilla.block.BVBlockItemIds;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.tags.BlockTags;

public class BVBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public BVBlockTagsProvider(FabricPackOutput output, CompletableFuture<Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(Provider provider) {
        builder(BlockTags.MINEABLE_WITH_HOE)
            .add(BVBlockItemIds.SUGAR_CANE_BLOCK);
    }
}
