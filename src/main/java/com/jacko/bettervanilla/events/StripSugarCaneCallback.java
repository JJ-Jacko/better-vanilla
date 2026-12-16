package com.jacko.bettervanilla.events;

import com.jacko.bettervanilla.item.BVItems;

import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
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

        // Inspect the offhand item and main-hand tool.
        ItemStack sugarCane = player.getOffhandItem();
        ItemStack strippingTool = player.getMainHandItem();
        if (!(sugarCane.is(Items.SUGAR_CANE))) {
            return InteractionResult.PASS;
        }
        if (!(strippingTool.is(ItemTags.AXES) || strippingTool.is(ItemTags.SWORDS))) {
            return InteractionResult.PASS;
        }

        // Count sugarcane that needs to be stripped
        int countSugarCane = player.isShiftKeyDown() ?
            sugarCane.getCount() : 1;
        int countDurability = strippingTool.getMaxDamage() - strippingTool.getDamageValue();
        int countStrip = countDurability - countSugarCane >= 0 ?
            countSugarCane : countDurability;
        
        // Play the stripping animation and sound
        player.swing(hand, strippingTool.getInteractAnimation(), true);
        level.playSound(
            null,
            player.blockPosition(),
            SoundEvents.AXE_STRIP.value(),
            SoundSource.BLOCKS
        );
        
        // Consume the sugar cane, damage the tool and give the play stripped cane
        sugarCane.shrink(countStrip);
        strippingTool.hurtAndBreak(countStrip, player, InteractionHand.MAIN_HAND);
        ItemStack result = new ItemStack(BVItems.STRIPPED_SUGAR_CANE, countStrip);
        if (!player.getInventory().add(result)) {
            player.drop(result, false, Prediction.SERVER_ONLY);
        }
        
        return InteractionResult.SUCCESS;
    }
}
