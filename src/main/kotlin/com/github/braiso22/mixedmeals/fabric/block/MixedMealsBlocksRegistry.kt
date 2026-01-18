package com.github.braiso22.mixedmeals.fabric.block

import com.github.braiso22.mixedmeals.fabric.MOD_ID
import com.github.braiso22.mixedmeals.fabric.block.custom.WokBlock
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

object MixedMealsBlocksRegistry {

    val WOK: Block = register(
        name = "wok",
        blockFactory = ::WokBlock,
        settings = BlockBehaviour.Properties.of().noOcclusion()
    )

    fun initialize(log: (String) -> Unit) {
        log("Loading mixed meals blocks")
        ItemGroupEvents.modifyEntriesEvent(FUNCTIONAL_BLOCKS)
            .register {
                ModifyEntries { itemGroup: FabricItemGroupEntries? ->
                    itemGroup?.accept(WOK)
                }
            }
    }

    fun keyOfBlock(name: String): ResourceKey<Block> = ResourceKey.create<Block>(
        Registries.BLOCK,
        Identifier.fromNamespaceAndPath(MOD_ID, name)
    )

    fun keyOfItem(name: String): ResourceKey<Item> = ResourceKey.create<Item>(
        Registries.ITEM,
        Identifier.fromNamespaceAndPath(MOD_ID, name)
    )


    fun register(
        name: String,
        blockFactory: (BlockBehaviour.Properties) -> Block,
        settings: BlockBehaviour.Properties,
    ): Block {
        val blockKey = keyOfBlock(name)
        val block: Block = blockFactory(settings.setId(blockKey))

        val itemKey = keyOfItem(name)

        val blockItem = BlockItem(block, Item.Properties().setId(itemKey).useBlockDescriptionPrefix())
        Registry.register<Item, BlockItem>(BuiltInRegistries.ITEM, itemKey, blockItem)

        return Registry.register<Block, Block>(BuiltInRegistries.BLOCK, blockKey, block)!!
    }
}