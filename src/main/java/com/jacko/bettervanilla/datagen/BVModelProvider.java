package com.jacko.bettervanilla.datagen;

import com.jacko.bettervanilla.block.BVBlocks;
import com.jacko.bettervanilla.item.BVItems;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

public class BVModelProvider extends FabricModelProvider {
    public BVModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generators) {
        generators.woodProvider(BVBlocks.SUGAR_CANE_BLOCK).logUVLocked(BVBlocks.SUGAR_CANE_BLOCK);
    }

    @Override
    public void generateItemModels(ItemModelGenerators generators) {
        generators.generateFlatItem(BVItems.SUGAR_CANE_BAGASSE, ModelTemplates.FLAT_ITEM);
        generators.generateFlatItem(BVItems.STRIPPED_SUGAR_CANE, ModelTemplates.FLAT_ITEM);
        generators.generateFlatItem(BVItems.SUGAR_CANE_BOTTLE, ModelTemplates.FLAT_ITEM);
    }
}
