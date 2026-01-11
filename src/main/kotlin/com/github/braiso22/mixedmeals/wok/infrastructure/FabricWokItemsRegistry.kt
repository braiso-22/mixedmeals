package com.github.braiso22.mixedmeals.wok.infrastructure

import com.github.braiso22.mixedmeals.MOD_ID
import com.github.braiso22.mixedmeals.wok.application.WokItemsRegistry
import com.github.braiso22.mixedmeals.wok.domain.items.ItemDescriptor
import com.github.braiso22.mixedmeals.wok.domain.items.WokItems
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents.ModifyEntries
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.world.food.FoodProperties
import net.minecraft.world.item.CreativeModeTabs
import net.minecraft.world.item.Item

object FabricWokItemsRegistry : WokItemsRegistry {

    lateinit var GARBAGE: Item
        private set
    lateinit var SANDWICH: Item
        private set
    lateinit var STEW: Item
        private set
    lateinit var SALAD: Item
        private set
    lateinit var FRUIT_SALAD: Item
        private set

    fun initialize() {
        register()
    }

    override fun register() {
        GARBAGE = WokItems.GARBAGE.register()
        SANDWICH = WokItems.SANDWICH.register()
        STEW = WokItems.STEW.register()
        SALAD = WokItems.SALAD.register()
        FRUIT_SALAD = WokItems.FRUIT_SALAD.register()

        val items = listOf(GARBAGE, SANDWICH, STEW, SALAD, FRUIT_SALAD)

        items.forEach { item ->
            ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS)
                .register(ModifyEntries { itemGroup: FabricItemGroupEntries? -> itemGroup?.accept(item) })
        }
    }
}

private fun ItemDescriptor.register(): Item {
    val itemKey = ResourceKey.create(
        Registries.ITEM,
        Identifier.fromNamespaceAndPath(MOD_ID, "${this.id}")
    )

    val properties = Item.Properties()
        .setId(itemKey)
        .food(FoodProperties.Builder().build())
        .stacksTo(this.maxStackSize)

    val item = Item(properties)

    return Registry.register(BuiltInRegistries.ITEM, itemKey, item)
}
