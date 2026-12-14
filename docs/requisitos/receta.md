# Receta del wok

## Decidido

- 2026-01-10: el wok se fabrica con **1 caldero, 2 cadenas y 1 hoguera**, en receta con forma:
  caldero arriba en el centro, cadenas a los lados y hoguera abajo en el centro.
- 2026-01-11: vale también la **hoguera de almas** (una segunda receta igual). Las cadenas son las
  de hierro (`iron_chain`).
- 2026-01-11: la receta se genera con datagen usando referencias directas a los items.
  ~~Definir la receta en el dominio con un `RecipeDescriptor`~~: no se hizo; no aporta nada para
  una sola receta.
- 2026-12-14: el datagen (recetas e idiomas) solo corre en Fabric y lo generado se guarda en git en
  `src/generated/<drop de Minecraft>/`; NeoForge usa lo de su misma versión.

## Abierto

Nada de momento.
