package com.github.braiso22.mixedmeals.fabric.translations

import com.github.braiso22.mixedmeals.fabric.MixedMealsItemsRegistry
import com.github.braiso22.mixedmeals.fabric.block.MixedMealsBlocksRegistry
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider
import net.minecraft.core.HolderLookup
import java.util.concurrent.CompletableFuture

class FabricWokSpanishProvider(
    dataOutput: FabricPackOutput,
    registryLookup: CompletableFuture<HolderLookup.Provider>
) : FabricLanguageProvider(dataOutput, "es_es", registryLookup) {
    override fun generateTranslations(
        registryLookup: HolderLookup.Provider,
        translationBuilder: TranslationBuilder
    ) {
        translationBuilder.add(MixedMealsItemsRegistry.GARBAGE, "Basura")
        translationBuilder.add(MixedMealsItemsRegistry.SALAD, "Ensalada")
        translationBuilder.add(MixedMealsItemsRegistry.FRUIT_SALAD, "Macedonia")
        translationBuilder.add(MixedMealsItemsRegistry.STEW, "Estofado")
        translationBuilder.add(MixedMealsItemsRegistry.SANDWICH, "Bocata")
        translationBuilder.add(MixedMealsBlocksRegistry.WOK, "Wok")
    }
}