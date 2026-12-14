package mixedmeals.datagen

//? if fabric {
import mixedmeals.ModContent
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider
import net.minecraft.core.HolderLookup
import java.util.concurrent.CompletableFuture

class SpanishProvider(
    dataOutput: FabricPackOutput,
    registryLookup: CompletableFuture<HolderLookup.Provider>
) : FabricLanguageProvider(dataOutput, "es_es", registryLookup) {
    override fun generateTranslations(
        registryLookup: HolderLookup.Provider,
        translationBuilder: TranslationBuilder
    ) {
        translationBuilder.add(ModContent.GARBAGE, "Basura")
        translationBuilder.add(ModContent.SALAD, "Ensalada")
        translationBuilder.add(ModContent.FRUIT_SALAD, "Macedonia")
        translationBuilder.add(ModContent.STEW, "Estofado")
        translationBuilder.add(ModContent.SANDWICH, "Bocata")
        translationBuilder.add(ModContent.WOK, "Wok")
    }
}
//?}
