package mixedmeals.gametest

import mixedmeals.MixedMeals
import mixedmeals.ModContent
import mixedmeals.wok.WOK_INPUT_SLOTS
import mixedmeals.wok.WOK_OUTPUT_BOTTLE_SLOT
import mixedmeals.wok.WOK_OUTPUT_DISH_SLOT
import mixedmeals.wok.WokBlockEntity
import mixedmeals.wok.WokMenu
import net.fabricmc.fabric.api.gametest.v1.GameTest
import net.minecraft.core.BlockPos
import net.minecraft.core.component.DataComponents
import net.minecraft.core.registries.Registries
import net.minecraft.gametest.framework.GameTestHelper
import net.minecraft.resources.ResourceKey
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.inventory.ContainerInput
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.item.alchemy.PotionContents
import net.minecraft.world.item.alchemy.Potions
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect

/**
 * End-to-end tests of the wok in a real server: the block ticks as in the game.
 * Behaviour of version 0.1.0, kept by the migration to the template (docs/requisitos/).
 */
class WokGameTests {
    private val wokPos = BlockPos(1, 1, 1)

    /** A wok placed in the test area, with [inputs] in its first slots. */
    private fun wokWith(helper: GameTestHelper, vararg inputs: ItemStack): WokBlockEntity {
        helper.setBlock(wokPos, ModContent.WOK)
        val wok = helper.getBlockEntity(wokPos, WokBlockEntity::class.java)
        inputs.forEachIndexed { slot, stack -> wok.inventory.setItem(slot, stack) }
        return wok
    }

    private fun potion(potion: net.minecraft.core.Holder<net.minecraft.world.item.alchemy.Potion>): ItemStack =
        PotionContents.createItemStack(Items.POTION, potion)

    private fun nutrition(stack: ItemStack): Int = stack.get(DataComponents.FOOD)!!.nutrition()
    private fun saturation(stack: ItemStack): Float = stack.get(DataComponents.FOOD)!!.saturation()

    private fun WokBlockEntity.dish(): ItemStack = inventory.getItem(WOK_OUTPUT_DISH_SLOT)
    private fun WokBlockEntity.bottles(): ItemStack = inventory.getItem(WOK_OUTPUT_BOTTLE_SLOT)

    // Marked for removal in Minecraft with no replacement yet: kept in one place.
    @Suppress("DEPRECATION")
    private fun mockPlayer(helper: GameTestHelper): ServerPlayer = helper.makeMockServerPlayerInLevel()

    private fun <T> GameTestHelper.assertEquals(actual: T, expected: T, what: String) =
        assertTrue(actual == expected, "$what: expected $expected, got $actual")

    @GameTest(maxTicks = 300)
    fun cookingTurnsTheIngredientsIntoADishWithTheirStats(helper: GameTestHelper) {
        val bread = ItemStack(Items.BREAD)
        val beef = ItemStack(Items.COOKED_BEEF)
        val wok = wokWith(helper, bread.copy(), beef.copy())

        helper.runAfterDelay(WokBlockEntity.COOK_TIME - 20L) {
            helper.assertTrue(wok.dish().isEmpty, "the dish takes ${WokBlockEntity.COOK_TIME} ticks")
        }
        helper.runAfterDelay(WokBlockEntity.COOK_TIME + 5L) {
            val dish = wok.dish()
            helper.assertEquals(dish.item, ModContent.SANDWICH, "bread makes a sandwich")
            helper.assertEquals(nutrition(dish), nutrition(bread) + nutrition(beef), "nutrition is the sum")
            helper.assertEquals(saturation(dish), saturation(bread) + saturation(beef), "saturation is the sum")
            helper.assertTrue((0 until WOK_INPUT_SLOTS).all { wok.inventory.getItem(it).isEmpty }, "one of each input is used")
            val lore = dish.get(DataComponents.LORE)!!.lines()
            helper.assertEquals(lore.size, 2, "tooltip lines: one per ingredient")
            helper.assertFalse(dish.has(DataComponents.ENCHANTMENT_GLINT_OVERRIDE), "no glint without an effect")
            helper.succeed()
        }
    }

    @GameTest(maxTicks = 300)
    fun potionsOfTheSameEffectAddUpAndGiveBackTheBottles(helper: GameTestHelper) {
        val nightVision = potion(Potions.NIGHT_VISION)
        val potionDuration = nightVision.get(DataComponents.POTION_CONTENTS)!!.allEffects.first().duration
        val wok = wokWith(helper, ItemStack(Items.BREAD), nightVision.copy(), nightVision.copy())

        helper.runAfterDelay(WokBlockEntity.COOK_TIME + 5L) {
            val dish = wok.dish()
            helper.assertEquals(dish.item, ModContent.SANDWICH, "dish")
            val effects = dish.get(DataComponents.CONSUMABLE)!!.onConsumeEffects()
                .filterIsInstance<ApplyStatusEffectsConsumeEffect>().flatMap { it.effects() }
            helper.assertEquals(effects.size, 1, "one effect")
            val effect = effects.single()
            helper.assertTrue(effect.effect.`is`(MobEffects.NIGHT_VISION), "the potions' effect")
            helper.assertEquals(effect.duration, potionDuration * 2, "durations add up")
            // Amplifiers (1-based in the domain): smallest + largest = 2, so level II
            helper.assertEquals(effect.amplifier, 1, "amplifier")
            helper.assertEquals(dish.get(DataComponents.ENCHANTMENT_GLINT_OVERRIDE), true, "glint")
            helper.assertEquals(wok.bottles().item, Items.GLASS_BOTTLE, "bottles back")
            helper.assertEquals(wok.bottles().count, 2, "one bottle per potion")
            helper.succeed()
        }
    }

    @GameTest(maxTicks = 300)
    fun differentEffectsMakeGarbage(helper: GameTestHelper) {
        val wok = wokWith(helper, ItemStack(Items.BREAD), potion(Potions.NIGHT_VISION), potion(Potions.SWIFTNESS))

        helper.runAfterDelay(WokBlockEntity.COOK_TIME + 5L) {
            helper.assertEquals(wok.dish().item, ModContent.GARBAGE, "dish")
            helper.assertEquals(nutrition(wok.dish()), 1, "garbage nutrition")
            helper.succeed()
        }
    }

    @GameTest(maxTicks = 500)
    fun equalDishesStackInTheOutput(helper: GameTestHelper) {
        val wok = wokWith(helper, ItemStack(Items.BREAD, 2))

        helper.runAfterDelay(2L * WokBlockEntity.COOK_TIME + 10L) {
            helper.assertEquals(wok.dish().item, ModContent.SANDWICH, "dish")
            helper.assertEquals(wok.dish().count, 2, "both dishes in one stack")
            helper.assertTrue(wok.inventory.getItem(0).isEmpty, "both breads used")
            helper.succeed()
        }
    }

    @GameTest
    fun onlyFoodAndPotionsGoIntoTheWok(helper: GameTestHelper) {
        val wok = wokWith(helper)
        val player = mockPlayer(helper)
        val menu = WokMenu(0, player.inventory, wok.inventory, wok.data)

        menu.setCarried(ItemStack(Items.DIRT))
        menu.clicked(0, 0, ContainerInput.PICKUP, player)
        helper.assertTrue(wok.inventory.getItem(0).isEmpty, "dirt stays out")
        helper.assertEquals(menu.carried.item, Items.DIRT, "dirt stays on the cursor")

        menu.setCarried(ItemStack(Items.APPLE))
        menu.clicked(0, 0, ContainerInput.PICKUP, player)
        helper.assertEquals(wok.inventory.getItem(0).item, Items.APPLE, "food goes in")

        menu.setCarried(potion(Potions.NIGHT_VISION))
        menu.clicked(1, 0, ContainerInput.PICKUP, player)
        helper.assertEquals(wok.inventory.getItem(1).item, Items.POTION, "potions go in")
        helper.succeed()
    }

    @GameTest
    fun shiftClickMovesFoodIntoTheWok(helper: GameTestHelper) {
        val wok = wokWith(helper)
        val player = mockPlayer(helper)
        val menu = WokMenu(0, player.inventory, wok.inventory, wok.data)
        player.inventory.setItem(0, ItemStack(Items.CARROT, 3)) // hotbar slot 0: menu slot 38

        menu.quickMoveStack(player, 38)
        helper.assertEquals(wok.inventory.getItem(0).item, Items.CARROT, "carrots in the first input")
        helper.assertEquals(wok.inventory.getItem(0).count, 3, "all of them")
        helper.succeed()
    }

    @GameTest
    fun usingTheWokOpensItsMenu(helper: GameTestHelper) {
        wokWith(helper)
        val player = mockPlayer(helper)

        helper.useBlock(wokPos, player)
        helper.assertTrue(player.containerMenu is WokMenu, "the wok menu is open")
        helper.succeed()
    }

    @GameTest
    fun theWokCanBeCraftedOverEitherCampfire(helper: GameTestHelper) {
        val recipes = helper.level.server.recipeManager
        for (campfire in listOf("campfire", "soul_campfire")) {
            val id = MixedMeals.id("block.mixed_meals.wokblock.minecraft.$campfire")
            helper.assertTrue(recipes.byKey(ResourceKey.create(Registries.RECIPE, id)).isPresent, "recipe $id")
        }
        helper.succeed()
    }
}
