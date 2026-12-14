package mixedmeals.datagen

//? if fabric {
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator

object MixedMealsDataGenerator : DataGeneratorEntrypoint {
    override fun onInitializeDataGenerator(fabricDataGenerator: FabricDataGenerator) {
        val pack = fabricDataGenerator.createPack()
        pack.addProvider(::RecipesProvider)
        pack.addProvider(::EnglishProvider)
        pack.addProvider(::SpanishProvider)
    }
}
//?}
