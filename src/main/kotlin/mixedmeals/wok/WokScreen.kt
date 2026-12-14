package mixedmeals.wok

import mixedmeals.MixedMeals
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
//? if >=26.4 {
/*import net.minecraft.client.gui.GuiPipeline
*///?} else {
import net.minecraft.client.renderer.RenderPipelines
//?}
import net.minecraft.network.chat.Component
import net.minecraft.resources.Identifier
import net.minecraft.world.entity.player.Inventory

class WokScreen(
    handler: WokMenu,
    inventory: Inventory,
    title: Component
) : AbstractContainerScreen<WokMenu>(handler, inventory, title) {

    private val texture = MixedMeals.id("textures/gui/wok/wok_gui.png")

    // Actual pixel size of wok_gui.png; used to normalize UV coords when blitting.
    private val textureSize = 256

    override fun init() {
        super.init()
        titleLabelX = (imageWidth - font.width(title)) / 2
    }

    //? if >=26.4 {
    /*override fun extractBackground(context: GuiGraphicsExtractor) {
    *///?} else {
    override fun extractBackground(context: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, delta: Float) {
    //?}
        val x = (width - imageWidth) / 2
        val y = (height - imageHeight) / 2

        context.blit(
            TEXTURED,
            texture,
            x, y,
            0f, 0f,
            imageWidth, imageHeight,
            textureSize, textureSize
        )

        renderProgressArrow(context, x, y)
    }

    private fun renderProgressArrow(context: GuiGraphicsExtractor, x: Int, y: Int) {
        if (menu.progress <= 0) return
        val progressWidth = menu.getScaledProgress(ARROW_WIDTH)
        context.blit(
            TEXTURED,
            texture,
            x + ARROW_X, y + ARROW_Y,           // aligned with the empty arrow on the panel
            ARROW_U.toFloat(), ARROW_V.toFloat(), // source: filled-arrow sprite (off-panel)
            progressWidth, ARROW_HEIGHT,
            textureSize, textureSize
        )
    }

    private companion object {
        //? if >=26.4 {
        /*val TEXTURED = GuiPipeline.TEXTURED
        *///?} else {
        val TEXTURED = RenderPipelines.GUI_TEXTURED
        //?}


        // Empty arrow position on the panel (matches wok_gui.png).
        const val ARROW_X = 91
        const val ARROW_Y = 36
        const val ARROW_WIDTH = 22
        const val ARROW_HEIGHT = 15
        // Filled-arrow sprite location inside the texture (outside the visible panel).
        const val ARROW_U = 176
        const val ARROW_V = 36
    }
}
