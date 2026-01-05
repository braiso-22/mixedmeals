package com.github.braiso22.mixedmeals

import com.github.braiso22.mixedmeals.wok.infrastructure.FabricWokItemsRegistry
import net.fabricmc.api.ModInitializer
import org.slf4j.LoggerFactory

object MixedMeals : ModInitializer {
    private val logger = LoggerFactory.getLogger("mixedmeals")

    override fun onInitialize() {
        logger.info("Hello Fabric world!")
        FabricWokItemsRegistry.initialize()
    }
}

const val MOD_ID = "mixedmeals"