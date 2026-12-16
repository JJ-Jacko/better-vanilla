package com.jacko.bettervanilla.datagen;

import java.util.concurrent.CompletableFuture;

import com.jacko.bettervanilla.block.BVBlocks;
import com.jacko.bettervanilla.entity.BVEntities;
import com.jacko.bettervanilla.item.BVItems;
import com.jacko.bettervanilla.sound.BVSounds;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup.Provider;

public class BVLangENProvider extends FabricLanguageProvider {
    public BVLangENProvider(FabricPackOutput packOutput, CompletableFuture<Provider> registryLookup) {
        super(packOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(Provider registryLookup, TranslationBuilder builder) {
        builder.add("better_vanilla_items.better-vanilla", "Better Vanilla Items");
        builder.add(BVItems.SUGAR_CANE_BAGASSE, "Sugar Cane Bagasse");
        builder.add(BVItems.STRIPPED_SUGAR_CANE, "Stripped Sugar Cane");
        builder.add(BVItems.SUGAR_CANE_BOTTLE, "Sugar Cane Bottle");

        // Entity
        builder.add(BVEntities.SUGAR_CANE_BAGASSE, "Sugar Cane Bagasse");

        // Sound
        builder.add(BVSounds.SUGAR_CANE_BAGASSE_THROW, "Sugar Cane Bagasse flies");

        builder.add(BVBlocks.SUGAR_CANE_BLOCK, "Sugar Cane Bale");
    }
}
