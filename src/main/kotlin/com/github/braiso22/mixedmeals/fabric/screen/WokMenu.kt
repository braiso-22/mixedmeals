package com.github.braiso22.mixedmeals.fabric.screen

import com.github.braiso22.mixedmeals.fabric.MOD_ID
import net.minecraft.core.Registry
import net.minecraft.core.component.DataComponents
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.Identifier
import net.minecraft.world.Container
import net.minecraft.world.SimpleContainer
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.entity.player.Player
import net.minecraft.world.flag.FeatureFlags
import net.minecraft.world.inventory.AbstractContainerMenu
import net.minecraft.world.inventory.ContainerData
import net.minecraft.world.inventory.FurnaceResultSlot
import net.minecraft.world.inventory.MenuType
import net.minecraft.world.inventory.SimpleContainerData
import net.minecraft.world.inventory.Slot
import net.minecraft.world.item.ItemStack

const val WOK_SLOTS_NUMBER = 11
const val WOK_INPUT_SLOTS = 9
const val WOK_OUTPUT_DISH_SLOT = 9
const val WOK_OUTPUT_BOTTLE_SLOT = 10
const val PROGRESS_POSIBLE_STATUSES = 2

/** The wok only accepts edible items (food) or potions as ingredients. */
fun isWokIngredient(stack: ItemStack): Boolean =
    stack.has(DataComponents.FOOD) || stack.has(DataComponents.POTION_CONTENTS)

class WokMenu(
    syncId: Int,
    playerInventory: Inventory,
    private val container: Container = SimpleContainer(WOK_SLOTS_NUMBER),
    private val data: ContainerData = SimpleContainerData(PROGRESS_POSIBLE_STATUSES)
) : AbstractContainerMenu(ModMenus.WOK_MENU, syncId) {
    init {
        checkContainerSize(container, WOK_SLOTS_NUMBER)

        this.addDataSlots(data)

        // 3. Inform the Menu about the container so it can sync items
        container.startOpen(playerInventory.player)

        // --- Layout Configuration ---
        // Input Slots (3x3 Grid) - Indices 0 to 8
        // Starting at x=30, y=17 (Adjust x/y to match your texture)
        val inputStartX = 35
        val inputStartY = 17

        val slots = (0..8).map { i ->
            val row = i / 3 // División entera para obtener la fila (0, 1, 2)
            val col = i % 3 // Módulo para obtener la columna (0, 1, 2)
            object : Slot(
                container,
                i, // El índice es directo 'i', no hace falta 'col + row * 3'
                inputStartX + col * 18,
                inputStartY + row * 18
            ) {
                // El wok solo admite comida o pociones como ingredientes.
                override fun  mayPlace(stack: ItemStack): Boolean = isWokIngredient(stack)
            }
        }
        slots.forEach { this.addSlot(it) }


        // Output Slots (2 Slots) - Indices 9 and 10
        // Placed to the right of the grid
        this.addSlot(FurnaceResultSlot(playerInventory.player, container, 9, 120, 35))
        this.addSlot(FurnaceResultSlot(playerInventory.player, container, 10, 142, 35))

        // --- Player Inventory ---
        addPlayerInventory(playerInventory)
        addPlayerHotbar(playerInventory)
    }

    // --- Data Access for Screen (Progress Bar) ---
    val progress: Int
        get() = data.get(0)

    val maxProgress: Int
        get() = data.get(1)

    // Calculate progress arrow scale (e.g., for a 24-pixel arrow)
    fun getScaledProgress(scalePixels: Int): Int {
        val prog = data.get(0)
        val max = data.get(1)
        return if (max != 0 && prog != 0) prog * scalePixels / max else 0
    }

    // --- Validation ---
    override fun stillValid(player: Player): Boolean {
        return container.stillValid(player)
    }

    // --- Quick Move / Shift-Click Logic ---
    override fun quickMoveStack(player: Player, index: Int): ItemStack {
        val slot = slots[index]

        if (!slot.hasItem())
            return ItemStack.EMPTY

        val slotStack = slot.item
        val itemStack = slotStack.copy()

        // Slot Indices:
        // 0-8: Inputs
        // 9-10: Outputs
        // 11-37: Player Inventory
        // 38-46: Player Hotbar

        if (index in 9..10) {
            // 1. Is it an Output Slot? -> Move to Player Inventory
            if (!this.moveItemStackTo(slotStack, 11, 47, true)) {
                return ItemStack.EMPTY
            }
            slot.onQuickCraft(slotStack, itemStack)
        } else if (index in 0..8) {
            // 2. Is it an Input Slot? -> Move to Player Inventory
            if (!this.moveItemStackTo(slotStack, 11, 47, false)) {
                return ItemStack.EMPTY
            }
        } else {
            // 3. Is it Player Inventory? -> Try to move to Inputs
            if (index in 11..46) {
                // Try to move into Input slots (0-8)
                if (!this.moveItemStackTo(slotStack, 0, 9, false)) {
                    return ItemStack.EMPTY
                }
            }
        }

        if (slotStack.isEmpty) {
            slot.set(ItemStack.EMPTY)
        } else {
            slot.setChanged()
        }

        if (slotStack.count == itemStack.count) {
            return ItemStack.EMPTY
        }

        slot.onTake(player, slotStack)

        return itemStack
    }

    // --- Boilerplate for Player Inventory Layout ---
    private fun addPlayerInventory(playerInventory: Inventory) {
        for (row in 0..2) {
            for (column in 0..8) {
                this.addSlot(
                    Slot(
                        playerInventory,
                        column + row * 9 + 9,
                        8 + column * 18,
                        84 + row * 18
                    )
                )
            }
        }
    }

    private fun addPlayerHotbar(playerInventory: Inventory) {
        for (i in 0..8) {
            this.addSlot(Slot(playerInventory, i, 8 + i * 18, 142))
        }
    }

    // Cleanup when menu closes
    override fun removed(player: Player) {
        super.removed(player)
        container.stopOpen(player)
    }
}

object ModMenus {
    val WOK_MENU = register()

    private fun register(): MenuType<WokMenu> {
        val id = Identifier.fromNamespaceAndPath(MOD_ID, "wok_gui")
        return Registry.register(
            BuiltInRegistries.MENU,
            id,
            MenuType(::WokMenu, FeatureFlags.VANILLA_SET)
        )
    }

    fun initialize(log: (String) -> Unit) {
        log("Registering menus for $MOD_ID")
    }
}