package com.github.braiso22.mixedmeals.fabric

import com.github.braiso22.mixedmeals.fabric.block.MixedMealsBlocksRegistry
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider
import net.minecraft.core.HolderLookup
import net.minecraft.core.registries.Registries
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.data.recipes.RecipeOutput
import net.minecraft.data.recipes.RecipeProvider
import net.minecraft.tags.ItemTags
import net.minecraft.tags.TagKey
import net.minecraft.world.item.Item
import net.minecraft.world.item.Items
import java.util.concurrent.CompletableFuture

class MixedMealsRecipesProvider(
    output: FabricDataOutput,
    registriesFuture: CompletableFuture<HolderLookup.Provider>
) : FabricRecipeProvider(output, registriesFuture) {
    override fun createRecipeProvider(
        registryLookup: HolderLookup.Provider,
        exporter: RecipeOutput
    ): RecipeProvider {
        return object : RecipeProvider(registryLookup, exporter) {
            override fun buildRecipes() {
                registries.lookupOrThrow<Item>(Registries.ITEM)

                val cauldron = Items.CAULDRON
                val chains = ItemTags.CHAINS
                provideWok(cauldron, chains, Items.CAMPFIRE)
                provideWok(cauldron, chains, Items.SOUL_CAMPFIRE)
            }

            private fun provideWok(cauldron: Item, chains: TagKey<Item>, campFire: Item) {
                shaped(RecipeCategory.FOOD, MixedMealsBlocksRegistry.WOK)
                    .pattern(" c ")
                    .pattern("i i")
                    .pattern(" f ")
                    .define('f', campFire)
                    .define('c', cauldron)
                    .define('i', chains)
                    .unlockedBy(getHasName(campFire), has(campFire))
                    .save(output, "${MixedMealsBlocksRegistry.WOK.descriptionId}${campFire.descriptionId}")
            }
        }
    }

    override fun getName(): String {
        return "MixedMealsRecipeProvider"
    }
}