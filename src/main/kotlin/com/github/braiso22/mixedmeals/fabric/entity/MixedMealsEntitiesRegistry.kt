package com.github.braiso22.mixedmeals.fabric.entity

import com.github.braiso22.mixedmeals.fabric.MOD_ID
import com.github.braiso22.mixedmeals.fabric.block.MixedMealsBlocksRegistry
import com.github.braiso22.mixedmeals.fabric.entity.block_entity.WokBlockEntity
import net.fabricmc.fabric.api.`object`.builder.v1.block.entity.FabricBlockEntityTypeBuilder
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.Identifier
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.entity.BlockEntityType

object MixedMealsEntitiesRegistry {

    val WOK_BLOCK_ENTITY = register(
        "wok",
        ::WokBlockEntity,
        MixedMealsBlocksRegistry.WOK
    )

    private fun <T : BlockEntity> register(
        name: String,
        entityFactory: FabricBlockEntityTypeBuilder.Factory<out T>,
        block: Block
    ): BlockEntityType<T> {
        val id = Identifier.fromNamespaceAndPath(MOD_ID, name)
        return Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            id,
            FabricBlockEntityTypeBuilder.create<T>(
                entityFactory,
                block
            ).build()
        )
    }

    fun initialize(log: (String) -> Unit) {
        log("Loading mixed meals entities")
    }
}