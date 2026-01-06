package com.github.braiso22.mixedmeals.wok.application

import com.github.braiso22.mixedmeals.wok.domain.blocks.WokBlock
import kotlin.enums.EnumEntries

interface WokBlocksRegistry {
    val wokBlocks: EnumEntries<WokBlock>
        get() = WokBlock.entries

    fun register()
}