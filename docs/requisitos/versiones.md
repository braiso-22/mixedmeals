# Versiones y loaders

## Decidido

- ~~2026-06-24: solo **Fabric**, Minecraft **26.2**.~~
- 2026-12-13: el mod pasa a la **plantilla común** (`braiso-22/minecraft-mod-template`): Fabric y
  **NeoForge**, Stonecutter, las normas de `plantilla.md`.
- 2026-12-13: objetivo, **todas las 26.x** (una build por drop). Se hace por pasos: primero
  **26.3 y 26.4** (versión `0.2.0`), luego 26.2 y 26.1.
- 2026-12-13: se renombra a **Mixed Meals**: mod id `mixed_meals`, paquete Kotlin `mixedmeals`.
  No hay mundos que conservar, así que no hay migración de los objetos de la `0.1.0`
  (`mixedmeals:*`).
- 2026-12-13: la migración **no cambia el comportamiento**: mismas reglas de cocina, mismos
  objetos, recetas y traducciones. Lo que ya funcionaba queda cubierto por game tests
  (`src/gametest`).
- 2026-12-13: la rama principal pasa de `master` a **`main`**.
- 2026-12-13: no se publica en Modrinth hasta terminar la migración; después se crea el proyecto,
  se pone su ID en `publish.modrinth_id` y sale la `0.2.0`.
- 2026-12-14: las categorías de comida salen de los tags comunes `c:` (`c:foods/bread`,
  `raw_meat`, `cooked_meat`, `vegetable`, `fruit`, `berry`), que llenan Fabric API y NeoForge;
  antes se usaban los `ConventionalItemTags` de Fabric API.
- 2026-12-14: también **26.2 y 26.1**, en la misma `0.2.0`. En 26.1 el constructor de
  `BlockEntityType` aún es privado: en Fabric se usa `FabricBlockEntityTypeBuilder` (NeoForge lo
  abre). Lo generado por el datagen cambia de formato entre drops (`recipe` → `recipes` en los
  logros de 26.3, `category` en las recetas de 26.1), por eso se genera para cada uno.
- 2026-12-14: se quitan los mixins de ejemplo de la plantilla de Fabric (`ExampleMixin`,
  `ExampleClientMixin`), que no hacían nada.

- 2026-12-14: proyecto de **Modrinth** creado (`mixed-meals`, ID `308PUTQ9`): categorías comida y
  utilidad (y mecánicas de juego), licencia CC0-1.0, enlaces a GitHub, el icono del mod y el
  README hasta «Development» como descripción.

## Abierto

- Añadir el secret `MODRINTH_TOKEN` al repo para que la CI publique la `0.2.0`.
