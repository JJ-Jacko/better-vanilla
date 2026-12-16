package com.jacko.bettervanilla;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.jacko.bettervanilla.block.BVBlocks;
import com.jacko.bettervanilla.entity.BVEntities;
import com.jacko.bettervanilla.events.StripSugarCaneCallback;
import com.jacko.bettervanilla.item.BVItems;
import com.jacko.bettervanilla.sound.BVSounds;

public class BVCommon implements ModInitializer {
    public static final String MOD_ID = "better-vanilla";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        BVItems.init();
        BVBlocks.init();
        BVCreativeModeTabs.init();
        BVEntities.init();
        BVSounds.init();
        registerEvents();
        registerFlammableBlocks();
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    private static void registerFlammableBlocks() {
        FlammableBlockRegistry.getDefaultInstance()
            .add(BVBlocks.SUGAR_CANE_BLOCK, 5, 5);
    }

    private static void registerEvents() {
        LOGGER.info("Initializing events...");
        UseItemCallback.EVENT.register(new StripSugarCaneCallback());
    }
}
