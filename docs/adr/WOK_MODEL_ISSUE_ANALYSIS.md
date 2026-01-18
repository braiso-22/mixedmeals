# Wok Block Model and Texture Analysis

## 1. Context
The user reported that the custom model and textures are not being applied to the `WokBlock` entity. The block appears invisible or does not render the expected custom model defined in `models/block/wok.json`.

## 2. Current Implementation
### WokBlock.kt
The `WokBlock` class is defined as follows:
```kotlin
class WokBlock(properties: Properties) : BaseEntityBlock(properties) {
    override fun codec(): MapCodec<out BaseEntityBlock> = simpleCodec(::WokBlock)

    override fun newBlockEntity(
        blockPos: BlockPos,
        blockState: BlockState
    ): BlockEntity = WokBlockEntity(blockPos, blockState)
}
```
It extends `BaseEntityBlock` but does not override `getRenderShape`.

### Resources
- Blockstate: `assets/mixedmeals/blockstates/wok.json` points to `mixedmeals:wok`.
- Model: `assets/mixedmeals/models/block/wok.json` exists and appears to be a valid Blockbench export.

## 3. Analysis
In modern Minecraft versions (1.17+), the `BaseEntityBlock` class (which replaces `ContainerBlock`) defaults the `getRenderShape` method to return `RenderShape.INVISIBLE`.
This default behavior is intended to allow for blocks that are purely rendered by a `BlockEntityRenderer` (BER) without a static block model, or for invisible technical blocks.

Since `WokBlock` extends `BaseEntityBlock` and does not override `getRenderShape`, it inherits `RenderShape.INVISIBLE`. Consequently, the game does not attempt to render the static JSON model defined in the blockstate, resulting in an invisible block.

## 4. Proposed Solution
Override the `getRenderShape` method in `WokBlock` to return `RenderShape.MODEL`. This tells the game to render the block using the blockstate and JSON model system.


## 6. Debugging Findings (Post-Fix)
The user reported that overriding `getRenderShape` was not enough. Further analysis revealed:
1.  **Missing Client Logic**: `MixedMealsClient.kt` exists in `src/client` but is empty.
2.  **Missing Render Layer**: The `BlockRenderLayerMap` is not being configured. The Wok model uses textures with transparency (chains, etc.), requiring `RenderType.cutout()`.
3.  **Block Properties**: The block uses default properties. It should likely have `.noOcclusion()` since it is a non-full block with a custom shape.

## 7. Revised Solution
1.  **Update Client Logic**: Modify `MixedMealsClient.kt` to register the render layer for `WokBlock` to `CUTOUT`.
2.  **Update Block Properties**: Add `.noOcclusion()` to the Wok block registration in `MixedMealsBlocksRegistry`.

