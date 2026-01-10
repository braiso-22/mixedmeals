package com.github.braiso22.mixedmeals.wok.domain.items

import com.github.braiso22.mixedmeals.wok.domain.MinecraftId

data class ItemDescriptor(
    val id: MinecraftId,
    val maxStackSize: Int = 64
)
