package mixedmeals

import mixedmeals.domain.items.ItemDescriptor
import mixedmeals.domain.items.WokItems
import mixedmeals.wok.WokBlock
import mixedmeals.wok.WokBlockEntity
import mixedmeals.wok.WokMenu
//? if fabric && <26.2 {
/*import net.fabricmc.fabric.api.`object`.builder.v1.block.entity.FabricBlockEntityTypeBuilder
*///?}
import net.minecraft.core.registries.Registries
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.world.flag.FeatureFlags
import net.minecraft.world.food.FoodProperties
import net.minecraft.world.inventory.MenuType
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockBehaviour

/**
 * Everything the mod registers. Each loader calls the `register*` functions at the right
 * moment with its own way of registering; the objects exist only after that.
 */
object ModContent {
    val WOK_ID: Identifier = MixedMeals.id("wok")
    val WOK_MENU_ID: Identifier = MixedMeals.id("wok_gui")

    lateinit var WOK: Block
        private set
    lateinit var WOK_ITEM: Item
        private set
    lateinit var WOK_BLOCK_ENTITY: BlockEntityType<WokBlockEntity>
        private set
    lateinit var WOK_MENU: MenuType<WokMenu>
        private set

    lateinit var GARBAGE: Item
        private set
    lateinit var SANDWICH: Item
        private set
    lateinit var STEW: Item
        private set
    lateinit var SALAD: Item
        private set
    lateinit var FRUIT_SALAD: Item
        private set

    /** Creative tabs: the wok with the functional blocks, the dishes with the ingredients. */
    val FUNCTIONAL_BLOCKS_TAB: ResourceKey<CreativeModeTab> =
        ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.withDefaultNamespace("functional_blocks"))
    val INGREDIENTS_TAB: ResourceKey<CreativeModeTab> =
        ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.withDefaultNamespace("ingredients"))

    val dishes: List<Item> get() = listOf(GARBAGE, SANDWICH, STEW, SALAD, FRUIT_SALAD)

    fun registerBlocks(register: (ResourceKey<Block>, Block) -> Unit) {
        val key = ResourceKey.create(Registries.BLOCK, WOK_ID)
        WOK = WokBlock(BlockBehaviour.Properties.of().noOcclusion().setId(key))
        register(key, WOK)
    }

    fun registerItems(register: (ResourceKey<Item>, Item) -> Unit) {
        val wokKey = ResourceKey.create(Registries.ITEM, WOK_ID)
        WOK_ITEM = BlockItem(WOK, Item.Properties().setId(wokKey).useBlockDescriptionPrefix())
        register(wokKey, WOK_ITEM)

        fun dish(descriptor: ItemDescriptor): Item {
            val key = ResourceKey.create(Registries.ITEM, MixedMeals.id(descriptor.id.value))
            val properties = Item.Properties()
                .setId(key)
                .food(FoodProperties.Builder().build())
                .stacksTo(descriptor.maxStackSize)
            return Item(properties).also { register(key, it) }
        }
        GARBAGE = dish(WokItems.GARBAGE)
        SANDWICH = dish(WokItems.SANDWICH)
        STEW = dish(WokItems.STEW)
        SALAD = dish(WokItems.SALAD)
        FRUIT_SALAD = dish(WokItems.FRUIT_SALAD)
    }

    fun registerBlockEntities(register: (Identifier, BlockEntityType<*>) -> Unit) {
        // Before 26.2 the constructor is private in vanilla (NeoForge opens it, Fabric API has a builder)
        //? if fabric && <26.2 {
        /*WOK_BLOCK_ENTITY = FabricBlockEntityTypeBuilder.create(::WokBlockEntity, WOK).build()
        *///?} else {
        WOK_BLOCK_ENTITY = BlockEntityType(::WokBlockEntity, setOf(WOK))
        //?}
        register(WOK_ID, WOK_BLOCK_ENTITY)
    }

    fun registerMenus(register: (Identifier, MenuType<*>) -> Unit) {
        WOK_MENU = MenuType(::WokMenu, FeatureFlags.VANILLA_SET)
        register(WOK_MENU_ID, WOK_MENU)
    }
}
