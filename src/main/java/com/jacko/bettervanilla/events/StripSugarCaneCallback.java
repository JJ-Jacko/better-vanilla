package com.jacko.bettervanilla.events;

import com.jacko.bettervanilla.item.BVItems;

import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class StripSugarCaneCallback implements UseItemCallback {
    @Override
    public InteractionResult interact(Player player, Level level, InteractionHand hand) {
        if (level.isClientSide()) {
            return InteractionResult.PASS;
        }

        if (hand != InteractionHand.MAIN_HAND) {
            return InteractionResult.PASS;
        }

        ItemStack sugarCane = player.getOffhandItem();
        ItemStack strippingTool = player.getMainHandItem();
        if (!(sugarCane.is(Items.SUGAR_CANE))) {
            return InteractionResult.PASS;
        }
        if (!(strippingTool.is(ItemTags.AXES) || strippingTool.is(ItemTags.SWORDS))) {
            return InteractionResult.PASS;
        }

        player.swing(hand, strippingTool.getInteractAnimation(), true);
        sugarCane.shrink(1);
        strippingTool.hurtAndBreak(1, player, InteractionHand.MAIN_HAND);
        ItemStack result = new ItemStack(BVItems.STRIPPED_SUGAR_CANE);
        if (!player.getInventory().add(result)) {
            player.drop(result, false, Prediction.SERVER_ONLY);
        }
        
        return InteractionResult.SUCCESS;
    }
}
