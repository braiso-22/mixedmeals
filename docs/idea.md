# Mixed Meals

## La idea

Un mod de cocina: un **wok** donde se mezclan comida vanilla y pociones para obtener un plato
propio, que se puede apilar y que suma la duración de los efectos de las pociones. Por ejemplo,
ocho pociones de visión nocturna y un pan dan un único bocadillo con una hora de visión nocturna,
en vez de ir cargando pociones cortas que no se apilan.

## Reglas de cocina

- El wok tiene una rejilla de 3×3: hasta 9 ingredientes, solo comida o pociones.
- El **tipo de plato** depende de la categoría de los ingredientes (gana la primera que aparezca):
  pan → **bocadillo**; carne → **guiso**; verdura → **ensalada**; fruta o bayas → **macedonia**;
  ninguna → guiso.
- Sale **basura** si se mezclan efectos distintos o si solo hay pociones, sin comida.
- **Nutrición y saturación** son la suma de las de todos los ingredientes.
- El **efecto** suma la duración de todos los efectos (todos del mismo tipo). El nivel es la suma
  del mínimo y el máximo de los niveles si hay más de un efecto, o el del único efecto si hay uno:
  juntar pociones da platos más largos y también más fuertes.
- Por cada poción se devuelve un **frasco vacío** en la segunda salida.

## Arquitectura

Las reglas de cocina son Kotlin puro en `mixedmeals.domain` (`Wok`, `Dish`, `DishType`,
`Ingredient`, `IngredientTag`, `MagicEffect`, `Amplifier`, `Duration`…), sin nada de Minecraft ni
de los loaders, y se prueban con tests JUnit normales. Fuera del dominio están los adaptadores
con Minecraft: el bloque, la block entity y el menú del wok, el paso de `ItemStack` a
`Ingredient` y de `Dish` a `ItemStack`, el registro y el datagen. Así las reglas no dependen de
la versión de Minecraft ni del loader.
