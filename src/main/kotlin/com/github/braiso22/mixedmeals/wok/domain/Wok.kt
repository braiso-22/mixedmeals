package com.github.braiso22.mixedmeals.wok.domain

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

    fun containsSeveralPotions() = ingredients.count { it.hasEffects } > 1
}
