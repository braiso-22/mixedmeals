package mixedmeals

//? if neoforge {
/*import net.minecraft.core.registries.Registries
import net.neoforged.fml.common.Mod
import net.neoforged.fml.loading.FMLEnvironment
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent
import net.neoforged.neoforge.registries.RegisterEvent
import thedarkcolour.kotlinforforge.neoforge.forge.MOD_BUS

@Mod(MixedMeals.MOD_ID)
object MixedMealsNeoForge {
    init {
        MixedMeals.init()

        MOD_BUS.addListener<RegisterEvent> { event ->
            when (event.registryKey) {
                Registries.BLOCK -> ModContent.registerBlocks { key, block ->
                    event.register(Registries.BLOCK, key.identifier()) { block }
                }
                Registries.ITEM -> ModContent.registerItems { key, item ->
                    event.register(Registries.ITEM, key.identifier()) { item }
                }
                Registries.BLOCK_ENTITY_TYPE -> ModContent.registerBlockEntities { id, type ->
                    event.register(Registries.BLOCK_ENTITY_TYPE, id) { type }
                }
                Registries.MENU -> ModContent.registerMenus { id, type ->
                    event.register(Registries.MENU, id) { type }
                }
            }
        }

        MOD_BUS.addListener<BuildCreativeModeTabContentsEvent> { event ->
            when (event.tabKey) {
                ModContent.FUNCTIONAL_BLOCKS_TAB -> event.accept(ModContent.WOK_ITEM)
                ModContent.INGREDIENTS_TAB -> ModContent.dishes.forEach { event.accept(it) }
            }
        }

        if (FMLEnvironment.getDist().isClient) MixedMealsNeoForgeClient.init()
    }
}
*///?}
