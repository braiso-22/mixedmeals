package wok.domain

import com.github.braiso22.mixedmeals.wok.domain.Ingredient
import com.github.braiso22.mixedmeals.wok.domain.Wok
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class TestWok {
    @Test
    fun `wok can only contain 9 items as maximum`() {
        // arrange
        val ingredients = List(10) {
            Ingredient(
                id = "mattis",
                nutrition = 2706,
                saturation = 2.3f,
                effects = listOf()
            )
        }
        // act - assert
        assertThrows<IllegalArgumentException> {
            Wok(ingredients)
        }
    }

    @Test
    fun `wok with 0 items works fine`() {
        val ingredients = List(0) {
            Ingredient(
                id = "mattis",
                nutrition = 2706,
                saturation = 2.3f,
                effects = listOf()
            )
        }
        // act
        Wok(ingredients)
        // no assert
    }

    @Test
    fun `wok gives totalNutrition`() {
        val ingredients = List(2) {
            Ingredient(
                id = "$it",
                nutrition = 1,
                saturation = 2.3f,
                effects = listOf()
            )
        }
        // act
        val wok = Wok(ingredients)
        val result = wok.totalNutrition()
        // no assert
        assertEquals(2, result)
    }

    @Test
    fun `wok gives totalSaturation`() {
        val ingredients = List(2) {
            Ingredient(
                id = "$it",
                nutrition = 1,
                saturation = 1.75f,
                effects = listOf()
            )
        }
        // act
        val wok = Wok(ingredients)
        val result = wok.totalSaturation()
        // no assert
        assertEquals(3.5f, result)
    }

    @Test
    fun `when duplicated potion doesn't contain different return false`() {
        val ingredients = List(2) {
            Ingredient(
                id = "$it",
                nutrition = 1,
                saturation = 1.75f,
                effects = listOf(nightVisionEffect)
            )
        }
        // act
        val wok = Wok(ingredients)
        val noDifferentPotions = !wok.containsDifferentPotions()

        // no assert
        assertTrue(noDifferentPotions)
    }

    @Test
    fun `when two potions contain different return true`() {
        // arrange
        val ingredient1 = Ingredient(
            id = "potion",
            nutrition = 0,
            saturation = 0.0f,
            effects = listOf(nightVisionEffect)
        )
        val ingredient2 = Ingredient(
            id = "potion",
            nutrition = 0,
            saturation = 0.0f,
            effects = listOf(regenerationEffect)
        )
        val wok = Wok(listOf(ingredient1, ingredient2))

        // act
        val containsDifferent = wok.containsDifferentPotions()

        // assert
        assertTrue(containsDifferent)
    }
}