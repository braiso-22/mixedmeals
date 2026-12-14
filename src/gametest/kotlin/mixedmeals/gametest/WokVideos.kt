package mixedmeals.gametest

import com.mojang.blaze3d.platform.InputConstants
import mixedmeals.ModContent
import mixedmeals.wok.WokScreen
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext
import net.fabricmc.fabric.api.client.gametest.v1.screenshot.TestScreenshotOptions
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.server.MinecraftServer
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.entity.player.ChatVisiblity
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.item.alchemy.PotionContents
import net.minecraft.world.item.alchemy.Potions
import java.nio.file.Files
import java.nio.file.Path

/**
 * Records short clips of the wok, a frame per tick, for the README and the Modrinth gallery:
 * run scripts/record-videos.sh, which turns the frames into videos and GIFs. Not a test.
 * The game draws no mouse pointer in screenshots, so one is drawn here.
 */
class WokVideos(private val context: ClientGameTestContext, private val framesDir: Path) {
    private var clipDir: Path = framesDir
    private var frame = 0
    private var cursorX = 0.0
    private var cursorY = 0.0
    private val input get() = context.input
    private var wok = net.minecraft.core.BlockPos.ZERO

    fun recordAll() {
        context.runOnClient<RuntimeException> { mc ->
            mc.window.setWindowed(1280, 720)
            mc.options.chatVisibility().set(ChatVisiblity.HIDDEN)
        }
        drawPointerInScreens()
        context.worldBuilder()
            .setUseConsistentSettings(false)
            .adjustSettings { it.seed = "mixed meals" }
            .create().use { world ->
                val server = world.server
                listOf("time set noon", "weather clear", "difficulty peaceful", "gamemode survival @a").forEach(server::runCommand)
                wok = placeWokInFront(server)
                context.waitTicks(40)
                cooking(server)
                combiningEffects(server)
                eating(server)
            }
    }

    /**
     * The picture for the mod's icon (scripts/make-icon.sh): the wok on a field of grass, seen
     * from a corner, high above the world so nothing else shows, saved as [file].
     */
    fun iconPhoto(file: Path) {
        context.runOnClient<RuntimeException> { mc ->
            mc.window.setWindowed(1280, 720)
            mc.options.chatVisibility().set(ChatVisiblity.HIDDEN)
            mc.options.fov().set(30)
            mc.options.renderDistance().set(2)
            mc.options.cloudStatus().set(net.minecraft.client.CloudStatus.OFF)
        }
        context.worldBuilder()
            .setUseConsistentSettings(false)
            .adjustSettings { it.seed = "mixed meals" }
            .create().use { world ->
                val server = world.server
                listOf("time set noon", "weather clear", "difficulty peaceful", "gamemode spectator @a").forEach(server::runCommand)
                val ground = server.computeOnServer<net.minecraft.core.BlockPos, RuntimeException> { s ->
                    val p = s.player().blockPosition().atY(250)
                    s.overworld().setBlockAndUpdate(p.above(), ModContent.WOK.defaultBlockState())
                    p
                }
                // Grass all around, as far as the picture reaches
                server.runCommand("fill ${ground.x - 20} ${ground.y} ${ground.z - 20} ${ground.x + 20} ${ground.y} ${ground.z + 20} minecraft:grass_block")
                // From the south-east corner, 30° down, aiming a bit above the wok so it sits low
                // in the picture and the name fits above it.
                val aim = doubleArrayOf(ground.x + 0.5, ground.y + 1.6, ground.z + 0.5)
                val distance = 6.0
                val (dx, dy, dz) = Triple(0.612 * distance, 0.5 * distance, 0.612 * distance)
                server.runCommand("tp @a ${aim[0] + dx} ${aim[1] + dy - 1.62} ${aim[2] + dz} 135 30")
                input.pressKey { it.keyToggleGui } // F1: no hotbar nor hand
                context.waitTicks(60)
                context.takeScreenshot(
                    TestScreenshotOptions.of(file.fileName.toString().removeSuffix(".png"))
                        .disableCounterPrefix().withDestinationDir(file.parent),
                )
            }
    }

    // Clips

    /** Food into the grid, the arrow fills, the dish comes out with its ingredients listed. */
    private fun cooking(server: TestServerContext) {
        server.run { s ->
            val inventory = s.player().inventory
            inventory.clearContent()
            inventory.setItem(9, ItemStack(Items.BREAD, 4))
            inventory.setItem(10, ItemStack(Items.CARROT, 4))
            inventory.setItem(11, ItemStack(Items.COOKED_BEEF, 4))
        }
        context.waitTicks(5)
        clip("1-cocinar")
        record(15)
        input.pressKey { it.keyUse }
        context.waitForScreen(WokScreen::class.java)
        server.runCommand("tick freeze") // no cooking until every ingredient is in
        moveTo(wokPos(88, 70), 1)
        record(10)
        // A stack in hand, one item per right click, the rest back where it was.
        for ((from, into) in listOf(9 to listOf(0, 1), 10 to listOf(3, 4), 11 to listOf(6))) {
            moveTo(inventorySlot(from), 12)
            click()
            for (slot in into) {
                moveTo(gridSlot(slot), 10)
                rightClick()
            }
            moveTo(inventorySlot(from), 12)
            click()
        }
        cookingTime(server)
        moveTo(outputSlot(0), 15)
        record(40) // the dish's tooltip: what it was made from
        shiftClick()
        record(10)
        input.pressKey(InputConstants.KEY_ESCAPE)
        record(10)
    }

    /** Night Vision potions and a bread: one stackable dish lasting as long as all of them. */
    private fun combiningEffects(server: TestServerContext) {
        server.run { s ->
            val inventory = s.player().inventory
            inventory.clearContent()
            inventory.setItem(9, ItemStack(Items.BREAD, 1))
            (s.overworld().getBlockEntity(wok) as mixedmeals.wok.WokBlockEntity).inventory.clearContent()
            for (i in 0 until POTIONS) inventory.setItem(18 + i, PotionContents.createItemStack(Items.POTION, Potions.LONG_NIGHT_VISION))
        }
        context.waitTicks(5)
        clip("2-sumar-efectos")
        record(10)
        input.pressKey { it.keyUse }
        context.waitForScreen(WokScreen::class.java)
        server.runCommand("tick freeze") // no cooking until every ingredient is in
        moveTo(wokPos(88, 70), 1)
        record(5)
        moveTo(inventorySlot(18), 15)
        record(25) // a potion's tooltip: 8 minutes
        for (i in 0 until POTIONS) {
            moveTo(inventorySlot(18 + i), 6)
            shiftClick()
        }
        moveTo(inventorySlot(9), 10)
        shiftClick()
        record(10)
        cookingTime(server)
        moveTo(outputSlot(0), 15)
        record(45) // the dish's tooltip: Night Vision for all the potions together
        moveTo(outputSlot(1), 12)
        record(25) // the empty bottles
        shiftClick()
        moveTo(outputSlot(0), 12)
        shiftClick()
        record(10)
        input.pressKey(InputConstants.KEY_ESCAPE)
        record(5)
    }

    /** At night, the dish gives Night Vision. */
    private fun eating(server: TestServerContext) {
        server.runCommand("time set midnight")
        server.run { s ->
            val player = s.player()
            val inventory = player.inventory
            val dish = (0 until inventory.containerSize).first { inventory.getItem(it).item in ModContent.dishes }
            val stack = inventory.removeItemNoUpdate(dish)
            inventory.selectedSlot = 0
            inventory.setItem(0, stack)
            player.foodData.setFoodLevel(2) // hungry, so it can be eaten
        }
        server.runCommand("tp @a ~ ~ ~ 180 20") // the wok, its floor and the water behind
        context.waitTicks(20)
        clip("3-comer")
        record(25)
        input.holdKey { it.keyUse }
        record(45)
        input.releaseKey { it.keyUse }
        record(60)
    }

    // Set-up, not recorded

    /** Lets the wok cook until the dish is out, recording every other tick (twice as fast). */
    private fun cookingTime(server: TestServerContext) {
        moveTo(wokPos(88, 70), 10)
        server.runCommand("tick unfreeze")
        for (tick in 0 until 1200) {
            if (tick % 2 == 0) record(1) else context.waitTick()
            if (context.computeOnClient<Boolean, RuntimeException> { it.player!!.containerMenu.getSlot(9).hasItem() }) {
                record(5)
                return
            }
        }
        error("The wok cooked nothing: are the ingredients in?")
    }

    // Frames

    private fun clip(name: String) {
        clipDir = framesDir.resolve(name)
        Files.createDirectories(clipDir)
        frame = 0
    }

    private fun record(ticks: Int) = repeat(ticks) {
        context.waitTick()
        context.takeScreenshot(TestScreenshotOptions.of("%04d".format(frame++)).disableCounterPrefix().withDestinationDir(clipDir))
    }

    // The pointer, in GUI coordinates

    private fun moveTo(target: Pair<Int, Int>, ticks: Int) {
        val (x0, y0) = cursorX to cursorY
        for (i in 1..ticks) {
            val t = i.toDouble() / ticks
            val eased = t * t * (3 - 2 * t)
            setCursor(x0 + (target.first - x0) * eased, y0 + (target.second - y0) * eased)
            record(1)
        }
    }

    private fun click() {
        input.pressMouse(InputConstants.MOUSE_BUTTON_LEFT)
        record(3)
    }

    private fun rightClick() {
        input.pressMouse(InputConstants.MOUSE_BUTTON_RIGHT)
        record(3)
    }

    private fun shiftClick() {
        context.shiftClick()
        record(3)
    }

    private fun setCursor(x: Double, y: Double) {
        cursorX = x
        cursorY = y
        val ratio = context.computeOnClient<Double, RuntimeException> { it.window.screenWidth.toDouble() / it.window.guiScaledWidth }
        input.setCursorPos(x * ratio, y * ratio)
    }

    /** A point of the wok screen (176×166, centred), in GUI coordinates. */
    private fun wokPos(x: Int, y: Int): Pair<Int, Int> = context.computeOnClient<Pair<Int, Int>, RuntimeException> { mc ->
        (mc.window.guiScaledWidth - 176) / 2 + x to (mc.window.guiScaledHeight - 166) / 2 + y
    }

    /** One of the 3×3 ingredient slots (WokMenu). */
    private fun gridSlot(index: Int) = wokPos(35 + index % 3 * 18 + 8, 17 + index / 3 * 18 + 8)

    /** The dish (0) or the bottles (1). */
    private fun outputSlot(index: Int) = wokPos(120 + index * 22 + 8, 35 + 8)

    /** A slot of the player's inventory, 9 to 35. */
    private fun inventorySlot(index: Int) = wokPos(8 + index % 9 * 18 + 8, 84 + (index / 9 - 1) * 18 + 8)

    /** Draws an arrow pointer over every screen, where the mouse is. */
    private fun drawPointerInScreens() {
        ScreenEvents.AFTER_INIT.register { mc, screen, _, _ ->
            //? if >=26.4 {
            /*ScreenEvents.afterExtract(screen).register { _, graphics -> drawPointer(mc, graphics) }
            *///?} else {
            ScreenEvents.afterExtract(screen).register { _, graphics, _, _, _ -> drawPointer(mc, graphics) }
            //?}
        }
    }

    private fun drawPointer(mc: Minecraft, graphics: GuiGraphicsExtractor) {
        val x = mc.mouseHandler.getScaledXPos(mc.window).toFloat()
        val y = mc.mouseHandler.getScaledYPos(mc.window).toFloat()
        graphics.pose().pushMatrix()
        graphics.pose().translate(x, y)
        graphics.pose().scale(0.6f, 0.6f)
        POINTER.forEachIndexed { row, line ->
            line.forEachIndexed { col, c ->
                val color = when (c) { 'X' -> 0xFF000000.toInt(); 'W' -> 0xFFFFFFFF.toInt(); else -> 0 }
                if (color != 0) graphics.fill(col, row, col + 1, row + 1, color)
            }
        }
        graphics.pose().popMatrix()
    }

    private companion object {
        const val POTIONS = 6

        val POINTER = listOf(
            "X", "XX", "XWX", "XWWX", "XWWWX", "XWWWWX", "XWWWWWX", "XWWWWWWX", "XWWWWWWWX", "XWWWWWWWWX",
            "XWWWWWXXXXX", "XWWXWWX", "XWX XWWX", "XX  XWWX", "X    XWWX", "     XWWX", "      XX",
        )
    }
}

private fun MinecraftServer.player(): ServerPlayer = playerList.players.single()

private fun TestServerContext.run(action: (MinecraftServer) -> Unit) = runOnServer<RuntimeException> { action(it) }
