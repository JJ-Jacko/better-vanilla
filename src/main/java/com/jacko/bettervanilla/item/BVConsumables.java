package com.jacko.bettervanilla.item;

import java.util.List;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class BVConsumables {
    public static final Consumable SUGAR_CANE_BOTTLE = defaultDrink()
        .consumeSeconds(1.0F)
        .onConsume(new ApplyStatusEffectsConsumeEffect(List.of(
            new MobEffectInstance(MobEffects.SPEED, 15 * 20),
            new MobEffectInstance(MobEffects.HASTE, 15 * 20)
        )))
        .build();
    
    public static Consumable.Builder defaultDrink() {
        return Consumables.defaultDrink();
    }
}
