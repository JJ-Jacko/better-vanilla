package com.jacko.bettervanilla.sound;

import com.jacko.bettervanilla.BVCommon;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class BVSounds {
	public static final SoundEvent SUGAR_CANE_BAGASSE_THROW = register("entity.sugar_cane_bagasse.throw");
    
    private static SoundEvent register(final String id) {
        return register(BVCommon.id(id));
    }

    private static SoundEvent register(final Identifier id) {
        return register(id, id);
    }

    private static SoundEvent register(final Identifier id, final Identifier soundId) {
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(soundId));
    }

    public static void init() {
        BVCommon.LOGGER.info("Initializing sound events...");
    }
}
