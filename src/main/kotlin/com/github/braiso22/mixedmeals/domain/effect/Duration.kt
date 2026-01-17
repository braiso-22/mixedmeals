package com.github.braiso22.mixedmeals.domain.effect

@JvmInline
value class Duration(val value: Int) {
    init {
        require(value >= 0){
            "Duration of effect cannot be negative"
        }
    }
}