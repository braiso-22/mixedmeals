package com.github.braiso22.mixedmeals.wok.infrastructure.translations

import com.github.braiso22.mixedmeals.wok.infrastructure.FabricWokBlocksRegistry
import com.github.braiso22.mixedmeals.wok.infrastructure.FabricWokItemsRegistry
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider
import net.minecraft.core.HolderLookup
import java.util.concurrent.CompletableFuture

class FabricWokSpanishProvider(
    dataOutput: FabricDataOutput,
    registryLookup: CompletableFuture<HolderLookup.Provider>
) : FabricLanguageProvider(dataOutput, "es_es", registryLookup) {
    override fun generateTranslations(
        registryLookup: HolderLookup.Provider,
        translationBuilder: TranslationBuilder
    ) {
        translationBuilder.add(FabricWokItemsRegistry.GARBAGE, "Basura")
        translationBuilder.add(FabricWokItemsRegistry.SALAD, "Ensalada")
        translationBuilder.add(FabricWokItemsRegistry.FRUIT_SALAD, "Macedonia")
        translationBuilder.add(FabricWokItemsRegistry.STEW, "Estofado")
        translationBuilder.add(FabricWokItemsRegistry.SANDWICH, "Bocata")
        translationBuilder.add(FabricWokBlocksRegistry.WOK, "Wok")
    }
}