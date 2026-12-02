package com.jacko.bettervanilla.block;

import com.jacko.bettervanilla.BVCommon;

import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

public class BVBlockItemIds {
    private static BlockItemId create(final String name) {
        Identifier id = BVCommon.id(name);
        return BlockItemId.create(id, id);
    }
}
