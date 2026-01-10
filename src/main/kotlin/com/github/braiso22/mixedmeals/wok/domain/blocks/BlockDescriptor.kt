package com.github.braiso22.mixedmeals.wok.domain.blocks

import com.github.braiso22.mixedmeals.wok.domain.MinecraftId

data class BlockDescriptor(
    val id: MinecraftId,
    val hardness: Float = 1.0f,
    val resistance: Float = 1.0f,
    val requiresTool: Boolean = false,
)
