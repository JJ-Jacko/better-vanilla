package com.jacko.bettervanilla.item;

import com.jacko.bettervanilla.BVCommon;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class BVItemIds {
	public static final ResourceKey<Item> SUGAR_CANE_BAGASSE = create("sugar_cane_bagasse");
	public static final ResourceKey<Item> STRIPPED_SUGAR_CANE = create("stripped_sugar_cane");
	public static final ResourceKey<Item> SUGAR_CANE_BOTTLE = create("sugar_cane_bottle");
    
    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, BVCommon.id(name));
    }
}
