package com.jacko.bettervanilla.entity;

import com.jacko.bettervanilla.BVCommon;
import com.jacko.bettervanilla.entity.projectile.SugarCaneBagasse;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class BVEntities {
    public static final EntityType<SugarCaneBagasse> SUGAR_CANE_BAGASSE = register(
        BVEntityIds.SUGAR_CANE_BAGASSE,
        EntityType.Builder.<SugarCaneBagasse>of(SugarCaneBagasse::new, MobCategory.MISC)
            .noLootTable()
            .sized(0.25F, 0.25F)
            .clientTrackingRange(4)
            .updateInterval(10)
    );
    
    private static <T extends Entity> EntityType<T> register(
            final ResourceKey<EntityType<?>> id,
            final EntityType.Builder<T> builder
    ) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, id, builder.build(id));
    }
    
    public static void init() {
        BVCommon.LOGGER.info("Initializing entities...");
    }
}
