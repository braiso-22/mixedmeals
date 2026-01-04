package com.github.braiso22.mixedmeals.wok.domain

import com.github.braiso22.mixedmeals.wok.domain.effect.MagicEffect

data class Dish(
    val type: DishType,
    val totalNutrition: Int,
    val totalSaturation: Float,
    val effect: MagicEffect?
)