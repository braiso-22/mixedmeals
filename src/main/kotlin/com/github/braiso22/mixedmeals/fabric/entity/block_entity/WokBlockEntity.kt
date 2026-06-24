package com.github.braiso22.mixedmeals.fabric.entity.block_entity

import com.github.braiso22.mixedmeals.domain.Dish
import com.github.braiso22.mixedmeals.domain.IngredientTag
import com.github.braiso22.mixedmeals.domain.Wok
import com.github.braiso22.mixedmeals.fabric.entity.MixedMealsEntitiesRegistry.WOK_BLOCK_ENTITY
import com.github.braiso22.mixedmeals.fabric.screen.PROGRESS_POSIBLE_STATUSES
import com.github.braiso22.mixedmeals.fabric.screen.WOK_INPUT_SLOTS
import com.github.braiso22.mixedmeals.fabric.screen.WOK_OUTPUT_BOTTLE_SLOT
import com.github.braiso22.mixedmeals.fabric.screen.WOK_OUTPUT_DISH_SLOT
import com.github.braiso22.mixedmeals.fabric.screen.WOK_SLOTS_NUMBER
import com.github.braiso22.mixedmeals.fabric.screen.WokMenu
import com.github.braiso22.mixedmeals.fabric.wok.DishItemFactory
import com.github.braiso22.mixedmeals.fabric.wok.IngredientMapper
import net.minecraft.ChatFormatting
import net.minecraft.core.BlockPos
import net.minecraft.core.NonNullList
import net.minecraft.core.component.DataComponents
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.network.chat.Component
import net.minecraft.world.ContainerHelper
import net.minecraft.world.MenuProvider
import net.minecraft.world.SimpleContainer
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.entity.player.Player
import net.minecraft.world.inventory.AbstractContainerMenu
import net.minecraft.world.inventory.SimpleContainerData
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.storage.ValueInput
import net.minecraft.world.level.storage.ValueOutput

class WokBlockEntity(
    position: BlockPos,
    state: BlockState
) : BlockEntity(WOK_BLOCK_ENTITY, position, state),
    MenuProvider {

    val inventory = SimpleContainer(WOK_SLOTS_NUMBER)
    val data = SimpleContainerData(PROGRESS_POSIBLE_STATUSES)

    override fun getDisplayName(): Component = Component.literal("Wok")

    override fun createMenu(
        syncId: Int,
        inventory: Inventory,
        player: Player
    ): AbstractContainerMenu {
        return WokMenu(
            syncId,
            inventory,
            this.inventory,
            this.data
        )
    }

    override fun loadAdditional(valueInput: ValueInput) {
        super.loadAdditional(valueInput)
        val list = NonNullList.withSize(WOK_SLOTS_NUMBER, ItemStack.EMPTY)
        ContainerHelper.loadAllItems(valueInput, list)
        for (i in 0 until WOK_SLOTS_NUMBER) {
            inventory.setItem(i, list[i])
        }
    }

    override fun saveAdditional(valueOutput: ValueOutput) {
        super.saveAdditional(valueOutput)
        val list = NonNullList.withSize(WOK_SLOTS_NUMBER, ItemStack.EMPTY)
        for (i in 0 until WOK_SLOTS_NUMBER) {
            list[i] = inventory.getItem(i)
        }
        ContainerHelper.saveAllItems(valueOutput, list)
    }

    /**
     * Whether the resolved [dish] (and any returned bottles) fit into the output slots.
     * The dish slot accepts the result if it is empty, or already holds the same dish type
     * with identical data components and room to grow, so equal dishes accumulate in one stack.
     */
    private fun canAccept(dish: Dish, bottles: Int, lore: List<Component>): Boolean {
        val result = DishItemFactory.create(dish, lore)
        // An empty result means the type doesn't map to a real item.
        if (result.isEmpty) return false

        val dishSlot = inventory.getItem(WOK_OUTPUT_DISH_SLOT)
        if (!dishSlot.isEmpty) {
            if (!ItemStack.isSameItemSameComponents(dishSlot, result)) return false
            if (dishSlot.count + result.count > dishSlot.maxStackSize) return false
        }

        if (bottles > 0) {
            val bottleSlot = inventory.getItem(WOK_OUTPUT_BOTTLE_SLOT)
            if (!bottleSlot.isEmpty) {
                if (bottleSlot.item != Items.GLASS_BOTTLE) return false
                if (bottleSlot.count + bottles > bottleSlot.maxStackSize) return false
            }
        }
        return true
    }

    /** Consumes one of each input, stacks the dish into the output and returns empty bottles. */
    private fun craft(dish: Dish, bottles: Int, lore: List<Component>) {
        for (i in 0 until WOK_INPUT_SLOTS) {
            if (!inventory.getItem(i).isEmpty) inventory.removeItem(i, 1)
        }

        val result = DishItemFactory.create(dish, lore)
        val dishSlot = inventory.getItem(WOK_OUTPUT_DISH_SLOT)
        if (dishSlot.isEmpty) {
            inventory.setItem(WOK_OUTPUT_DISH_SLOT, result)
        } else {
            dishSlot.grow(result.count)
        }

        if (bottles > 0) {
            val bottleSlot = inventory.getItem(WOK_OUTPUT_BOTTLE_SLOT)
            if (bottleSlot.isEmpty) {
                inventory.setItem(WOK_OUTPUT_BOTTLE_SLOT, ItemStack(Items.GLASS_BOTTLE, bottles))
            } else {
                bottleSlot.grow(bottles)
            }
        }
    }

    companion object {
        /** Ticks the cooking progress until the dish is ready, then crafts it. */
        const val COOK_TIME = 200

        fun tick(level: Level, pos: BlockPos, state: BlockState, entity: WokBlockEntity) {
            if (level.isClientSide) return

            val ingredients = (0 until WOK_INPUT_SLOTS)
                .mapNotNull { IngredientMapper.toIngredient(entity.inventory.getItem(it)) }
            val dish = if (ingredients.isEmpty()) null
            else runCatching { Wok(ingredients).resolveDish() }.getOrNull()
            val bottles = ingredients.count { it.containsTag(IngredientTag.POTION) }
            val lore = if (dish != null) buildLore(entity, dish) else emptyList()

            if (dish != null && entity.canAccept(dish, bottles, lore)) {
                entity.data.set(1, COOK_TIME)
                val progress = entity.data.get(0) + 1
                if (progress >= COOK_TIME) {
                    entity.craft(dish, bottles, lore)
                    entity.data.set(0, 0)
                } else {
                    entity.data.set(0, progress)
                }
                entity.setChanged()
            } else if (entity.data.get(0) != 0 || entity.data.get(1) != 0) {
                entity.data.set(0, 0)
                entity.data.set(1, 0)
                entity.setChanged()
            }
        }

        /**
         * Tooltip lines for the dish: the granted effect first (purple), then how many of each
         * non-potion input it was made from (e.g. "x2 Bread"). Potions are represented by the
         * effect line instead of being listed as ingredients.
         */
        private fun buildLore(entity: WokBlockEntity, dish: Dish): List<Component> {
            val lines = mutableListOf<Component>()
            dish.effect?.let { effect -> DishItemFactory.effectLore(effect)?.let(lines::add) }

            val counts = linkedMapOf<Item, Int>()
            for (i in 0 until WOK_INPUT_SLOTS) {
                val stack = entity.inventory.getItem(i)
                if (stack.isEmpty) continue
                if (stack.has(DataComponents.POTION_CONTENTS)) continue
                counts[stack.item] = (counts[stack.item] ?: 0) + 1
            }
            // Sort by item id so the same ingredients always produce identical lore (lets dishes stack).
            counts.entries
                .sortedBy { BuiltInRegistries.ITEM.getKey(it.key).toString() }
                .forEach { (item, amount) ->
                    lines.add(
                        Component.literal("x$amount ")
                            .append(ItemStack(item).hoverName)
                            .withStyle(ChatFormatting.GRAY)
                    )
                }
            return lines
        }
    }
}
