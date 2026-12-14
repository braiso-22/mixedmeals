package mixedmeals

//? if neoforge {
/*import mixedmeals.wok.WokMenu
import mixedmeals.wok.WokScreen
//? if >=26.4 {
/*import net.minecraft.client.core.registries.ClientRegistries
import net.minecraft.client.gui.screens.MenuScreens
import net.neoforged.neoforge.registries.RegisterEvent
*///?} else {
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent
//?}
import thedarkcolour.kotlinforforge.neoforge.forge.MOD_BUS

/** Client-only setup, kept apart so a server never loads client classes. */
object MixedMealsNeoForgeClient {
    fun init() {
        //? if >=26.4 {
        /*// Since 26.4 screens live in a client registry, under the same id as their menu
        MOD_BUS.addListener<RegisterEvent> { event ->
            if (event.registryKey == ClientRegistries.MENU_SCREEN) {
                event.register(ClientRegistries.MENU_SCREEN, ModContent.WOK_MENU_ID) {
                    MenuScreens.ScreenConstructor<WokMenu, WokScreen>(::WokScreen)
                }
            }
        }
        *///?} else {
        MOD_BUS.addListener<RegisterMenuScreensEvent> { event -> event.register(ModContent.WOK_MENU, ::WokScreen) }
        //?}
    }
}
*///?}
