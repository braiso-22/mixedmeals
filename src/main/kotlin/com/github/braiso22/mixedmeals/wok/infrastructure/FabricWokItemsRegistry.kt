package com.github.braiso22.mixedmeals.wok.infrastructure

import com.github.braiso22.mixedmeals.MOD_ID
import com.github.braiso22.mixedmeals.wok.application.WokItemsRegistry
import com.github.braiso22.mixedmeals.wok.items.WokItem
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents.ModifyEntries
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.CreativeModeTabs
import net.minecraft.world.item.Item
import kotlin.enums.EnumEntries


object FabricWokItemsRegistry : WokItemsRegistry {

    private lateinit var items: List<Item>

    init {
        register()
    }

    private fun registerItem(wokItem: WokItem): Item {
        val itemKey = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath(MOD_ID, "${wokItem.id}")
        )

        val properties = Item.Properties().setId(itemKey)

        val item = Item(properties)

        return Registry.register(BuiltInRegistries.ITEM, itemKey, item)
    }

    override fun register(entries: EnumEntries<WokItem>) {
        items = entries.map {
            registerItem(it)
        }
    }

    fun initialize() {
        items.forEach { item ->
            ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS)
                .register(ModifyEntries { itemGroup: FabricItemGroupEntries? -> itemGroup?.accept(item) })
        }
    }
}