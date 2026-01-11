package com.github.braiso22.mixedmeals.wok.infrastructure.translations

import com.github.braiso22.mixedmeals.wok.infrastructure.FabricWokBlocksRegistry
import com.github.braiso22.mixedmeals.wok.infrastructure.FabricWokItemsRegistry
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider
import net.minecraft.core.HolderLookup
import java.util.concurrent.CompletableFuture

class FabricWokEnglishProvider(
    dataOutput: FabricDataOutput,
    registryLookup: CompletableFuture<HolderLookup.Provider>
) : FabricLanguageProvider(dataOutput, registryLookup) {
    override fun generateTranslations(
        registryLookup: HolderLookup.Provider,
        translationBuilder: TranslationBuilder
    ) {
        translationBuilder.add(FabricWokItemsRegistry.GARBAGE, "Garbage")
        translationBuilder.add(FabricWokItemsRegistry.SALAD, "Salad")
        translationBuilder.add(FabricWokItemsRegistry.FRUIT_SALAD, "Fruit salad")
        translationBuilder.add(FabricWokItemsRegistry.STEW, "Stew")
        translationBuilder.add(FabricWokItemsRegistry.SANDWICH, "Sandwich")
        translationBuilder.add(FabricWokBlocksRegistry.WOK, "Wok")
    }
}