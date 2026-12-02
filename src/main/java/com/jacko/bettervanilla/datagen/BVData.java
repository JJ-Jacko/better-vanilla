package com.jacko.bettervanilla.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator.Pack;

public class BVData implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(BVLangENProvider::new);
		pack.addProvider(BVModelProvider::new);
		pack.addProvider(BVBlockLoot::new);
		pack.addProvider(BVBlockTagsProvider::new);
		pack.addProvider(BVRecipesProvider::new);
	}
}
