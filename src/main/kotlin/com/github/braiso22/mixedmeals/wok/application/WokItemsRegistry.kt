package com.github.braiso22.mixedmeals.wok.application

import com.github.braiso22.mixedmeals.wok.domain.items.WokItem
import kotlin.enums.EnumEntries


interface WokItemsRegistry {
    val wokItems: EnumEntries<WokItem>
        get() = WokItem.entries

    fun register()
}