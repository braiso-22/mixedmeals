package com.github.braiso22.mixedmeals.wok.domain

import kotlin.collections.map

@JvmInline
value class Wok(
    val ingredients: List<Ingredient>
) {
    init {
        require(ingredients.size <= 9) {
            "Wok can't handle more than 9 items"
        }
    }

    fun totalNutrition() = ingredients.sumOf { it.nutrition }

    fun totalSaturation() = ingredients.sumOf { it.saturation.toDouble() }.toFloat()

    fun containsDifferentPotions(): Boolean {
        val uniqueEffectsCount = ingredients.flatMap {
            it.effects
        }.map {
            it.effectId
        }.distinct().count()
        return uniqueEffectsCount > 1
    }
}
