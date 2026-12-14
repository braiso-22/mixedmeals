package mixedmeals.datagen

//? if fabric {
import mixedmeals.ModContent
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider
import net.minecraft.core.HolderLookup
import java.util.concurrent.CompletableFuture

class EnglishProvider(
    dataOutput: FabricPackOutput,
    registryLookup: CompletableFuture<HolderLookup.Provider>
) : FabricLanguageProvider(dataOutput, registryLookup) {
    override fun generateTranslations(
        registryLookup: HolderLookup.Provider,
        translationBuilder: TranslationBuilder
    ) {
        translationBuilder.add(ModContent.GARBAGE, "Garbage")
        translationBuilder.add(ModContent.SALAD, "Salad")
        translationBuilder.add(ModContent.FRUIT_SALAD, "Fruit salad")
        translationBuilder.add(ModContent.STEW, "Stew")
        translationBuilder.add(ModContent.SANDWICH, "Sandwich")
        translationBuilder.add(ModContent.WOK, "Wok")
    }
}
//?}
