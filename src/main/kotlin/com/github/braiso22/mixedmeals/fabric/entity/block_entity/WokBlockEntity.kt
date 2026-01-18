package com.github.braiso22.mixedmeals.fabric.entity.block_entity

import com.github.braiso22.mixedmeals.fabric.entity.MixedMealsEntitiesRegistry.WOK_BLOCK_ENTITY
import com.github.braiso22.mixedmeals.fabric.screen.PROGRESS_POSIBLE_STATUSES
import com.github.braiso22.mixedmeals.fabric.screen.WOK_SLOTS_NUMBER
import com.github.braiso22.mixedmeals.fabric.screen.WokMenu
import net.minecraft.core.BlockPos
import net.minecraft.core.NonNullList
import net.minecraft.network.chat.Component
import net.minecraft.world.ContainerHelper
import net.minecraft.world.MenuProvider
import net.minecraft.world.SimpleContainer
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.entity.player.Player
import net.minecraft.world.inventory.AbstractContainerMenu
import net.minecraft.world.inventory.SimpleContainerData
import net.minecraft.world.item.ItemStack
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
        return WokMenu(syncId, inventory, this.inventory, this.data)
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
}
