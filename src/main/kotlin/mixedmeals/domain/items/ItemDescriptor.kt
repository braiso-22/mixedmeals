package mixedmeals.domain.items

import mixedmeals.domain.MinecraftId

data class ItemDescriptor(
    val id: MinecraftId,
    val maxStackSize: Int = 64
)
