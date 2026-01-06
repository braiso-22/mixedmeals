package com.github.braiso22.mixedmeals.wok.infrastructure

import com.github.braiso22.mixedmeals.MOD_ID
import com.github.braiso22.mixedmeals.wok.application.WokBlocksRegistry
import com.github.braiso22.mixedmeals.wok.domain.blocks.WokBlock
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents.ModifyEntries
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.CreativeModeTabs.FUNCTIONAL_BLOCKS
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockBehaviour

object FabricWokBlocksRegistry : WokBlocksRegistry {

    private val registeredBlocks: List<Block> by lazy {
        wokBlocks.map { domainItem -> domainItem.toRegisteredBlock() }
    }

    override fun register() {
        registeredBlocks.forEach { block ->
            ItemGroupEvents.modifyEntriesEvent(FUNCTIONAL_BLOCKS)
                .register(ModifyEntries { itemGroup: FabricItemGroupEntries? ->
                    itemGroup?.accept(block)
                })
        }
    }

    fun initialize() {
        register()
    }

}

private fun WokBlock.toRegisteredBlock(): Block {
    val blockKey = ResourceKey.create(
        Registries.BLOCK,
        Identifier.fromNamespaceAndPath(MOD_ID, "${this.id}")
    )

    val block = Block(BlockBehaviour.Properties.of().setId(blockKey))

    val itemKey = ResourceKey.create(
        Registries.ITEM,
        Identifier.fromNamespaceAndPath(MOD_ID, "${this.id}")
    )

    val properties = Item.Properties().setId(itemKey).useBlockDescriptionPrefix()
    val blockItem = BlockItem(block, properties)
    Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem)

    return Registry.register(BuiltInRegistries.BLOCK, blockKey, block)
}