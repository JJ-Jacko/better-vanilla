package com.jacko.bettervanilla.entity;

import com.jacko.bettervanilla.BVCommon;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;

public class BVEntityIds {
	public static final ResourceKey<EntityType<?>> SUGAR_CANE_BAGASSE = create("sugar_cane_bagasse");
    
    private static ResourceKey<EntityType<?>> create(final String name) {
        return ResourceKey.create(Registries.ENTITY_TYPE, BVCommon.id(name));
    }
}
