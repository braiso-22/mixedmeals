package com.github.braiso22.mixedmeals.domain

import com.github.braiso22.mixedmeals.domain.effect.MagicEffect

data class Dish(
    val type: DishType,
    val totalNutrition: Int,
    val totalSaturation: Float,
    val effect: MagicEffect?
) {
    companion object {
        val GARBAGE = Dish(
            type = DishType.GARBAGE,
            totalNutrition = 1,
            totalSaturation = 0.5f,
            effect = null,
        )
    }
}
