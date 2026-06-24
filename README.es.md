# MixedMeals

[English](README.md) · 🌐 **Español**

**Cocina comida y pociones de vanilla juntas en un Wok para crear platos personalizados y apilables — y combina los efectos de las pociones para que sus duraciones se sumen.**

¿Alguna vez quisiste que tu Visión Nocturna durase **1 hora en vez de 3 minutos**? MixedMeals te deja echar varias pociones de Visión Nocturna (más algo de comida) a un Wok y llevarte un único plato apilable que da Visión Nocturna durante la duración *combinada*. Se acabó hacer malabares con un montón de pociones cortas.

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

### 4. A comer

Coge tu plato. Si cocinas la misma receta otra vez, los platos idénticos se **apilan** en la salida.

---

## La función estrella: combinar duraciones de efectos

Cuando cocinas pociones juntas, **sus duraciones se suman** en un único plato.

**Ejemplo — Visión Nocturna de larga duración:**
1. Pon **1 comida** (p. ej. pan, una zanahoria, un filete…) en la cuadrícula. *(Necesitas al menos una comida real — solo pociones se convierte en Basura.)*
2. Añade varias pociones de **Visión Nocturna**.
3. Cocina.

El plato resultante da **Visión Nocturna durante la suma de la duración de todas las pociones**. Ocho pociones de 8 minutos → aproximadamente una hora de Visión Nocturna en un solo bocado apilable — y recuperas 8 botellas vacías.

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

La **nutrición y la saturación** de un plato son la suma de todos sus ingredientes, así que ingredientes más contundentes dan platos más saciantes. Las categorías de comida usan los tags comunes estándar de Fabric, así que la comida de otros mods bien etiquetada también funciona.

---

## Requisitos

- Minecraft **26.2**
- [Fabric Loader](https://fabricmc.net/) **0.19.3+**
- [Fabric API](https://modrinth.com/mod/fabric-api)
- [Fabric Language Kotlin](https://modrinth.com/mod/fabric-language-kotlin)

## Instalación

1. Instala Fabric Loader para Minecraft 26.2.
2. Pon **MixedMeals**, **Fabric API** y **Fabric Language Kotlin** en tu carpeta `mods/`.
3. Inicia el juego.

---

## Compilar desde el código fuente

```bash
./gradlew build
```

El jar generado aparece en `build/libs/`. El proyecto usa Java 25 (requerido por Minecraft 26.2); Gradle se encarga de provisionar un toolchain compatible. Para lanzar un cliente de desarrollo:

```bash
./gradlew runClient
```

---

## Para desarrolladores — ¡se aceptan contribuciones! 🤝

**¡Las PRs están abiertas y son muy bienvenidas!** Ya sea un arreglo de bug, un plato nuevo, mejores texturas, traducciones o un ajuste de balance — siéntete libre de abrir una Pull Request.

Algunas pistas para empezar:

- Las reglas de cocina viven en la **capa de dominio** (`src/main/kotlin/.../domain/`) y son Kotlin puro, sin framework y con tests unitarios — empieza ahí para entender o cambiar cómo se resuelven los platos y los efectos.
- El pegamento con Minecraft (bloque, block entity, menú, fábrica de items) está en `src/main/kotlin/.../fabric/`.
- Ejecuta los tests con `./gradlew test`, y prueba los cambios en el juego con `./gradlew runClient`.
- Las decisiones de diseño están documentadas como ADRs en [`docs/adr/`](docs/adr).

Si tienes dudas sobre una idea, abre un issue primero y lo hablamos. Nuevos tags de ingredientes, tipos de plato y reglas de combinación de efectos son todos bienvenidos.

---

## Licencia

CC0-1.0 — ver [LICENSE](LICENSE).
