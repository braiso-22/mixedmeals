package com.github.braiso22.mixedmeals

import net.fabricmc.api.ModInitializer
import org.slf4j.LoggerFactory

object MixedMeals : ModInitializer {
    private val logger = LoggerFactory.getLogger("mixedmeals")

    override fun onInitialize() {
        logger.info("Hello Fabric world!")
    }
}