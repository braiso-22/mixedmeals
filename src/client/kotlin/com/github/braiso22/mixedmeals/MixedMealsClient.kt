package com.github.braiso22.mixedmeals

import com.github.braiso22.mixedmeals.fabric.block.MixedMealsBlocksRegistry
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap
import net.minecraft.client.renderer.chunk.ChunkSectionLayer

object MixedMealsClient : ClientModInitializer {
	override fun onInitializeClient() {
		BlockRenderLayerMap.putBlock(MixedMealsBlocksRegistry.WOK, ChunkSectionLayer.CUTOUT)
	}
}