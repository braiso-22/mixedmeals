package com.github.braiso22.mixedmeals.wok.domain

data class Ingredient(
    val id: String,
    val nutrition: Int,
    val saturation: Float,
    val effects: List<MagicEffect>
) {
    val hasEffects = effects.count() > 0
}