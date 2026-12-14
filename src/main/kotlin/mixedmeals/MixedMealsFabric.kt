package mixedmeals

//? if fabric {
import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries

object MixedMealsFabric : ModInitializer {
    override fun onInitialize() {
        MixedMeals.init()
        ModContent.registerBlocks { key, block -> Registry.register(BuiltInRegistries.BLOCK, key, block) }
        ModContent.registerItems { key, item -> Registry.register(BuiltInRegistries.ITEM, key, item) }
        ModContent.registerBlockEntities { id, type -> Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id, type) }
        ModContent.registerMenus { id, type -> Registry.register(BuiltInRegistries.MENU, id, type) }

        CreativeModeTabEvents.modifyOutputEvent(ModContent.FUNCTIONAL_BLOCKS_TAB).register { output ->
            output.accept(ModContent.WOK_ITEM)
        }
        CreativeModeTabEvents.modifyOutputEvent(ModContent.INGREDIENTS_TAB).register { output ->
            ModContent.dishes.forEach(output::accept)
        }
    }
}
//?}
