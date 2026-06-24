package com.github.braiso22.mixedmeals

import com.github.braiso22.mixedmeals.fabric.screen.ModMenus
import com.github.braiso22.mixedmeals.fabric.screen.WokScreen
import net.fabricmc.api.ClientModInitializer
import net.minecraft.client.gui.screens.MenuScreens

object MixedMealsClient : ClientModInitializer {
	override fun onInitializeClient() {
		// The block's render layer (cutout) is declared in its model JSON via "render_type".
		MenuScreens.register(ModMenus.WOK_MENU, ::WokScreen)
	}
}