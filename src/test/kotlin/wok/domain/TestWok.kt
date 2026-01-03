package wok.domain

import com.github.braiso22.mixedmeals.wok.domain.Ingredient
import com.github.braiso22.mixedmeals.wok.domain.Wok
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
}