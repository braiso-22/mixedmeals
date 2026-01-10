package com.github.braiso22.mixedmeals.wok.infrastructure

import com.github.braiso22.mixedmeals.MOD_ID
import com.github.braiso22.mixedmeals.wok.application.WokItemsRegistry
import com.github.braiso22.mixedmeals.wok.domain.items.WokItem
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


object FabricWokItemsRegistry : WokItemsRegistry {

    private val registeredItems: List<Item> by lazy {
        wokItems.map { entry -> entry.toRegisteredItem() }
    }


    fun initialize() {
        register()
    }

    override fun register() {
        registeredItems.forEach { item ->
            ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS)
                .register(ModifyEntries { itemGroup: FabricItemGroupEntries? -> itemGroup?.accept(item) })
        }
    }
}

private fun WokItem.toRegisteredItem(): Item {
    val descriptor = this.descriptor
    val itemKey = ResourceKey.create(
        Registries.ITEM,
        Identifier.fromNamespaceAndPath(MOD_ID, "${descriptor.id}")
    )

    val properties = Item.Properties()
        .setId(itemKey)
        .stacksTo(descriptor.maxStackSize)

    val item = Item(properties)

    return Registry.register(BuiltInRegistries.ITEM, itemKey, item)
}
