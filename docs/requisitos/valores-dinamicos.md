# Valores dinámicos de los platos

## Decidido

- 2026-01-11: cada plato es un item fijo por tipo (bocadillo, guiso, ensalada, macedonia, basura),
  pero sus valores van en **componentes de datos** de cada `ItemStack`, calculados desde el `Dish`
  del dominio: `FOOD` (nutrición y saturación), `CONSUMABLE` (el efecto al comerlo), `LORE` y
  `ENCHANTMENT_GLINT_OVERRIDE`.
- 2026-01-11: los componentes se guardan solos con el mundo y el inventario, y solo se apilan los
  platos con los mismos valores.
- 2026-01-11: los platos no tienen recetas JSON: solo los crea el wok.

## Abierto

Nada de momento.
