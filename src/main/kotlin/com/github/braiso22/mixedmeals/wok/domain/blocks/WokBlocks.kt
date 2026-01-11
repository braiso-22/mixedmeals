package com.github.braiso22.mixedmeals.wok.domain.blocks

import com.github.braiso22.mixedmeals.wok.domain.MinecraftId

object WokBlocks {
    val WOK = BlockDescriptor(
        id = MinecraftId("wok"),
        hardness = 2.0f,
        resistance = 3.0f,
        requiresTool = true
    )
}
