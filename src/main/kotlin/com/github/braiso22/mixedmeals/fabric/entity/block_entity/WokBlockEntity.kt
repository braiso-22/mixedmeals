package com.github.braiso22.mixedmeals.fabric.entity.block_entity

import com.github.braiso22.mixedmeals.fabric.entity.MixedMealsEntitiesRegistry.WOK_BLOCK_ENTITY
import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState

class WokBlockEntity(
    position: BlockPos,
    state: BlockState
) : BlockEntity(WOK_BLOCK_ENTITY, position, state)
