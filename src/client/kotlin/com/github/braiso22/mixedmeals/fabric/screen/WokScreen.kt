package com.github.braiso22.mixedmeals.fabric.screen

import com.github.braiso22.mixedmeals.fabric.MOD_ID
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
import net.minecraft.client.renderer.RenderPipelines
import net.minecraft.network.chat.Component
import net.minecraft.resources.Identifier
import net.minecraft.world.entity.player.Inventory

class WokScreen(
    handler: WokMenu,
    inventory: Inventory,
    title: Component
) : AbstractContainerScreen<WokMenu>(handler, inventory, title) {

    private val texture = Identifier.fromNamespaceAndPath(MOD_ID, "textures/gui/wok/wok_gui.png")

    // Actual pixel size of wok_gui.png; used to normalize UV coords when blitting.
    private val textureSize = 256

    override fun init() {
        super.init()
        titleLabelX = (imageWidth - font.width(title)) / 2
    }

    override fun extractBackground(context: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, delta: Float) {
        val x = (width - imageWidth) / 2
        val y = (height - imageHeight) / 2

        context.blit(
            RenderPipelines.GUI_TEXTURED,
            texture,
            x, y,
            0f, 0f,
            imageWidth, imageHeight,
            textureSize, textureSize
        )

        renderProgressArrow(context, x, y)
    }

    private fun renderProgressArrow(context: GuiGraphicsExtractor, x: Int, y: Int) {
        if (menu.progress > 0) {
            val progressWidth = menu.getScaledProgress(24)
            context.blit(
                texture,
                x + 80, y + 35,
                176, 0,
                progressWidth.toFloat(), 17.toFloat(),
                textureSize.toFloat(), textureSize.toFloat()
            )
        }
    }
}
