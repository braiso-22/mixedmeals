package mixedmeals.gametest

import net.minecraft.client.Minecraft
import net.minecraft.client.gui.screens.Screen

/** The open screen: kept by `Gui` since 26.2, by `Minecraft` before. */
val Minecraft.currentScreen: Screen?
    //? if >=26.2 {
    get() = gui.screen()
    //?} else {
    /*get() = screen
    *///?}

/**
 * Shift + left click where the pointer is. Fabric's test input sends clicks without modifiers,
 * and inventory screens read Shift from the click's modifiers, so the click goes to the screen
 * directly.
 */
fun net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext.shiftClick() =
    runOnClient<RuntimeException> { mc ->
        val screen = mc.currentScreen ?: error("no screen to shift-click on")
        val button = net.minecraft.client.input.MouseButtonInfo(com.mojang.blaze3d.platform.InputConstants.MOUSE_BUTTON_LEFT, SHIFT)
        val event = net.minecraft.client.input.MouseButtonEvent(mc.mouseHandler.getScaledXPos(mc.window), mc.mouseHandler.getScaledYPos(mc.window), button)
        screen.mouseClicked(event, false)
        screen.mouseReleased(event)
    }

/** The left Shift bit of a click's modifiers (`InputWithModifiers.hasShiftDown`). */
private const val SHIFT = 1
