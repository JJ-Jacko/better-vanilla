package com.jacko.bettervanilla;

import com.jacko.bettervanilla.item.BVItems;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class BVCreativeModeTabs {
    public static final ResourceKey<CreativeModeTab> BV_ITEMS_TAB_KEY = ResourceKey.create(
        BuiltInRegistries.CREATIVE_MODE_TAB.key(),
        BVCommon.id("better_vanilla_items")
    );

    public static final CreativeModeTab BV_ITEMS_TAB  = FabricCreativeModeTab.builder()
        .icon(() -> new ItemStack(Items.COMMAND_BLOCK))
        .title(Component.translatable("better_vanilla_items.better-vanilla"))
        .displayItems(((parameters, output) -> {
            output.accept(BVItems.SUGAR_CANE_BAGASSE);
            output.accept(BVItems.STRIPPED_SUGAR_CANE);
            output.accept(BVItems.SUGAR_CANE_BOTTLE);
            output.accept(BVItems.SUGAR_CANE_BLOCK);
        }))
        .build();
    
    public static void init() {
        BVCommon.LOGGER.info("Initializing creative tabs...");
        
        // Mod
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, BV_ITEMS_TAB_KEY, BV_ITEMS_TAB);
    }
}
