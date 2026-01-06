package com.github.braiso22.mixedmeals


import com.github.braiso22.mixedmeals.wok.infrastructure.FabricWokBlocksRegistry
import com.github.braiso22.mixedmeals.wok.infrastructure.FabricWokItemsRegistry
import net.fabricmc.api.ModInitializer
import org.slf4j.LoggerFactory

object MixedMeals : ModInitializer {
    private val logger = LoggerFactory.getLogger("mixedmeals")

    override fun onInitialize() {
        logger.info("Hello Fabric world!")
        logger.info("Loading mixed meals items")
        FabricWokItemsRegistry.initialize()
        logger.info("Loading mixed meals blocks")
        FabricWokBlocksRegistry.initialize()
    }
}

const val MOD_ID = "mixedmeals"