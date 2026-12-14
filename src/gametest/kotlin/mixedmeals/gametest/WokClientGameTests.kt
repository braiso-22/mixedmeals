package mixedmeals.gametest

import com.mojang.blaze3d.platform.InputConstants
import mixedmeals.ModContent
import mixedmeals.wok.WokScreen
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext
import net.minecraft.core.BlockPos
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import java.nio.file.Path

/**
 * End-to-end tests in a real client and integrated server, driven with keyboard and mouse.
 * Not run by `build`: `./gradlew :26.3-fabric:runClientGameTest` opens a game window.
 */
class WokClientGameTests : FabricClientGameTest {
    override fun runTest(context: ClientGameTestContext) {
        // scripts/record-videos.sh sets this to record the videos instead of testing.
        // scripts/make-icon.sh sets this to take the icon's picture.
        System.getenv("MIXED_MEALS_ICON")?.let { file ->
            WokVideos(context, Path.of(file).parent).iconPhoto(Path.of(file))
            return
        }
        System.getenv("MIXED_MEALS_VIDEOS")?.let { dir ->
            WokVideos(context, Path.of(dir)).recordAll()
            return
        }
        usingTheWokOpensItsScreen(context)
        shiftClickPutsFoodInTheWok(context)
    }

    /** Shift + click on food in the inventory moves it into the wok's grid. */
    private fun shiftClickPutsFoodInTheWok(context: ClientGameTestContext) {
        context.worldBuilder().create().use { world ->
            placeWokInFront(world.server)
            world.server.runOnServer<RuntimeException> { it.playerList.players.single().inventory.setItem(9, ItemStack(Items.CARROT, 3)) }
            context.waitTicks(20)
            context.input.pressKey { it.keyUse }
            context.waitForScreen(WokScreen::class.java)
            // Inventory slot 9 is the first of the inventory rows (WokMenu), in a centred 176×166 screen.
            val (x, y) = context.computeOnClient<Pair<Double, Double>, RuntimeException> { mc ->
                val scale = mc.window.screenWidth.toDouble() / mc.window.guiScaledWidth
                ((mc.window.guiScaledWidth - 176) / 2 + 16) * scale to ((mc.window.guiScaledHeight - 166) / 2 + 92) * scale
            }
            context.input.setCursorPos(x, y)
            context.waitTicks(2)
            context.shiftClick()
            context.waitTicks(5)
            val first = context.computeOnClient<ItemStack, RuntimeException> { it.player!!.containerMenu.getSlot(0).item.copy() }
            check(first.`is`(Items.CARROT) && first.count == 3) { "expected the 3 carrots in the wok's first slot, found $first" }
            context.input.pressKey(InputConstants.KEY_ESCAPE)
        }
    }

    /** Right-clicking a placed wok opens its screen; Escape closes it. */
    private fun usingTheWokOpensItsScreen(context: ClientGameTestContext) {
        context.worldBuilder().create().use { world ->
            placeWokInFront(world.server)
            context.waitTicks(20)
            context.input.pressKey { it.keyUse }
            context.waitForScreen(WokScreen::class.java)
            context.input.pressKey(InputConstants.KEY_ESCAPE)
            context.waitForScreen(null)
        }
    }
}

/**
 * A clean floor with a wok two blocks north of the player, who looks at it. Returns the wok's
 * position.
 */
fun placeWokInFront(server: net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext): BlockPos {
    val ground = server.computeOnServer<BlockPos, RuntimeException> { it.playerList.players.single().blockPosition() }
    val (x, y, z) = Triple(ground.x, ground.y, ground.z)
    server.runCommand("fill ${x - 4} ${y - 1} ${z - 5} ${x + 4} ${y - 1} ${z + 2} minecraft:spruce_planks")
    server.runCommand("fill ${x - 4} $y ${z - 5} ${x + 4} ${y + 4} ${z + 2} minecraft:air")
    val wok = ground.north(2)
    server.runOnServer<RuntimeException> { it.overworld().setBlockAndUpdate(wok, ModContent.WOK.defaultBlockState()) }
    server.runCommand("tp @a ${x + 0.5} $y ${z + 0.5} 180 30")
    return wok
}
