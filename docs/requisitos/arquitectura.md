# Arquitectura y nombres

## Decidido

- 2026-01-10: **dominio separado**: las reglas de cocina viven en `mixedmeals.domain`, Kotlin puro
  con sus propios tipos (`MinecraftId`, `Amplifier`, `Duration`, `MagicEffect`…), probadas con tests
  unitarios. Los adaptadores traducen entre el dominio y Minecraft (`IngredientMapper`,
  `DishItemFactory`, bloque, block entity y menú del wok).
- 2026-01-10: el dominio describe los items con descriptores (`ItemDescriptor`: id y tamaño de pila;
  `WokItems` los agrupa). ~~Enums `WokBlock`/`WokItem` con `BlockDescriptor`~~ y ~~capa
  `application` con puertos~~: se quitaron el 2026-01-17 por sobreingeniería.
- 2026-01-18: se usan los **nombres oficiales de Mojang**: `AbstractContainerMenu`,
  `AbstractContainerScreen`, `MenuType` (no `ScreenHandler`, `HandledScreen`, `ScreenHandlerType`).
- 2026-01-11: traducciones en inglés y español (`en_us`, `es_es`) generadas con datagen.
- 2026-12-14: id del mod `mixed_meals`, paquete Kotlin `mixedmeals`.
- 2026-12-14: todo lo registrado está en **`ModContent`**, con funciones `register*` que cada loader
  (Fabric y NeoForge) llama en su momento con su propia forma de registrar. ~~Registros por loader
  como objetos que registran al cargarse la clase~~ (`FabricWokItemsRegistry`,
  `MixedMealsBlocksRegistry`), ~~proveedores de traducción de Fabric como capa de la
  arquitectura~~.

## Abierto

Nada de momento.
