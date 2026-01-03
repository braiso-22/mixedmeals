package com.github.braiso22.mixedmeals.wok.domain

data class MagicEffect(
    val effectId: String,
    val duration: EffectDuration,
    val amplifier: Amplifier
)

@JvmInline
value class EffectDuration(val value: Int) {
    init {
        require(value >= 0){
            "Duration of effect cannot be negative"
        }
    }
}

@JvmInline
value class Amplifier(val value: Int) {
    init {
        require(value >= 0){
            "Duration of effect cannot be negative"
        }
    }
}