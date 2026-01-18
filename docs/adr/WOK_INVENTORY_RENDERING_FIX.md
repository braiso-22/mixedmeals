# ADR: Wok Inventory Rendering Fix

## Context
The custom `WokBlock` renders correctly when placed in the world, but it is either invisible or poorly positioned/scaled when viewed in the inventory (GUI), held in hand, or dropped on the ground.

## Decision
We will perform a comprehensive fix for the Wok block rendering:
1.  **Clean up `assets/mixedmeals/models/block/wok.json`**: Remove non-standard fields like `format_version`, `credit`, and `groups`.
2.  **Add `display` transformations**: Define how the model should be rendered in `gui`, `ground`, etc.
3.  **Modern Item Definition**: For Minecraft 1.21.2+, we must add an item definition JSON in `assets/mixedmeals/items/wok.json` that points to the model. This is the new standard that replaces or supplements the old automatic model loading.

```json
{
    "model": {
        "type": "minecraft:model",
        "model": "mixedmeals:item/wok"
    }
}
```

## Consequences
Implementing these changes will ensure the Wok block is clearly visible and aesthetically pleasing in all standard item rendering contexts, consistent with other Minecraft blocks.
