package com.github.braiso22.mixedmeals.wok.application

import com.github.braiso22.mixedmeals.wok.items.WokItem
import kotlin.enums.EnumEntries


interface WokItemsRegistry {
    fun register(entries: EnumEntries<WokItem> = WokItem.entries)
}