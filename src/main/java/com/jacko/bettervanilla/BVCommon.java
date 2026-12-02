package com.jacko.bettervanilla;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.jacko.bettervanilla.block.BVBlocks;
import com.jacko.bettervanilla.item.BVItems;

public class BVCommon implements ModInitializer {
	public static final String MOD_ID = "better-vanilla";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		BVItems.init();
		BVBlocks.init();
		BVCreativeModeTabs.init();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
