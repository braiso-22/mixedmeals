package com.github.braiso22.mixedmeals.wok.items

import java.util.stream.IntStream


@JvmInline
value class ItemId(val value: String) : CharSequence by value {
    override fun chars(): IntStream {
        return super.chars()
    }

    override fun codePoints(): IntStream {
        return super.codePoints()
    }

    init {
        val regex = "[a-zA-Z0-9_]+".toRegex()
        require(regex.matches(value)) {
            "id can only contain lowercase, underscore and numbers"
        }
    }
    override fun toString(): String = value
}

enum class WokItem(val id: ItemId) {
    WOK(ItemId("wok_item")),
}
