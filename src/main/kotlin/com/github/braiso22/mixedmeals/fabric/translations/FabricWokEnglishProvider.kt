package com.github.braiso22.mixedmeals.fabric.translations

import com.github.braiso22.mixedmeals.fabric.MixedMealsItemsRegistry
import com.github.braiso22.mixedmeals.fabric.block.MixedMealsBlocksRegistry
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider
import net.minecraft.core.HolderLookup
import java.util.concurrent.CompletableFuture

class FabricWokEnglishProvider(
    dataOutput: FabricPackOutput,
    registryLookup: CompletableFuture<HolderLookup.Provider>
) : FabricLanguageProvider(dataOutput, registryLookup) {
    override fun generateTranslations(
        registryLookup: HolderLookup.Provider,
        translationBuilder: TranslationBuilder
    ) {
        translationBuilder.add(MixedMealsItemsRegistry.GARBAGE, "Garbage")
        translationBuilder.add(MixedMealsItemsRegistry.SALAD, "Salad")
        translationBuilder.add(MixedMealsItemsRegistry.FRUIT_SALAD, "Fruit salad")
        translationBuilder.add(MixedMealsItemsRegistry.STEW, "Stew")
        translationBuilder.add(MixedMealsItemsRegistry.SANDWICH, "Sandwich")
        translationBuilder.add(MixedMealsBlocksRegistry.WOK, "Wok")
    }
}