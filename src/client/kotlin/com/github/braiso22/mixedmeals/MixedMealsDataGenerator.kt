package com.github.braiso22.mixedmeals

import com.github.braiso22.mixedmeals.wok.infrastructure.FabricWokRecipiesProvider
import com.github.braiso22.mixedmeals.wok.infrastructure.translations.FabricWokEnglishProvider
import com.github.braiso22.mixedmeals.wok.infrastructure.translations.FabricWokSpanishProvider
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator

object MixedMealsDataGenerator : DataGeneratorEntrypoint {
    override fun onInitializeDataGenerator(fabricDataGenerator: FabricDataGenerator) {
        val pack = fabricDataGenerator.createPack()
        pack.addProvider(::FabricWokRecipiesProvider)
        pack.addProvider(::FabricWokEnglishProvider)
        pack.addProvider(::FabricWokSpanishProvider)
    }
}