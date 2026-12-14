# Cocina en el wok

## Decidido

- 2026-01-03: el wok admite como mucho **9 ingredientes**.
- 2026-01-03: el **tipo de plato** sale de la categoría de los ingredientes, por orden: pan →
  bocadillo; carne → guiso; verdura → ensalada; fruta → macedonia; si no hay ninguna, guiso.
- 2026-01-03: sale **basura** si hay efectos de tipos distintos o si todos los ingredientes son
  pociones.
- 2026-01-03: **nutrición y saturación** del plato son la suma de las de los ingredientes.
- 2026-01-03: el **efecto** suma las duraciones; el nivel es mínimo + máximo de los niveles si hay
  más de un efecto, o el del único efecto si hay uno.
- 2026-01-05: cada poción devuelve un **frasco vacío** en la salida de frascos (como mucho 64).
- 2026-06-24: cocinar tarda **200 ticks** (unos 10 segundos), con una flecha de progreso.
- 2026-06-24: los platos **iguales se apilan** en la salida; si son
  distintos, el wok espera a que se vacíe la salida.
- 2026-06-24: el plato lleva en la descripción (*lore*) el efecto en morado y los ingredientes
  usados; los platos con efecto tienen el **brillo de encantamiento**.
- 2026-06-25: las casillas de entrada solo aceptan **comida o pociones**.
- 2026-12-14: las categorías se leen de las etiquetas comunes `c:` (`c:foods/bread`,
  `c:foods/raw_meat`, `c:foods/cooked_meat`, `c:foods/vegetable`, `c:foods/fruit`,
  `c:foods/berry`), que rellenan Fabric API, NeoForge y otros mods. Carne cruda y cocinada cuentan
  como carne; fruta y bayas, como fruta.

## Abierto

Nada de momento.
