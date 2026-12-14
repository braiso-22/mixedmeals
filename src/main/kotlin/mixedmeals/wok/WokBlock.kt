package mixedmeals.wok

import mixedmeals.ModContent
//? if <26.3 {
/*import com.mojang.serialization.MapCodec
*///?}
import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.BaseEntityBlock
import net.minecraft.world.level.block.RenderShape
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.entity.BlockEntityTicker
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockState

import net.minecraft.world.InteractionResult
import net.minecraft.world.MenuProvider
import net.minecraft.world.entity.player.Player
import net.minecraft.world.level.Level
import net.minecraft.world.phys.BlockHitResult

class WokBlock(properties: Properties) : BaseEntityBlock(
    properties
) {
    // Blocks have no codec since 26.3
    //? if <26.3 {
    /*override fun codec(): MapCodec<out BaseEntityBlock> = simpleCodec(::WokBlock)
    *///?}

    override fun newBlockEntity(
        blockPos: BlockPos,
        blockState: BlockState
    ): BlockEntity = WokBlockEntity(blockPos, blockState)

    override fun getRenderShape(state: BlockState): RenderShape {
        return RenderShape.MODEL
    }

    override fun <T : BlockEntity> getTicker(
        level: Level,
        state: BlockState,
        type: BlockEntityType<T>
    ): BlockEntityTicker<T>? {
        return createTickerHelper(type, ModContent.WOK_BLOCK_ENTITY) { lvl, pos, st, be ->
            WokBlockEntity.tick(lvl, pos, st, be)
        }
    }

    override fun useWithoutItem(
        state: BlockState,
        level: Level,
        pos: BlockPos,
        player: Player,
        hit: BlockHitResult
    ): InteractionResult {
        if (!level.isClientSide) {
            val blockEntity = level.getBlockEntity(pos)
            if (blockEntity is MenuProvider) {
                player.openMenu(blockEntity)
            }
        }
        return InteractionResult.SUCCESS
    }
}