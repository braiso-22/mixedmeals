package mixedmeals.domain

import mixedmeals.domain.effect.MagicEffect


data class Ingredient(
    val id: String,
    val nutrition: Int,
    val saturation: Float,
    val effects: List<MagicEffect>,
    val tags: List<IngredientTag>
) {
    fun containsTag(food: IngredientTag): Boolean = tags.contains(food)
}