package com.jacko.bettervanilla.item;

import java.util.function.BiFunction;
import java.util.function.Function;

import com.jacko.bettervanilla.BVCommon;
import com.jacko.bettervanilla.block.BVBlockItemIds;
import com.jacko.bettervanilla.block.BVBlocks;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class BVItems {
    // Items
    public static final Item SUGAR_CANE_BAGASSE = registerItem(
        BVItemIds.SUGAR_CANE_BAGASSE,
        SugarCaneBagasseItem::new,
        new Item.Properties()
            .compostable(ContextIntProviders.COMPOSTABLE_LOW)
            .cookingFuel(ContextIntProviders.COOKING_TIME_DRY_PLANTS)
    );
    public static final Item STRIPPED_SUGAR_CANE = registerItem(
        BVItemIds.STRIPPED_SUGAR_CANE,
        new Item.Properties()
            .compostable(ContextIntProviders.COMPOSTABLE_LOW)
            .food(BVFoods.STRIPPED_SUGAR_CANE)
            .usingConvertsTo(SUGAR_CANE_BAGASSE)
    );
    public static final Item SUGAR_CANE_BOTTLE = registerItem(
        BVItemIds.SUGAR_CANE_BOTTLE,
        new Item.Properties()
            .craftRemainder(Items.GLASS_BOTTLE)
            .food(BVFoods.SUGAR_CANE_BOTTLE, BVConsumables.SUGAR_CANE_BOTTLE)
            .usingConvertsTo(Items.GLASS_BOTTLE)
            .stacksTo(16)
    );
    
    // Blocks
    public static final Item SUGAR_CANE_BLOCK = registerBlock(BVBlockItemIds.SUGAR_CANE_BLOCK, BVBlocks.SUGAR_CANE_BLOCK);
    
    private static Item registerItem(
        final ResourceKey<Item> id,
        final Function<Item.Properties, Item> itemFactory,
        final Item.Properties properties
    ) {
        Item item = itemFactory.apply(properties.setId(id));
		if (item instanceof BlockItem blockItem) {
			blockItem.registerBlocks(Item.BY_BLOCK, item);
		}

        return Registry.register(BuiltInRegistries.ITEM, id, item);
    }

    private static Item registerItem(
            final ResourceKey<Item> id,
            final Item.Properties properties
    ) {
        return registerItem(id, Item::new, properties);
    }

    private static Item registerItem(final ResourceKey<Item> id) {
        return registerItem(id, Item::new, new Item.Properties());
    }

    private static Item registerItem(
            final BlockItemId id,
            final Function<Item.Properties, Item> itemFactory,
            final Item.Properties properties
    ) {
        return registerItem(id.item(), itemFactory, properties);
    }

    private static Item registerBlock(
            final BlockItemId id,
            final Block block,
            final BiFunction<Block, Item.Properties, Item> itemFactory,
            final Item.Properties properties
    ) {
        return registerItem(
            id.item(),
            p -> itemFactory.apply(block, p),
            properties.useBlockDescriptionPrefix().requiredFeatures(block.requiredFeatures())
        );
    }

    private static Item registerBlock(
            final BlockItemId id,
            final Block block,
            final BiFunction<Block, Item.Properties, Item> itemFactory
    ) {
        return registerBlock(id, block, itemFactory, new Item.Properties());
    }

    private static Item registerBlock(
            final BlockItemId id,
            final Block block
    ) {
        return registerBlock(id, block, BlockItem::new);
    }

    public static void init() {
        BVCommon.LOGGER.info("Initializing items...");
        DispenserBlock.registerProjectileBehavior(SUGAR_CANE_BAGASSE);
    }
}
