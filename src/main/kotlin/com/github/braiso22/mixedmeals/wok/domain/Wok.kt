package com.github.braiso22.mixedmeals.wok.domain

import com.github.braiso22.mixedmeals.wok.domain.effect.Amplifier
import com.github.braiso22.mixedmeals.wok.domain.effect.Duration
import com.github.braiso22.mixedmeals.wok.domain.effect.MagicEffect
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

    fun isEmpty() = ingredients.count() == 0

    fun totalNutrition() = ingredients.sumOf { it.nutrition }

    fun totalSaturation() = ingredients.sumOf { it.saturation.toDouble() }.toFloat()

    fun totalEffect(): MagicEffect? {
        if (noEffects()) {
            return null
        }
        if (containsDifferentEffects()) {
            return null
        }

        val effects = ingredients.flatMap { it.effects }

        val totalDurationValue = effects.sumOf { it.duration.value }

        val minAmplifier = effects.minOf { it.amplifier.value }
        val maxAmplifier = effects.maxOf { it.amplifier.value }

        val amplifierValue = minAmplifier + maxAmplifier

        val resultEffect = MagicEffect(
            effectId = effects.first().effectId,
            duration = Duration(totalDurationValue),
            amplifier = Amplifier(amplifierValue)
        )
        return resultEffect
    }

    private fun anyEffects() = ingredients.flatMap {
        it.effects
    }.count() > 0

    private fun noEffects() = !anyEffects()

    fun containsDifferentEffects(): Boolean {
        val uniqueEffectsCount = ingredients.flatMap {
            it.effects
        }.map {
            it.effectId
        }.distinct().count()
        return uniqueEffectsCount > 0 && uniqueEffectsCount > 1
    }

    fun containsOnlyPotions(): Boolean = ingredients.all { it.effects.isNotEmpty() }

    fun getDishType(): DishType {
        return when {
            ingredients.any { it.containsTag(FoodTag.BREAD) } -> DishType.SANDWICH
            ingredients.any { it.containsTag(FoodTag.MEAT) } -> DishType.STEW
            ingredients.any { it.containsTag(FoodTag.VEGETABLE) } -> DishType.SALAD
            ingredients.any { it.containsTag(FoodTag.FRUIT) } -> DishType.FRUIT_SALAD
            else -> DishType.STEW
        }
    }

    fun cook(): Dish? {
        val dish = when {
            this.isEmpty() -> {
                null
            }

            this.containsDifferentEffects() -> {
                Dish.GARBAGE
            }

            this.containsOnlyPotions() -> {
                Dish.GARBAGE
            }

            else -> {
                Dish(
                    type = this.getDishType(),
                    totalNutrition = this.totalNutrition(),
                    totalSaturation = this.totalSaturation(),
                    effect = this.totalEffect()
                )
            }
        }
        return dish
    }
}
