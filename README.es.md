# Mixed Meals

[English](README.md) · 🌐 **Español**

**Cocina comida y pociones de vanilla juntas en un Wok para crear platos personalizados y apilables — y combina los efectos de las pociones para que sus duraciones se sumen.**

¿Alguna vez quisiste que tu Visión Nocturna durase **1 hora en vez de 3 minutos**? Mixed Meals te deja echar varias pociones de Visión Nocturna (más algo de comida) a un Wok y llevarte un único plato apilable que da Visión Nocturna durante la duración *combinada*. Se acabó hacer malabares con un montón de pociones cortas.

---

## Qué hace

- 🍳 Añade un bloque **Wok**: una pequeña estación de cocina con una cuadrícula de ingredientes 3×3.
- 🥘 Convierte comida + pociones normales en **5 platos personalizados**: Bocata, Estofado, Ensalada, Macedonia y Basura.
- ⏫ **Suma las duraciones de los efectos**: combina pociones del mismo efecto y el plato resultante dura tanto como todas ellas juntas.
- 📦 Los platos son items **apilables** (a diferencia de las pociones), así que puedes llevar muchos a la vez.
- 🍾 Te **devuelve las botellas de cristal** vacías por cada poción que cocines.
- ✨ Los platos con efecto reciben el **brillo de encantamiento**, y su descripción (tooltip) lista el efecto y los ingredientes usados.

---

## Primeros pasos

### 1. Fabrica el Wok

|       |         |       |
|:-----:|:-------:|:-----:|
|       | Caldero |       |
| Cadena de hierro |  | Cadena de hierro |
|       | Hoguera |       |

> También sirve una **Hoguera de almas** en lugar de la hoguera normal.

### 2. Añade ingredientes

Haz clic derecho sobre el Wok colocado para abrirlo. La cuadrícula 3×3 solo admite **comida o pociones** — hasta 9 ingredientes (un item por casilla).

### 3. Espera a que se cocine

La flecha se va llenando durante ~10 segundos. Al terminar, el plato aparece en la casilla de salida, y las botellas vacías aparecen en la segunda casilla de salida.

![Cocinando pan, zanahorias y filete en el Wok](docs/media/1-cocinar.gif)

### 4. A comer

Coge tu plato. Si cocinas la misma receta otra vez, los platos idénticos se **apilan** en la salida.

---

## La función estrella: combinar duraciones de efectos

Cuando cocinas pociones juntas, **sus duraciones se suman** en un único plato.

**Ejemplo — Visión Nocturna de larga duración:**
1. Pon **1 comida** (p. ej. pan, una zanahoria, un filete…) en la cuadrícula. *(Necesitas al menos una comida real — solo pociones se convierte en Basura.)*
2. Añade varias pociones de **Visión Nocturna**.
3. Cocina.

![Seis pociones de Visión Nocturna y un pan, cocinados en un plato de 48 minutos](docs/media/2-sumar-efectos.gif)

El plato resultante da **Visión Nocturna durante la suma de la duración de todas las pociones**. Ocho pociones de 8 minutos → aproximadamente una hora de Visión Nocturna en un solo bocado apilable — y recuperas 8 botellas vacías.

![Comer el plato de noche da Visión Nocturna](docs/media/3-comer.gif)

> ⚠️ Todos los efectos deben ser del **mismo tipo**. Mezclar, por ejemplo, Visión Nocturna + Fuerza produce **Basura**. Cocina un efecto cada vez.

Combinar varias pociones además tiende a **subir el nivel del efecto** (mezcla el amplificador más bajo con el más alto), así que las pociones apiladas pueden salir más fuertes además de más largas.

---

## ¿Qué plato me sale?

El tipo de plato lo decide la comida que metas (gana la primera coincidencia):

| Si tus ingredientes incluyen… | Obtienes… |
|-------------------------------|-----------|
| Pan                           | **Bocata** |
| Carne (y nada de pan)         | **Estofado** |
| Verduras (y nada de lo anterior) | **Ensalada** |
| Fruta (y nada de lo anterior) | **Macedonia** |
| Nada de lo anterior           | **Estofado** |

Sale **Basura** cuando la mezcla no tiene sentido:
- Combinaste efectos de poción **distintos**, o
- Usaste **solo pociones** sin comida real.

La **nutrición y la saturación** de un plato son la suma de todos sus ingredientes, así que ingredientes más contundentes dan platos más saciantes. Las categorías de comida usan los tags comunes `c:`, que comparten Fabric y NeoForge, así que la comida de otros mods bien etiquetada también funciona.

---

## Requisitos

Minecraft **26.1** a **26.4**, con cualquiera de los dos loaders:

- **Fabric**: [Fabric Loader](https://fabricmc.net/) 0.20.1+, [Fabric API](https://modrinth.com/mod/fabric-api) y [Fabric Language Kotlin](https://modrinth.com/mod/fabric-language-kotlin).
- **NeoForge**: [NeoForge](https://neoforged.net/) y [Kotlin for Forge](https://modrinth.com/mod/kotlin-for-forge).

## Instalación

1. Instala Fabric Loader o NeoForge para tu versión de Minecraft.
2. Pon **Mixed Meals** y sus requisitos de arriba en tu carpeta `mods/`.
3. Lanza el juego.

---

## Desarrollo

El desarrollo está documentado en inglés en el [README](README.md#development); los requisitos
y decisiones, en español en [`docs/`](docs/requisitos/README.md).

**¡Se aceptan PRs!** Arreglos, platos nuevos, texturas, traducciones o ajustes de balance. Si no
tienes clara una idea, abre antes un issue.

## Licencia

CC0-1.0 — ver [LICENSE](LICENSE).
