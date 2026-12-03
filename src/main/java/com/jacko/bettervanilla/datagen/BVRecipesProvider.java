package com.jacko.bettervanilla.datagen;

import java.util.concurrent.CompletableFuture;

import com.jacko.bettervanilla.block.BVBlocks;
import com.jacko.bettervanilla.item.BVItems;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;

public class BVRecipesProvider extends FabricRecipeProvider {
    public BVRecipesProvider(FabricPackOutput output, CompletableFuture<Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(
            Provider registries,
            BootstrapContext<Recipe<?>> recipes,
            BootstrapContext<Advancement> advancements
    ) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                nineBlockStorageRecipes(RecipeCategory.MISC, Items.SUGAR_CANE, RecipeCategory.BUILDING_BLOCKS, BVBlocks.SUGAR_CANE_BLOCK);

                // Shapeless
                shapeless(RecipeCategory.FOOD, BVItems.SUGAR_CANE_BOTTLE)
                    .requires(Items.SUGAR_CANE, 3)
                    .requires(Items.GLASS_BOTTLE)
                    .unlockedBy(getHasName(Items.SUGAR_CANE), has(Items.SUGAR_CANE))
                    .unlockedBy(getHasName(Items.GLASS_BOTTLE), has(Items.GLASS_BOTTLE))
                    .save(output);
            }
        };
    }
}
