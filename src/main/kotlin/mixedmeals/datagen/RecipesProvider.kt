package mixedmeals.datagen

//? if fabric {
import mixedmeals.ModContent
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider
import net.minecraft.core.HolderLookup
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.data.recipes.RecipeProvider
//? if >=26.3 {
import net.minecraft.advancements.Advancement
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.world.item.crafting.Recipe
//?} else {
/*import net.minecraft.core.registries.Registries
import net.minecraft.data.recipes.RecipeOutput
*///?}
import net.minecraft.world.item.Item
import net.minecraft.world.item.Items
import java.util.concurrent.CompletableFuture

class RecipesProvider(
    output: FabricPackOutput,
    registriesFuture: CompletableFuture<HolderLookup.Provider>
) : FabricRecipeProvider(output, registriesFuture) {
    //? if >=26.3 {
    override fun createRecipeProvider(
        registryLookup: HolderLookup.Provider,
        recipes: BootstrapContext<Recipe<*>>,
        advancements: BootstrapContext<Advancement>,
    ): RecipeProvider {
        return object : RecipeProvider(recipes, advancements) {
            override fun buildRecipes() {
    //?} else {
    /*override fun createRecipeProvider(
        registryLookup: HolderLookup.Provider,
        exporter: RecipeOutput
    ): RecipeProvider {
        return object : RecipeProvider(registryLookup, exporter) {
            override fun buildRecipes() {
                registries.lookupOrThrow<Item>(Registries.ITEM)
    *///?}

                val cauldron = Items.CAULDRON
                val chain = Items.IRON_CHAIN
                provideWok(cauldron, chain, Items.CAMPFIRE)
                provideWok(cauldron, chain, Items.SOUL_CAMPFIRE)
            }

            private fun provideWok(cauldron: Item, chain: Item, campFire: Item) {
                shaped(RecipeCategory.FOOD, ModContent.WOK)
                    .pattern(" c ")
                    .pattern("i i")
                    .pattern(" f ")
                    .define('f', campFire)
                    .define('c', cauldron)
                    .define('i', chain)
                    .unlockedBy(getHasName(campFire), has(campFire))
                    .save(output, "${ModContent.WOK.descriptionId}${campFire.descriptionId}")
            }
        }
    }

    override fun getName(): String {
        return "MixedMealsRecipeProvider"
    }
}
//?}
