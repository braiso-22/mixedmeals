package com.github.braiso22.mixedmeals.fabric.block.custom

import com.github.braiso22.mixedmeals.fabric.entity.block_entity.WokBlockEntity
import com.mojang.serialization.MapCodec
import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.BaseEntityBlock
import net.minecraft.world.level.block.RenderShape
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState

class WokBlock(properties: Properties) : BaseEntityBlock(
    properties
) {
    override fun codec(): MapCodec<out BaseEntityBlock> = simpleCodec(::WokBlock)

    override fun newBlockEntity(
        blockPos: BlockPos,
        blockState: BlockState
    ): BlockEntity = WokBlockEntity(blockPos, blockState)
    override fun getRenderShape(state: BlockState): RenderShape {
        return RenderShape.MODEL
    }
}