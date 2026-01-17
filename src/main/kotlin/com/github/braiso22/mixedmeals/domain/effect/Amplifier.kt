package com.github.braiso22.mixedmeals.domain.effect

@JvmInline
value class Amplifier(val value: Int) {
    init {
        require(value > 0){
            "Amplifier has to be positive"
        }
    }
}