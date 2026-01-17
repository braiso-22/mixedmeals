package wok.domain
import com.github.braiso22.mixedmeals.domain.CookResult
import com.github.braiso22.mixedmeals.domain.Dish
import com.github.braiso22.mixedmeals.domain.DishType
import com.github.braiso22.mixedmeals.domain.Ingredient
import com.github.braiso22.mixedmeals.domain.IngredientTag
import com.github.braiso22.mixedmeals.domain.OutPutBottles
import com.github.braiso22.mixedmeals.domain.Wok
import com.github.braiso22.mixedmeals.domain.effect.Amplifier
import com.github.braiso22.mixedmeals.domain.effect.Duration
import com.github.braiso22.mixedmeals.domain.effect.MagicEffect
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class TestWok {

    private fun ingredient(
        id: String = "default-id",
        nutrition: Int = 1,
        saturation: Float = 1.75f,
        effects: List<MagicEffect> = emptyList(),
        tags: List<IngredientTag> = emptyList()
    ): Ingredient {
        return Ingredient(
            id = id,
            nutrition = nutrition,
            saturation = saturation,
            effects = effects,
            tags = tags
        )
    }

    private fun magicEffect(
        effectId: String = "regeneration",
        duration: Int = 10,
        amplifier: Int = 2,
    ): MagicEffect {
        return MagicEffect(
            effectId = effectId,
            duration = Duration(duration),
            amplifier = Amplifier(amplifier),
        )
    }

    @Test
    fun `wok can only contain 9 items as maximum`() {
        // arrange
        val ingredients = List(10) { ingredient() }
        // act - assert
        assertThrows<IllegalArgumentException> {
            Wok(ingredients)
        }
    }

    @Test
    fun `wok with 0 items works fine`() {
        val ingredients = List(0) { ingredient() }
        // act
        Wok(ingredients)
        // no assert
    }

    @Test
    fun `resolve dish returns null when wok is empty`() {
        // Arrange (Preparar)
        val wok = Wok(emptyList()) // Wok nuevo sin ingredientes

        // Act (Actuar)
        val result = wok.resolveDish()

        // Assert (Verificar)
        assertNull(result)
    }

    @Test
    fun `resolve dish returns Garbage when wok contains conflicting effects`() {
        // Arrange
        val ingredient1 = ingredient(
            id = "potion",
            effects = listOf(magicEffect("a"))
        )
        val ingredient2 = ingredient(
            id = "potion",
            effects = listOf(magicEffect("b"))
        )
        val wok = Wok(listOf(ingredient1, ingredient2))

        // Act
        val result = wok.resolveDish()

        // Assert
        assertEquals(Dish.GARBAGE, result)
    }

    @Test
    fun `potion without food returns garbage`() {
        val ingredients = List(2) {
            ingredient(
                id = "$it",
                tags = listOf(IngredientTag.POTION),
                effects = listOf(magicEffect())
            )
        }
        // act
        val wok = Wok(ingredients)
        val dish = wok.resolveDish()

        // no assert
        assertEquals(DishType.GARBAGE, dish?.type)
    }

    @Test
    fun `resolve dish returns valid Dish with correct stats summing ingredients`() {
        // Arrange
        val ingredient1 = ingredient(
            id = "steak",
            nutrition = 10,
            saturation = 5f,
            tags = listOf(IngredientTag.MEAT),
        )
        val ingredient2 = ingredient(
            id = "bread",
            nutrition = 6,
            saturation = 2f,
            tags = listOf(IngredientTag.BREAD),
        )
        val ingredient3 = ingredient(
            id = "potion",
            nutrition = 0,
            saturation = 0f,
            effects = listOf(magicEffect())
        )
        val wok = Wok(listOf(ingredient1, ingredient2, ingredient3))

        // Act
        val result = wok.resolveDish()

        // Assert
        requireNotNull(result)
        assertEquals(16, result.totalNutrition)
        assertEquals(7f, result.totalSaturation)
        assertEquals(magicEffect().effectId, result.effect?.effectId)
        assertEquals(magicEffect().amplifier.value, result.effect?.amplifier?.value)
        assertEquals(DishType.SANDWICH, result.type)
    }

    @Test
    fun `resolve dish returns steak with sum of potions`() {
        // Arrange
        val ingredient1 = ingredient(
            id = "steak",
            nutrition = 10,
            saturation = 5f,
            tags = listOf(IngredientTag.MEAT),
        )

        val effect1 = magicEffect(duration = 1, amplifier = 1)
        val effect2 = magicEffect(duration = 2, amplifier = 2)
        val effect3 = magicEffect(duration = 2, amplifier = 3)
        val ingredient2 = ingredient(
            id = "potion",
            nutrition = 0,
            saturation = 0f,
            effects = listOf(effect2)
        )
        val ingredient3 = ingredient(
            id = "potion",
            nutrition = 0,
            saturation = 0f,
            effects = listOf(effect3)
        )
        val ingredient4 = ingredient(
            id = "potion",
            nutrition = 0,
            saturation = 0f,
            effects = listOf(effect1)
        )
        val wok = Wok(listOf(ingredient1, ingredient2, ingredient3, ingredient4))

        // Act
        val result = wok.resolveDish()

        // Assert
        requireNotNull(result)
        assertEquals(10, result.totalNutrition)
        assertEquals(5f, result.totalSaturation)
        assertEquals(effect1.effectId, result.effect?.effectId)
        assertEquals(
            effect2.duration.value + effect1.duration.value + effect3.duration.value,
            result.effect?.duration?.value
        )
        assertEquals(effect3.amplifier.value + effect1.duration.value, result.effect?.amplifier?.value)
        assertEquals(DishType.STEW, result.type)
    }


    @Test
    fun `golden apple returns garbage`() {
        // Arrange
        val steak = ingredient(
            id = "steak",
            nutrition = 10,
            saturation = 5f,
            tags = listOf(IngredientTag.MEAT),
        )

        val effect1 = magicEffect(duration = 1, amplifier = 1)
        val effect2 = magicEffect(effectId = "fire_protection", duration = 2, amplifier = 2)
        val gapple = ingredient(
            id = "golden_apple",
            nutrition = 10,
            saturation = 10f,
            effects = listOf(effect1, effect2)
        )

        val wok = Wok(listOf(steak, gapple))

        // Act
        val result = wok.resolveDish()

        // Assert
        requireNotNull(result)
        assertEquals(DishType.GARBAGE, result.type)
    }

    @Test
    fun `resolve dish returns no effect with only food`() {
        val ing1 = ingredient()
        val ing2 = ingredient()

        val wok = Wok(listOf(ing2, ing1))
        val result = wok.resolveDish()

        assertNull(result?.effect)
    }

    @Test
    fun `only fruit returns fruit salad`() {
        val ing1 = ingredient(tags = listOf(IngredientTag.FRUIT))
        val ing2 = ingredient(tags = listOf(IngredientTag.FRUIT))

        val wok = Wok(listOf(ing2, ing1))
        val result = wok.resolveDish()

        assertEquals(DishType.FRUIT_SALAD, result?.type)
    }

    @Test
    fun `bread and fruit returns sandwich`() {
        val ing1 = ingredient(tags = listOf(IngredientTag.BREAD))
        val ing2 = ingredient(tags = listOf(IngredientTag.FRUIT))

        val wok = Wok(listOf(ing2, ing1))
        val result = wok.resolveDish()

        assertEquals(DishType.SANDWICH, result?.type)
    }

    @Test
    fun `vegetable and fruit returns salad`() {
        val ing1 = ingredient(tags = listOf(IngredientTag.VEGETABLE))
        val ing2 = ingredient(tags = listOf(IngredientTag.FRUIT))

        val wok = Wok(listOf(ing2, ing1))
        val result = wok.resolveDish()

        assertEquals(DishType.SALAD, result?.type)
    }

    @Test
    fun `cook returns a cook result of failure when no ingredients`() {
        val wok = Wok(emptyList())
        val result = wok.cook()
        assertTrue(result is CookResult.NoDishFound)
    }

    @Test
    fun `cook returns a cook result with updated values`() {
        val wok = Wok(listOf(ingredient(), ingredient(tags = listOf(IngredientTag.POTION))))
        val wokResult = wok.cook()

        assertTrue(wokResult is CookResult.Success)
        val wok2 = (wokResult as CookResult.Success).wok
        assertTrue(wok2.isEmpty)
        assertEquals(DishType.STEW, wok2.outputDish?.type)
        assertEquals(1, wok2.outputBottles.value)
    }

    @Test
    fun `Invalid wok fails`() {
        assertThrows(IllegalArgumentException::class.java) {
            Wok(emptyList(), outputBottles = OutPutBottles(-1))
        }
        assertThrows(IllegalArgumentException::class.java) {
            Wok(emptyList(), outputBottles = OutPutBottles(65))
        }
    }

    @Test
    fun `Cooking when slots empty returns failure result`() {
        val wok = Wok(listOf(ingredient(tags = listOf(IngredientTag.POTION))), outputBottles = OutPutBottles(64))
        val result = wok.cook()
        assertTrue(result is CookResult.OutputNotEmpty)

        val wok2 = Wok(listOf(ingredient()), outputDish = Dish.GARBAGE)
        val result2 = wok2.cook()
        assertTrue(result2 is CookResult.OutputNotEmpty)
    }
}