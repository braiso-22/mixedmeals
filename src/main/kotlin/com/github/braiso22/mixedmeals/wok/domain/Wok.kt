package com.github.braiso22.mixedmeals.wok.domain

import com.github.braiso22.mixedmeals.wok.domain.effect.Amplifier
import com.github.braiso22.mixedmeals.wok.domain.effect.Duration
import com.github.braiso22.mixedmeals.wok.domain.effect.MagicEffect

data class Wok(
    val ingredients: List<Ingredient>
) {
    init {
        require(ingredients.size <= 9) {
            "Wok can't handle more than 9 items"
        }
    }

    private val isEmpty = ingredients.isEmpty()

    private fun totalNutrition() = ingredients.sumOf { it.nutrition }

    private fun totalSaturation() = ingredients.sumOf { it.saturation.toDouble() }.toFloat()

    private fun totalEffect(): MagicEffect? {
        val effects = ingredients.flatMap { it.effects }
        if (effects.isEmpty()) {
            return null
        }
        val totalDurationValue = effects.sumOf { it.duration.value }

        // coverage not 100% because we check for empty list before
        val minAmplifier = effects.minOf { it.amplifier.value }
        val maxAmplifier = effects.maxOf { it.amplifier.value }

        // intended custom logic
        val amplifierValue = minAmplifier + maxAmplifier

        val resultEffect = MagicEffect(
            // can only sum effects of same tipe so this is fine
            effectId = effects.first().effectId,
            duration = Duration(totalDurationValue),
            amplifier = Amplifier(amplifierValue)
        )
        return resultEffect
    }

    private fun containsDifferentEffects(): Boolean {
        val uniqueEffectsCount = ingredients.asSequence()
            .flatMap {
                it.effects
            }.map {
                it.effectId
            }.distinct().count()
        return uniqueEffectsCount > 1
    }

    private val containsOnlyPotions: Boolean = ingredients.all { it.effects.isNotEmpty() }

    private fun getDishType(): DishType {
        return when {
            ingredients.any { it.containsTag(FoodTag.BREAD) } -> DishType.SANDWICH
            ingredients.any { it.containsTag(FoodTag.MEAT) } -> DishType.STEW
            ingredients.any { it.containsTag(FoodTag.VEGETABLE) } -> DishType.SALAD
            ingredients.any { it.containsTag(FoodTag.FRUIT) } -> DishType.FRUIT_SALAD
            else -> DishType.STEW
        }
    }

    fun resolveDish(): Dish? {
        val dish = when {
            this.isEmpty -> {
                null
            }

            // intended custom logic
            this.containsDifferentEffects() -> {
                Dish.GARBAGE
            }

            this.containsOnlyPotions -> {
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
