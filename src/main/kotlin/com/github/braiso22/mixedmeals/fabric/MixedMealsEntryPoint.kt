package com.github.braiso22.mixedmeals.fabric


import com.github.braiso22.mixedmeals.fabric.block.MixedMealsBlocksRegistry
import com.github.braiso22.mixedmeals.fabric.entity.MixedMealsEntitiesRegistry
import com.github.braiso22.mixedmeals.fabric.screen.ModMenus
import net.fabricmc.api.ModInitializer
import org.slf4j.LoggerFactory

object MixedMealsEntryPoint : ModInitializer {
    private val logger = LoggerFactory.getLogger("mixedmeals")

    override fun onInitialize() {
        logger.info("Hello Fabric world!")
        MixedMealsItemsRegistry.initialize(logger::info)
        MixedMealsBlocksRegistry.initialize(logger::info)
        MixedMealsEntitiesRegistry.initialize(logger::info)
        ModMenus.initialize(logger::info)
    }
}

const val MOD_ID = "mixedmeals"