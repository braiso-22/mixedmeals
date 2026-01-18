package com.github.braiso22.mixedmeals.fabric.entity.block_entity

import com.github.braiso22.mixedmeals.fabric.entity.MixedMealsEntitiesRegistry.WOK_BLOCK_ENTITY
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory
import net.minecraft.core.BlockPos
import net.minecraft.network.chat.Component
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.entity.player.Player
import net.minecraft.world.inventory.AbstractContainerMenu
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState

class WokBlockEntity(
    position: BlockPos,
    state: BlockState
) : BlockEntity(WOK_BLOCK_ENTITY, position, state),
    ExtendedScreenHandlerFactory<BlockPos> {
    override fun getScreenOpeningData(player: ServerPlayer): BlockPos = this.blockPos

    override fun getDisplayName(): Component = Component.literal("Wok")

    override fun createMenu(
        syncId: Int,
        inventory: Inventory?,
        player: Player?
    ): AbstractContainerMenu? {
        TODO("Not yet implemented")
    }
}
