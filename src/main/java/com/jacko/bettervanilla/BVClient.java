package com.jacko.bettervanilla;

import com.jacko.bettervanilla.entity.BVEntities;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

public class BVClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        registerEntityRenderers();
    }

    private static void registerEntityRenderers() {
		EntityRenderers.register(BVEntities.SUGAR_CANE_BAGASSE, ThrownItemRenderer::new);
	}
}
