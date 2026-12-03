package com.jacko.bettervanilla.block;

import com.jacko.bettervanilla.BVCommon;

import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

public class BVBlockItemIds {
	public static final BlockItemId SUGAR_CANE_BLOCK = create("sugar_cane_block");
    
    private static BlockItemId create(final String name) {
        Identifier id = BVCommon.id(name);
        return BlockItemId.create(id, id);
    }
}
