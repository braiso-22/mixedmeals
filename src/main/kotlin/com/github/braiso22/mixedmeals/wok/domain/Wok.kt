package com.github.braiso22.mixedmeals.wok.domain

import com.github.braiso22.mixedmeals.wok.domain.effect.Amplifier
import com.github.braiso22.mixedmeals.wok.domain.effect.Duration
import com.github.braiso22.mixedmeals.wok.domain.effect.MagicEffect

data class Wok(
    val ingredients: List<Ingredient>,
    val outputDish: Dish? = null,
    val outputBottles: OutPutBottles = OutPutBottles(0)
) {
    init {
        require(ingredients.size in 0..9) {
            "Wok can't handle more than 9 items"
        }
    }

    val isEmpty = ingredients.isEmpty()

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
        val amplifierValue = if (effects.size > 1) minAmplifier + maxAmplifier else maxAmplifier

        val resultEffect = MagicEffect(
            // can only sum effects of same type so this is fine
            effectId = effects.first().effectId,
            duration = Duration(totalDurationValue),
            amplifier = Amplifier(amplifierValue)
        )
        return resultEffect
    }

    private fun totalPotions(): Int = ingredients.count { it.containsTag(IngredientTag.POTION) }
    private val containsOnlyPotions: Boolean = ingredients.size == totalPotions()

    private fun containsDifferentEffects(): Boolean {
        val uniqueEffectsCount = ingredients.asSequence()
            .flatMap {
                it.effects
            }.map {
                it.effectId
            }.distinct().count()
        return uniqueEffectsCount > 1
    }


    private fun getDishType(): DishType {
        return when {
            ingredients.any { it.containsTag(IngredientTag.BREAD) } -> DishType.SANDWICH
            ingredients.any { it.containsTag(IngredientTag.MEAT) } -> DishType.STEW
            ingredients.any { it.containsTag(IngredientTag.VEGETABLE) } -> DishType.SALAD
            ingredients.any { it.containsTag(IngredientTag.FRUIT) } -> DishType.FRUIT_SALAD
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

    fun cook(): Result<Wok> {
        if (this.outputDish != null) {
            return Result.failure(IllegalStateException("Output dish not null"))
        }

        val dish = this.resolveDish()
            ?: return Result.failure(IllegalStateException("No dish found"))

        val outputBottles = try {
            OutPutBottles(this.totalPotions() + this.outputBottles.value)
        } catch (e: Exception) {
            return Result.failure(e)
        }

        return Result.success(
            Wok(
                ingredients = emptyList(),
                outputDish = dish,
                outputBottles = outputBottles,
            )
        )
    }
}
