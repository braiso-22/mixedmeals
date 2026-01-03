package com.github.braiso22.mixedmeals.wok.domain

data class Dish(
    val type: DishType,
    val totalNutrition: Int,
    val totalSaturation: Float,
    val effect: MagicEffect?
)