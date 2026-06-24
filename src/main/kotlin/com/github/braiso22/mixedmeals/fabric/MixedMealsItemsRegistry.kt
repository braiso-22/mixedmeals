package com.github.braiso22.mixedmeals.fabric

import com.github.braiso22.mixedmeals.domain.items.ItemDescriptor
import com.github.braiso22.mixedmeals.domain.items.WokItems
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.world.food.FoodProperties
import net.minecraft.world.item.Item

object MixedMealsItemsRegistry {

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

    fun initialize(log: (String) -> Unit) {
        log("Loading mixed meals items")
        register()
    }

    fun register() {
        GARBAGE = WokItems.GARBAGE.register()
        SANDWICH = WokItems.SANDWICH.register()
        STEW = WokItems.STEW.register()
        SALAD = WokItems.SALAD.register()
        FRUIT_SALAD = WokItems.FRUIT_SALAD.register()

        val items = listOf(GARBAGE, SANDWICH, STEW, SALAD, FRUIT_SALAD)

        val ingredients = ResourceKey.create(
            Registries.CREATIVE_MODE_TAB,
            Identifier.withDefaultNamespace("ingredients")
        )
        CreativeModeTabEvents.modifyOutputEvent(ingredients)
            .register { output -> items.forEach { output.accept(it) } }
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
