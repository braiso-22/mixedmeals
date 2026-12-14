package mixedmeals

//? if fabric {
import mixedmeals.wok.WokScreen
import net.fabricmc.api.ClientModInitializer
import net.minecraft.client.gui.screens.MenuScreens
//? if >=26.4 {
/*import net.minecraft.client.core.registries.BuiltInClientRegistries
import net.minecraft.core.WritableRegistry
*///?}

object MixedMealsFabricClient : ClientModInitializer {
    override fun onInitializeClient() {
        // The block's render layer (cutout) is declared in its model JSON via "render_type".
        //? if >=26.4 {
        /*@Suppress("UNCHECKED_CAST")
        val screens = BuiltInClientRegistries.MENU_SCREEN as WritableRegistry<MenuScreens.ScreenConstructor<*, *>>
        MenuScreens.register(screens, ModContent.WOK_MENU, ::WokScreen)
        *///?} else {
        MenuScreens.register(ModContent.WOK_MENU, ::WokScreen)
        //?}
    }
}
//?}
