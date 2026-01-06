package com.github.braiso22.mixedmeals.wok.domain.items

import com.github.braiso22.mixedmeals.wok.domain.MinecraftId


enum class WokItem(val id: MinecraftId) {
    GARBAGE(MinecraftId("garbage_item")),
    SANDWICH(MinecraftId("sandwich_item")),
    STEW(MinecraftId("stew_item")),
    SALAD(MinecraftId("salad_item")),
    FRUIT_SALAD(MinecraftId("fruit_salad_item")),
}