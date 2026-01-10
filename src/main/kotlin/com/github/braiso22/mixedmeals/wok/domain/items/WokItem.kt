package com.github.braiso22.mixedmeals.wok.domain.items

import com.github.braiso22.mixedmeals.wok.domain.MinecraftId


enum class WokItem(val descriptor: ItemDescriptor) {
    GARBAGE(ItemDescriptor(MinecraftId("garbage_item"))),
    SANDWICH(ItemDescriptor(MinecraftId("sandwich_item"))),
    STEW(ItemDescriptor(MinecraftId("stew_item"))),
    SALAD(ItemDescriptor(MinecraftId("salad_item"))),
    FRUIT_SALAD(ItemDescriptor(MinecraftId("fruit_salad_item"))),
}
