# Modelo del wok

## Decidido

- 2026-01-18: el bloque usa un modelo JSON estático (hecho en Blockbench, sin campos propios de
  Blockbench) y `getRenderShape` devuelve `RenderShape.MODEL`: `BaseEntityBlock` lo deja invisible
  por defecto.
- 2026-01-18: el bloque es `noOcclusion()` (no es un bloque entero) y se dibuja en la capa
  **cutout** por las transparencias de las cadenas. La capa se declara en el modelo
  (`"render_type": "minecraft:cutout"`), igual para los dos loaders.
- 2026-01-18: el modelo tiene transformaciones `display` (inventario, mano, suelo) y el item tiene su
  definición en `assets/mixed_meals/items/wok.json`, como piden las versiones modernas.

## Abierto

- Modelo con block entity renderer: que los ingredientes se vean dentro del wok y salten mientras
  se cocina, y texturas animadas (fuego). Referencias: vídeos de Kaupenjoe sobre
  [block entities](https://www.youtube.com/watch?v=qXkduRD61M4),
  [su renderer](https://www.youtube.com/watch?v=ZyZeGLGp6-4),
  [modelos propios](https://www.youtube.com/watch?v=i1vOuB5FXLQ) y
  [texturas animadas](https://www.youtube.com/watch?v=kxzyAmTydyQ).
