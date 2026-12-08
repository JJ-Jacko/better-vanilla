package com.jacko.bettervanilla.item;

import net.minecraft.world.food.FoodProperties;

public class BVFoods {
    public static final FoodProperties SUGAR_CANE_BOTTLE = new FoodProperties.Builder()
        .nutrition(1)
        .saturationModifier(0.5F)
        .alwaysEdible()
        .build();
    public static final FoodProperties STRIPPED_SUGAR_CANE = new FoodProperties.Builder()
        .nutrition(1)
        .saturationModifier(0.5F)
        .alwaysEdible()
        .build();
}
