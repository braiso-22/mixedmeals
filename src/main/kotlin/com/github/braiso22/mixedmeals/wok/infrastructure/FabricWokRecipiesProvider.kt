package com.github.braiso22.mixedmeals.wok.infrastructure

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider
import net.minecraft.core.HolderLookup
import net.minecraft.core.registries.Registries
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.data.recipes.RecipeOutput
import net.minecraft.data.recipes.RecipeProvider
import net.minecraft.tags.ItemTags
import net.minecraft.world.item.Item
import net.minecraft.world.item.Items
import java.util.concurrent.CompletableFuture


class FabricWokRecipiesProvider(
    output: FabricDataOutput,
    registriesFuture: CompletableFuture<HolderLookup.Provider>
) : FabricRecipeProvider(output, registriesFuture) {
    override fun createRecipeProvider(
        registryLookup: HolderLookup.Provider,
        exporter: RecipeOutput
    ): RecipeProvider {
        return object : RecipeProvider(registryLookup, exporter) {
            override fun buildRecipes() {
                val itemLookup = registries.lookupOrThrow<Item>(Registries.ITEM)

                shaped(RecipeCategory.MISC, Items.CRAFTING_TABLE, 4)
                    .pattern("ll")
                    .pattern("ll")
                    .define('l', ItemTags.LOGS) // 'l' means "any log"
                    .group("multi_bench") // Put it in a group called "multi_bench" - groups are shown in one slot in the recipe book
                    .unlockedBy(getHasName(Items.CRAFTING_TABLE), has(Items.CRAFTING_TABLE))
                    .save(output)
            }
        }
    }

    override fun getName(): String {
        return "MixedMealsRecipeProvider"
    }
}