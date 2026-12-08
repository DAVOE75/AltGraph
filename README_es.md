<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/logo-1.png" alt="ALTGRAPH Logo" width="150" />
</p>
# ALTGRAPH (v3.0 EVOLUTION)
<p>Leer en: <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README.md"> English</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_es.md"> Español</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_fr.md"> Français</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_it.md"> Italiano</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_de.md"> Deutsch</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_pt.md"> Português</a></p>

<p align="center">
 <a href="https://github.com/DAVOE75/ALTGRAPH/releases/latest"><img src="https://img.shields.io/github/v/release/DAVOE75/ALTGRAPH?style=flat-square&logo=android&logoColor=white&label=Versi%C3%B3n&color=00C853" alt="Última versión" /></a>
 <a href="https://github.com/DAVOE75/ALTGRAPH/releases"><img src="https://img.shields.io/github/downloads/DAVOE75/ALTGRAPH/total?style=flat-square&logo=github&logoColor=white&label=Descargas&color=0091EA&_v=1" alt="Descargas totales" /></a>
 <img src="https://img.shields.io/badge/Dispositivo-Karoo_2_•_Karoo_3-1B1B1B?style=flat-square&logo=googlemaps&logoColor=00E676" alt="Compatibilidad Karoo" />
 <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/LICENSE"><img src="https://img.shields.io/github/license/DAVOE75/ALTGRAPH?style=flat-square&label=Licencia&color=455A64" alt="Licencia" /></a>
 <a href="https://buymeacoffee.com/hesiox"><img src="https://img.shields.io/badge/Donar-Buy_Me_a_Coffee-FF813F?style=flat-square&logo=buy-me-a-coffee&logoColor=white" alt="Buy Me A Coffee" /></a>
</p>

**ALTGRAPH** es una extensión de rendimiento y altimetría profesional de última generación para ciclocomputadores **Hammerhead Karoo** (Karoo 2 y Karoo 3) desarrollada por **hesiOX** utilizando el SDK oficial `karoo-ext`.
Revoluciona el concepto tradicional de altimetría ciclista incorporando una **Suite de 7 Modelos de Visualización Altimétrica**, telemetría biomecánica, análisis metabólico y avisos por voz en tiempo real.

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/logo.png" alt="ALTGRAPH Logo" width="350" />
</p>

## VERSIÓN 3.0.55: MODO PUERTO, TIPOGRAFÍAS NUEVAS Y ESTRATEGA MEJORADO

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/climb_mode_3055.png" alt="Climb mode" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/climb_mode_3055_b.png" alt="Climb mode on a steeper block" width="270" />
</p>

- **Modo puerto** (Estratega y Clinómetro): al empezar un puerto los colores siguen la pendiente del bloque activo, con destello y pitido de entrada, nombre y categoría, barra de progreso y aviso «CIMA» con tu tiempo al coronar. Sombra de texto opcional. El nombre se lee de los puertos de la ruta, igual que el perfil del puerto.
- **Estratega**: elige las dos cifras grandes (distancia, tiempo a próxima cima, tiempo a meta, desnivel, VAM, pendiente, hora de llegada, altitud, distancia a cima).
- **Clinómetro**: escala en dos tramos (extremo superior comprimido), panel reorganizado en tarjetas, paleta Wahoo de 11 bandas, chapa plateada ALTGRAPH© y la aguja larga oculta tras el arco interior.
- **Tipografías**: nueva fuente de datos (Saira, Saira Narrow, Oswald, SIL OFL) para los números de todas las vistas, independiente de la fuente de texto.
- **Mapa**: la ruta y la línea del Horizonte en el mapa usan ahora el esquema de color elegido.
- **Horizonte**: distancia de predicción de 500 m y más mejoras al seguir la carretera.

## VERSIÓN 3.0.54: SEGUNDO ARCO DEL CLINÓMETRO, ARCOS LATERALES, ZONAS Y DESTELLO

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_3054.png" alt="Clinometer with side arcs" width="270" />
</p>

- **El doble arco ahora es configurable**: el arco interior puede mostrar pendiente media, velocidad, potencia, frecuencia cardiaca o cadencia, con dos agujas opcionales.
- **Zonas**: frecuencia cardiaca en 5 zonas según tu FC máxima y potencia en 7 zonas según tu FTP, con la zona indicada como "Z3". El arco de velocidad usa colores de cuentarrevoluciones (mph con unidades imperiales).
- **Arcos laterales** en el anillo abierto, el círculo casi cerrado y el anillo brújula: elige un dato para cada lado, con su propia escala, colores de zona y un puntero deslizante.
- **Destello**: un brillo interior suave del color de cada zona en los 15 diseños, con deslizadores de intensidad y radio y opción de un solo color.
- Interruptores para mostrar u ocultar la escala del reloj principal y la de los arcos secundarios. Aguja blanca con borde fino del color de la pendiente, y la cifra grande se centra sobre sus dígitos.
- **Horizonte (vista libre)**: los bloques del Estratega usan las mismas pendientes que el 3D y quedan anclados mientras avanzas, la ruta ya no se queda en línea recta ni en la calle anterior, los nombres de calle cambian antes y el clinómetro usa la pendiente del Horizonte cuando Karoo marca 0 %.
- Una ruta desactivada ya no se queda en el mapa, y el Estratega usa la fuente elegida en Estilo.

## VERSIÓN 3.0.53: CLINÓMETRO, ESTRATEGA RENOVADO Y TERRENO DE 5 m MÁS INTELIGENTE

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053.png" alt="Estratega de altimetría y Clinómetro" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053_b.png" alt="Estratega de altimetría con el Clinómetro de doble arco" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053_c.png" alt="Estratega de altimetría con el Clinómetro termómetro" width="270" />
</p>

### Clinómetro (nuevo campo ELITE)

Un reloj para la pendiente actual, como un velocímetro de coche pero de inclinación. Añade el campo **Clinómetro** a un perfil de ruta y configúralo en **ELITE > Clinómetro**:

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_styles.png" alt="Los 15 diseños del Clinómetro" width="640" />
</p>

- **15 diseños**, cada uno con su miniatura en el selector: arco, semicírculo, anillo abierto, bloques, arco fino, sin aguja, círculo casi cerrado, doble arco (media + actual), anillo brújula, termómetro vertical, perfil en vivo, zonas de esfuerzo, arco con flecha de tendencia, barra horizontal y nivel de burbuja.
- **Escala**: completa (-20 % a +20 %), solo subidas (0 % a 30 %), mixta (-10 % a +25 %) o la tuya con Desde/Hasta. Los colores se reparten en proporción al rango, con rojo intenso del 17 % al 25 % y negro a partir de ahí.
- **Marcas** de 1 en 1, de 5 en 5 y de 10 en 10. Los números pueden verse todos o solo mínimo, 0 y máximo.
- **Tres campos configurables** debajo: pendiente actual, media y máxima, altitud, desnivel positivo y negativo, distancia, velocidad, velocidad media, potencia, pulso y cadencia, cada uno con su icono.
- Los colores siguen tu esquema de color, la tipografía sigue la pestaña Estilo y el "%" va pequeño y elevado, como en la gráfica 3D.
- Diseño **Zonas de esfuerzo / pendientes máx. y mín.**: bajo la cifra puedes mostrar la zona de esfuerzo actual (nombre y rango), la pendiente más baja y más alta de la ruta hasta ahora, ambas, o nada.
- Si el Karoo no da pendiente (por ejemplo un simulador con altitud fija), el reloj usa la pendiente de la ruta cargada.

### Estratega de altimetría, renovado

- Diseño nuevo y limpio: distancia restante y tiempo a la cima en cifras grandes, y los próximos bloques.
- Ahora sigue el **panel 2D**: tamaño de bloque, número de bloques o la nueva opción de **distancia total ("Próximos X m / km")**. Funciona con ruta, con el Horizonte Táctico y en marcha libre.
- **Dónde estás**: tu bloque lleva un borde blanco fino y se sombrea al avanzar. Con baliza móvil, los bloques terminados se oscurecen y al llegar al último se carga el siguiente grupo.
- El **tema del radar** (Oasis, Crisol, Bruma, Campo de fuerza) se aplica a los bloques. Las cifras son blancas con un contorno fino y sombra, siempre con un decimal y un "%" pequeño y elevado.
- El aviso de ataque es ahora una banda compacta que ya no tapa los datos.

### Terreno de 5 m más inteligente con ruta cargada

Donde un paquete provincial de 5 m cubre la ruta, el perfil de la ruta se refina con él, conservando la altitud propia de la ruta en puentes y túneles. En la ruta de prueba el desnivel pasó de 802 m a 819 m.

### Horizonte Táctico

- Nueva opción **Preferir vías principales**: en un cruce la salida se elige por categoría de vía (principal, secundaria, local, caminos).
- El tamaño de sub-bloque ofrece ahora **Auto** (por defecto) y **20 m**.
- El marcador de cruce muestra rotonda (○), cruce (+) o duda (?).

### Otras mejoras

- Etiquetas de pendiente más grandes en el visor de puerto, aprovechando el hueco entre vecinas.
- Colores de baliza naturales, y el ciclista del radar toma el color de la baliza.

## VERSIÓN 3.0.50: COLORES DE PENDIENTE, AJUSTES AGRUPADOS Y MEJORAS DEL HORIZONTE (3.0.30 – 3.0.50)

### Esquemas de color de pendiente

Nuevo selector en **Estilo > Estilos de perfil y colores > Esquema de colores de pendiente**, con 11 paletas. Cada opción muestra su franja de colores en el desplegable. Se aplica al perfil 3D, a la barra de ruta, al mapa, a la cabecera y al visor de puertos. Por defecto se mantiene la escala clásica de AltGraph.

De izquierda a derecha, cada franja va del descenso fuerte al muro (más del 17 %). Los números pequeños de encima indican la pendiente (%) de cada color:

| Esquema | Colores | Estilo |
|---|---|---|
| **AltGraph** (por defecto) | <img src="art/schemes/altgraph.svg?v=2" width="330" alt="AltGraph" /> | La escala clásica |
| **Wahoo** | <img src="art/schemes/wahoo.svg?v=2" width="240" alt="Wahoo" /> | Inspirada en Wahoo: grises, verdes, amarillo, naranja y granate |
| **Viridis** | <img src="art/schemes/viridis.svg?v=2" width="270" alt="Viridis" /> | Apta para daltónicos |
| **Magma** | <img src="art/schemes/magma.svg?v=2" width="270" alt="Magma" /> | Estilo lava |
| **Turbo** | <img src="art/schemes/turbo.svg?v=2" width="270" alt="Turbo" /> | Arco iris vivo |
| **Cividis** | <img src="art/schemes/cividis.svg?v=2" width="270" alt="Cividis" /> | Apta para daltónicos |
| **Alpenglow** | <img src="art/schemes/alpenglow.svg?v=2" width="270" alt="Alpenglow" /> | Atardecer alpino |
| **Océano a fuego** | <img src="art/schemes/ocean-fire.svg?v=2" width="270" alt="Océano a fuego" /> | Descensos fríos, subidas cálidas |
| **Terreno** | <img src="art/schemes/terrain.svg?v=2" width="270" alt="Terreno" /> | Aspecto de mapa físico |
| **Neón** | <img src="art/schemes/neon.svg?v=2" width="270" alt="Neón" /> | Estilo ciclocomputador moderno |
| **Ámbar monocromo** | <img src="art/schemes/amber.svg?v=2" width="270" alt="Ámbar monocromo" /> | Sobrio y elegante |

### Ajustes más claros

* Cada pestaña (Estilo, 3D, 2D, VAM, Pro y Elite) se organiza en **grupos plegables**: tarjetas de color con icono, resumen de sus opciones y flecha. Disponible en los seis idiomas.
* El fondo blanco de las gráficas está ahora en *Estilos de perfil y colores*.

### Cabecera 3D y datos de Karoo

* Ocho datos más de Karoo para la cabecera 3D: desnivel, pendiente, potencia normalizada, altitud, velocidad, distancia, W/kg y potencia media. Sin ruta también están potencia, pulso y cadencia. Sin dato se muestra «--».
* Corregido: la velocidad media se quedaba en 0. Ahora usa una media propia en movimiento cuando Karoo no la proporciona.
* Opción para redondear las pendientes del gráfico 3D a números enteros (desactivada por defecto, con un decimal).
* Cabecera: la unidad ya no pisa el título, separadores finos entre columnas, sin etiquetas de distancia negativas, número grande sin solaparse con fuentes XL/XXL y nueva fuente XXL.

### Gráficos

* Eje vertical automático con presets, margen inferior del 5 %, animación más rápida y selector de exageración vertical (de x5 a x40).
* Líneas separadoras de bloques opcionales, opción para ocultar las líneas de cota (el texto se mantiene), perfil 2D plano opcional y botones de zoom configurables por gráfica.
* Visor de puertos: las etiquetas de distancia del eje X ya no se superponen y el rayado del muro de desarrollo es más limpio.
* Perfil TV 2D: los textos se ajustan al espacio sin salirse ni solaparse, se elimina el título «Lista de puertos» y los nombres de cima se colocan siempre que hay hueco.

### Horizonte Táctico (sin ruta)

* Correcciones: tras giros de 180° sobre la misma carretera, rotondas tratadas como de sentido único, carreteras previstas cortadas en tramos cortos (el 0 % por delante en rectas) y vista atascada en 500 m.
* La distancia predictiva se separa del zoom, con opción de igualar el zoom al radar. Es la vista por defecto, y un toque en el gráfico baja por distancias más cortas y vuelve a empezar. Opciones de 1 a 10 km, más 15 y 20 km.
* Alertas sin ruta, botones de desplazamiento, baliza al 20 %, nombre de calle de respaldo y la línea predicha del mapa con toda la distancia predictiva.
* Al terminar una ruta cargada, o al salirte de ella en un desvío, vuelve al Horizonte Táctico hasta que la retomes.

### Rutas

* **Ruta recorrida en sentido contrario** (opción de Karoo): se reinician correctamente las distancias, el desnivel y los puertos.
* Distancia de la salida tomada de Karoo y reinicio del progreso en rutas circulares.
* Sin desplazamiento continuo con la baliza fija y mejor reconocimiento de salidas de rotonda y de continuación por la vía principal.

### Terreno de 5 m

<p align="center">
 <img src="art/terrain_5m_vs_30m.png?v=1" alt="Misma carretera de 3 km muestreada en malla de 30 m y de 5 m" width="900" />
</p>

**La misma carretera con dos resoluciones de malla.** Un corte de 3 km del modelo MDT05: la malla de 30 m (la resolución habitual por defecto) convierte la carretera en grandes escalones y suaviza las pequeñas subidas y bajadas, mientras que la de 5 m sigue el terreno real. En el detalle de 600 m la malla de 30 m se aleja hasta 1,7 m del terreno de 5 m y, de media en todo el corte, 0,4 m (la de 5 m es la referencia, así que esto mide el detalle que se pierde a 30 m, no la precisión absoluta). La malla de 30 m de la figura se calcula con los mismos datos del MDT05, de modo que solo cambia la resolución.

* El índice de provincias va incluido y se ve sin conexión; ya contempla Granada, Guadalajara, Huelva y Huesca.

---

## VERSIÓN 3.0.29: HORIZONTE TÁCTICO, MAPA SIN RUTA Y TERRENO DE 5 m EN TODA ESPAÑA

* **Encabezado 3D sin ruta**: ahora puedes elegir velocidad actual y velocidad media, además de desnivel, distancia, altura y pendientes. Las opciones están en **PRO > Encabezado 3D sin ruta**.
* **Road Horizon mejorado**: reconocimiento más fiable de la calle bajo el ciclista en cruces, calles conectadas y tramos sin datos cercanos; mantenimiento de la calle actual y recuperación más estable fuera del mapa.
* **Línea predictiva en el mapa**: sin ruta cargada, muestra la carretera prevista coloreada por pendiente. Se puede activar o desactivar y usar degradado suave desde **PRO**.
* **Rutas cargadas**: las rutas se mantienen como navegación con su trazado, puertos y superposición en el mapa.
* **Terreno 5 m**: disponible para 22 provincias: A Coruña, Albacete, Alicante, Almería, Asturias, Badajoz, Barcelona, Bizkaia, Burgos, Cantabria, Castellón, Ceuta, Ciudad Real, Cuenca, Cáceres, Cádiz, Córdoba, Madrid, Murcia, Valencia, Álava y Ávila.

## VERSIÓN 3.0.27: HORIZONTE TÁCTICO (ROAD HORIZON) Y TERRENO DE 5 m PARA ESPAÑA
Las últimas versiones añaden la previsión de la carretera por delante cuando no hay ruta cargada, un terreno más preciso y las herramientas para gestionarlo.

### Horizonte Táctico (Road Horizon): previsión sin ruta

* Muestra el perfil de elevación de la carretera que tienes por delante cuando no hay ruta cargada, en la vista 3D y en el radar altimétrico. Sigue la carretera por la que vas con los mapas offline de la propia Karoo y un modelo de terreno, y dibuja los siguientes kilómetros con los colores de pendiente de siempre.
* Usa los mismos modos de baliza que las rutas: baliza fija al 20 % de la ventana (20 % detrás de ti, 80 % por delante) o baliza móvil con saltos de página. La rejilla de bloques queda anclada a la carretera, así que los porcentajes y los colores no cambian mientras avanzas.
* Cruces: cuando el camino no está claro, el perfil sigue dibujando. Elige la regla que sigue: izquierda, recto, derecha; la calle con el mismo nombre; o el menor giro. Una «interrogación» opcional marca dónde empieza la suposición, y si te sales, se recalcula solo.
* Reconoce la carretera en la que estás a partir de tu trayectoria reciente, sea cual sea el sentido en que esté dibujada en los datos del mapa, y prefiere la más cercana. Preferencia opcional por los carriles bici. Los puentes y túneles se dibujan planos y las rotondas salen por la salida que sigue tu dirección.
* Mensajes claros en lugar de un perfil plano engañoso: sin mapa offline, sin carretera detectada o sin datos de terreno.
* Calibra las alturas con el barómetro, muestra un nivel de «confianza del terreno» y puede aprender pequeñas correcciones de tus propias salidas.
* Opciones en la **pestaña PRO** (tarjeta del Horizonte Táctico): zoom del horizonte (de 500 en 500 m hasta 30 km), tamaño de subbloque (50, 100, 250 o 500 m), suavizado del terreno, rumbo al estar parado, dónde mostrarlo (radar, 3D o ambos), aviso de subida fuerte, pendiente máxima y un botón para restablecer. Cada opción lleva una breve descripción y respeta las unidades métricas o imperiales.
* Solo se aplica a las salidas libres: con una ruta cargada, todo funciona como antes.

### Terreno de 5 m por provincias (España)

* Terreno opcional con resolución de 5 m, procedente del **MDT05** del Instituto Geográfico Nacional (CNIG), que se instala provincia a provincia desde la pestaña PRO. El desplegable aparece cuando el mapa de España (`spain.map`) está en los mapas offline de la Karoo.
* Disponibles ahora: A Coruña, Albacete, Alicante, Almería, Asturias, Badajoz, Barcelona, Bizkaia, Burgos, Cantabria, Castellón, Ceuta, Ciudad Real, Cuenca, Cáceres, Cádiz, Córdoba, Madrid, Murcia, Valencia, Álava y Ávila. Puedes borrar una provincia en cualquier momento para liberar espacio, y donde no haya ninguna instalada se usa el terreno de 30 m.
* En pruebas con unos 58 km de salidas grabadas por Alicante, el error típico del desnivel previsto en los siguientes 500 m bajó de unos 2,3 m a menos de 1 m. Los resultados pueden variar en otras zonas.
* Datos de terreno: Obra derivada de MDT05 CC-BY 4.0 scne.es (Instituto Geográfico Nacional).

### Gestión del terreno

* El terreno de 30 m se descarga por Wi-Fi (y, si lo permites, con datos móviles) para la zona que te rodea, con un radio de 10 a 210 km. El botón «Descargar terreno ahora» se pone verde cuando está todo.
* Borra el terreno descargado con un solo botón, o deja que AltGraph borre el que ya no usas a los 30, 60, 90 o 180 días.
* El terreno se guarda en la carpeta propia de AltGraph, así que no necesita permiso de almacenamiento.

### Zoom y controles

* Acercar y alejar están disponibles como acciones extra de la Karoo, para mandos que puedan activarlas (la Karoo reserva sus propios botones para cambiar de página).
* El radar altimétrico sigue siempre el zoom del mapa, y el 3D Global puede seguir opcionalmente el zoom del radar.
* Zoom por velocidad opcional para rutas cargadas: desde 250 m a poca velocidad hasta 5 km a mucha velocidad.

### Prueba con una salida grabada

* Un botón de la pestaña PRO reproduce un archivo GPX e indica cuánto de la carretera y de las alturas previstas coincide con la salida real.

---

## VERSIÓN 3.0: EVOLUCIÓN

La 3.0 busca que AltGraph sea más fácil de configurar, más claro a la luz del sol y más útil en ruta.

* **Plantillas de ajustes** (pestaña Estilo): Montaña, Llano y gravel, Competición y Limpio aplican de una vez un conjunto de ajustes visuales. La plantilla elegida queda marcada mientras no retoques nada. Nunca tocan tu FTP, peso, licencia, avisos de voz ni la transmisión. Incluye «Restablecer ajustes visuales».
* **Fondo blanco y estilo Cartel**: gráficas con fondo blanco y un estilo Cartel (cuerpo negro, líneas de bloque doradas, barra de escala lateral); botones de zoom y textos del visor de puertos adaptados al modo claro.
* **Escala vertical ajustada al tramo visible** (opcional): el perfil se adapta a las altitudes que ves (mediana de 3 puntos, margen superior, regla del nivel del mar, histéresis) y muestra la exageración vertical (p. ej. `14x`).
* **Filtro de puntos de interés**: un interruptor principal despliega la lista de tipos de Hammerhead (estación de ayuda, cajero, bar, cafetería, mirador, agua, bodega…). Se filtra por el tipo real del punto, no por su nombre.
* **Próximo avituallamiento** (opcional): distancia al próximo punto de agua, ayuda, comida, cafetería, tienda, gasolinera o bar de tu ruta.
* **Hora estimada de llegada y ritmo de desnivel** (opcionales): llegada calculada con tu velocidad media en movimiento y desnivel por hora.
* **Visor de puertos**: nota de dificultad opcional (tipo índice Fiets) y resumen por voz al coronar con tu tiempo, la pendiente media y la VAM.
* **Radar altimétrico**: respeta las esquinas redondeadas del Karoo, la franja izquierda se rellena con la ruta recorrida, el tramo ya recorrido se sombrea junto con sus porcentajes, el % se ve aunque el tramo sea más largo que la pantalla y la pendiente máxima se coloca donde ocurre.
* **Encabezado 3D más flexible**: el nombre de la ruta y las pendientes (actual, media y máxima) son interruptores separados; barra de escala opcional, texto de pendiente en negro sobre amarillo y naranja (opcional) y curvas de herradura legibles sobre fondo blanco.
* **Detalles**: botones de zoom y de paso de página más pequeños, redondeados y alineados; sin cartelitos «OASIS»; separación de bloques continua.
* **Desnivel acumulado más fiable**: el desnivel que cuentan los hitos y el resumen por voz filtra el ruido y la deriva lenta del barómetro (solo suma una subida cuando supera 2 m).
* **Unidades métricas o imperiales** (pestaña Estilo): los textos de las gráficas, el radar, el visor de puertos, el perfil TV 2D y el panel pasan a pies y millas. La voz también habla en las unidades elegidas.
* **Leyenda de escala de bloques opcional**: el texto «Cada bloque = X / Cada sub-bloque = Y» bajo la gráfica 3D se puede ocultar, y entonces el perfil gana ese espacio (la plantilla Limpio la oculta).

---

## VERSION 2.8: BALIZA PERSONALIZABLE, TRANSMISIÓN Y MARCHA RECOMENDADA

* **Baliza del ciclista en el 3D global**: posición exacta por distancia (sin desfase) y opciones de tamaño, forma (círculo, rombo, flecha) y color en el panel.
* **Engranaje recomendado**: se calcula con la pendiente en tu posición exacta de la ruta y según tu **transmisión** (platos y piñones configurables en la pestaña 3D). En el visor de puertos muestra «Rec. ⚙ XxY» según la pendiente media del puerto.
* **Nuevo icono de ciclista KGhost**: blanco con borde negro interior para el rival virtual y relleno rojo con borde rojo intenso para el ciclista; flecha entre ambos más fina y corta.
* **Nuevos valores por defecto**: rotación TV 2D y resaltado de subidas activados; barra de potencia, barra en perspectiva isométrica, barra de energía y segmentos Strava desactivados.
* Etiqueta «Barra de Zona de Entrenamiento» traducida a los 6 idiomas.
* **Comportamiento de la baliza en 3D**: elige entre baliza fija (al 20 %, la gráfica se desplaza; por defecto) o baliza móvil con salto de página. Los bloques quedan anclados a la ruta, así que sus porcentajes y colores ya no cambian al avanzar.
* **Distancia de ruta**: total y restante en la gráfica 3D. Si ocultas la marcha recomendada, el perfil baja y gana altura.
* **Perfil más limpio (opcional)**: fusiona bloques vecinos del mismo color (No / Auto según el zoom / Siempre) y oculta los porcentajes dentro de un rango (p. ej. de -2 a 2).
* **Etiqueta de pendiente «Limpia» (opcional)**: número blanco alargado sin recuadro, con borde exterior fino y sombra, y un % pequeño como el símbolo de grados. Usa tu tipo de letra y se aplica al 3D global y al visor de puertos.
* **Mejoras 3D**: las etiquetas de pendiente quedan sobre el sombreado del tramo recorrido, el recuadro crece con el zoom, la regla muestra las distancias de los sub-bloques con zoom alto y las herraduras llevan una pequeña línea vertical sobre la gráfica.
* **Mapa**: la superposición de pendiente y su suavizado se redibujan al cambiar el ajuste.
* **Versión 2.9.2**: marcha recomendada calculada con la pendiente real justo delante del ciclista (sin desfase con los bloques); sin cabecera, el engranaje sube bajo el zoom y la gráfica baja y crece; «Ruta/Quedan» más grande, bajo la línea de altitud y con tu tipo de letra; los porcentajes de los bloques ya recorridos se atenúan; nueva opción para fusionar bloques vecinos dentro de un margen de pendiente (0 = desactivado, el bloque usa la media y su color).
* **Versión 2.9.3**: marcha recomendada según esfuerzo (cadencia objetivo: subidas 70-85, llano 85-95, bajadas 90-100 rpm; velocidad estimada con FTP, peso y FC); desnivel total y restante junto a «Ruta/Quedan», con opción de ponerlos a la izquierda o a la derecha; el porcentaje de cada bloque siempre cabe dentro del perfil; engranaje bajo el zoom también en apaisado y gráfica más baja.
* **Versión 2.9.4**: corregidos los botones de zoom y de paso de página en la gráfica global 3D (los de paso tapaban al zoom); botones de paso más pequeños y del mismo tamaño que el círculo que se ve; redibujado inmediato al pulsar.
* **Versión 2.9.5**: el desnivel junto a «Ruta/Quedan» pasa a ser opcional (desactivado por defecto) y los datos suben a la fila de los botones de zoom; la regla muestra más decimales (9,95 km); las carreteras recorridas dos veces se desdoblan en el mapa (ida y vuelta, cada una a un lado).
* **Versión 2.9.6**: los botones de zoom suben arriba siempre que se desactiva «Mostrar datos en el encabezado», aunque «Mostrar pendiente máxima» siga marcada.
* **Versión 2.9.7**: aviso de puerto (un banner durante la ruta 400 m antes de cada subida con su nombre, longitud, pendiente y categoría), panel en modo oscuro y claro con interruptor sol/luna, un único FTP compartido por toda la app y ajustes mejor ordenados. Se elimina la opción inacabada del virtual pacer.
* **Versión 2.9.8**: mejoras de visualización y legibilidad al sol en el **Perfil TV 2D**:
  * **Línea del perfil restante en blanco de alto contraste** (`#E0E0E0`), haciendo visible el relieve pendiente incluso bajo luz solar directa y con gafas de sol polarizadas.
  * **Línea vertical del ciclista recortada**: se acota a la altura del perfil de elevación para no atravesar la pantalla ni tapar el minimapa.
  * **Desnivel completado y restante**: se muestra debajo de los km recorridos (`+Xm`) y restantes (`-Ym`).
  * **Ajuste inteligente de km/desnivel restantes**: cuando el ciclista se acerca al final de la ruta y los datos restantes se quedan sin espacio en el margen derecho, se desplazan automáticamente a la izquierda de la línea vertical evitando que se corten.
  * **Lista de puertos (*Climb List*) de alto contraste y estado completado**: nombres y categorías en blanco nítido y ámbar brillante; al coronar un puerto, se marca con check y etiqueta verde (`✓ Superado` / `✓ Done`).
* **Versión 2.9.9**: mejoras de legibilidad al sol en el **Perfil TV 2D** (modo vertical):
  * **Línea vertical del ciclista extendida hasta el borde superior del perfil de elevación**: en orientación vertical, la línea blanca ahora sube hasta la línea de cota que separa el minimapa de la gráfica, quedando perfectamente centrada y visible bajo el sol a lo largo de toda la zona de la gráfica.
  * Posición de los textos de km completados y restantes ancada junto al punto del ciclista para mejor legibilidad en todas las posiciones de la ruta.
* **Versión 2.9.10**: corrección posición etiquetas km/desnivel en **Perfil TV 2D** vertical:
  * Las etiquetas de km recorridos y restantes (y desnivel) se muestran ahora en la **parte superior de la línea blanca**, pegadas a la línea de cota que separa el minimapa de la gráfica, no junto al punto del ciclista que podía estar en la zona baja del perfil y quedar oculto.
* **Versión 2.9.11**: la lista de puertos baja en modo vertical para no pegarse al título.
* **Versiones 2.9.13 a 2.9.16** (correcciones): en rutas de ida y vuelta por la misma carretera se elige el tramo que coincide con el sentido de la marcha (ya no salta al tramo de vuelta mientras aún subes, ni el perfil va al revés); al cargar otra ruta ya no quedan puertos ni líneas del mapa de la ruta anterior; en el Perfil TV 2D vertical las etiquetas horizontales de km y desnivel se ajustan en ambos extremos y el minimapa usa todo el ancho cuando no hay puertos.
* **Versión 2.9.17**: nueva opción de **fondo blanco** en las gráficas; etiquetas horizontales de km y desnivel en el Perfil TV 2D vertical; ajustes de maquetación del panel en todos los idiomas; la tipografía y el tamaño elegidos se aplican a todo el perfil 3D; sombreado direccional del relieve.
* **Versión 2.9.18**: nueva opción de **escala vertical ajustada al tramo visible** (perfil 3D, desactivada por defecto): la forma del terreno se ve a zooms cortos. Es opcional porque, en algunos zooms, una pendiente del 1,5 % puede parecer un puerto de montaña.
* **Versión 2.9.19**: nuevo estilo **Cartel** para el fondo blanco (cuerpo negro, líneas de bloque doradas y números de pendiente blancos); botones de zoom y textos del visor de puertos adaptados al modo claro; el tramo recorrido se oscurece en el modo Clásico y se aclara en Cartel; en el encabezado 3D, el nombre de la ruta y las pendientes (actual, media y máxima) son interruptores separados; en el perfil 2D, los valores restantes ya no llevan signo negativo.
* **Versión 2.9.20**: pulido del estilo Cartel: líneas de separación de bloques continuas en todos los modos; botones de zoom más pequeños, redondeados y translúcidos con los símbolos centrados; botones de paso de página a la altura del zoom; el nombre de la ruta ajusta la posición del zoom, el engranaje y los botones de paso.
* **Versión 2.9.21**: barra de escala lateral en el estilo Cartel; flechas de viento más separadas de la cinta; la cota de cima sustituye a la del bloque cuando coinciden; etiquetas de pendiente del fondo blanco clásico con relleno blanco, borde negro y sombra oscura.
* **Versión 2.9.22**: refinamientos del eje ajustado: la cima siempre queda dentro del gráfico, regla del nivel del mar, histéresis del 20 %, constantes ajustables y etiqueta de **exageración vertical** (p. ej. `14x`); relleno plano de los bloques (sin neblina) en el fondo blanco clásico; sin cartelitos «OASIS» en el perfil de puertos.
* **Versión 2.9.23**: el eje ajustado usa un filtro de mediana y deja aire arriba (los datos ocupan el 70 % de la altura, factor vertical 15, mínimo 30 m); **texto de pendiente en negro sobre amarillo y naranja** (opcional); **barra de escala lateral** opcional, para la gráfica de ruta 3D y para el perfil de puertos (activada por defecto); las curvas de herradura se ven en negro con borde blanco sobre fondo blanco; **filtro de puntos de interés** con un interruptor principal que despliega la lista de tipos de Hammerhead (estación de ayuda, cajero, bar, cafetería, mirador, agua, bodega…).

---

## VERSION 2.3: AVISOS POR VOZ DE SUPERFICIE (GRAVEL / MTB / ASFALTO) Y SELECTOR DE VOZ

En la versión 2.3, AltGraph amplía las capacidades del **Copiloto de Voz** con detección de terreno y personalización acústica avanzada:

* **Avisos de Tramos de Superficie (Grava / Sendero / Asfalto)**:
  * Detecta el cambio de superficie a través de waypoints/POIs en la ruta (`gravel`, `grava`, `ripio`, `sterrato`, `kies`, `trail`, `sendero`, `mtb`, `singletrack`, `asfalto`, `asphalt`, `road`, `paved`).
  * Anuncio por voz anticipado al entrar en el sector indicando el tipo de superficie y la longitud exacta del tramo antes del siguiente cambio. Ejemplo: *"Entrando en tramo de grava, durante 2,4 kilómetros"* o *"Entrando en tramo de sendero, durante 800 metros"*.
  * Interruptor independiente en los ajustes **ELITE > Copiloto por Voz**.
* **Selector de Voz Femenina / Masculina**:
  * Permite elegir en los ajustes del Copiloto por voz entre tono y timbre de voz femenino o masculino para una experiencia sonora totalmente adaptada al ciclista.
* **Sincronización y Precisión del Copiloto**:
  * Ajuste de timings en las alertas de cima (500m y 100m) para garantizar un aviso milimétrico en tiempo real sin retrasos.
  * Corrección en las alertas de posición frente al rival virtual (Ghost) al liderar o ser rebasado.
  * Localización completa de todas las nuevas locuciones en los 6 idiomas (Español, Inglés, Alemán, Francés, Italiano y Portugués).

---

## VERSION 2.2: COPILOTO DE VOZ ALTIMETRICO PROFESIONAL (AUDIO BLUETOOTH)

> [!NOTE]
> **Requisito de audio en Karoo 2 y Karoo 3**: El altavoz/zumbador interno integrado de los dispositivos Hammerhead Karoo está diseñado exclusivamente por hardware para pitidos de sistema (beeps de radar y navegación). Para escuchar las locuciones de voz humana sintetizada del Copiloto (Text-to-Speech), es **imprescindible conectar un dispositivo de audio Bluetooth** (auriculares convencionales, auriculares de conducción ósea tipo Shokz o un mini altavoz Bluetooth en el manillar). Al conectar el dispositivo Bluetooth, el sistema Karoo activará automáticamente el control de volumen multimedia.

En la version 2.2, AltGraph incorpora un completo sistema de **avisos audibles por voz (Voice Copilot)** gestionado en segundo plano a través de Bluetooth y disponible en el apartado **ELITE**:

* **Avisos de Puertos y Cimas**:
  * Anuncio al aproximarse al inicio de un puerto con su nombre, kilometros de subida, pendiente media y categoria oficial.
  * Progresion de puerto: locucion cada kilometro superado indicando la pendiente actual.
  * Avisos de cima por partida doble: advertencia a 500 metros y recordatorio final a 100 metros de coronar.
* **Alerta de Endurecimiento de Pendiente (Slope Ahead)**:
  * Analiza la ruta y avisa con antelacion cuando los proximos metros o kilometros superan el umbral medio de pendiente configurado por el ciclista (ajustable en 6%, 7%, 8%, 9%, 10% o 12%). Ejemplo: *"El puerto se endurece: proximos 500 metros al 10.4 por ciento de media."*
* **Deteccion de Descansillos y Alivio de Pendiente**:
  * Notifica cuando una rampa empinada da un respiro con un tramo suave para permitir recuperacion.
* **Muros y Rampas Extremas**:
  * Advertencia anticipada ante pendientes del 15% o superiores para preparar el desarrollo y anticipar la cadencia.
* **Curvas de Herradura (Apex Cues)**:
  * Aviso al aproximarse a curvas cerradas en subida con fuerte cambio de rasante o peralte critico.
* **Hitos de Desnivel Positivo Acumulado**:
  * Notificacion por voz al cruzar hitos acumulados de ganancia vertical con lectura de la altitud actual.
* **Resumen Periodico de Marcha**:
  * Locucion periodica configurable (cada 3, 5, 10, 15 o 20 km) con resumen de distancia recorrida, velocidad media de la sesion y desnivel acumulado.
* **Alerta de Cadencia Baja en Subida**:
  * Aviso preventivo cuando la cadencia cae por debajo de 60 pedaladas por minuto en tramos con pendiente superior al 8% para evitar atrancamientos y sobrecargas articulares.
* **Alerta de Bateria Anaerobica W'bal**:
  * Aviso urgente cuando el tanque anaerobico cae por debajo del 20% para regular el esfuerzo.
* **Radio-Tour KGhost (Gap y Sorpasso)**:
  * Lectura periodica configurable de la distancia y diferencia temporal frente al ciclista virtual (Ghost), con frecuencia personalizable cada 500m, 1 km, 2 km o 5 km.
  * Alertas instantaneas de cambio de lider: avisa de inmediato cuando adelantas al Ghost o cuando el Ghost te sobrepasa.
* **Puntos de Agua y Fuentes (POIs)**:
  * Notificacion por voz al estar a menos de 150 metros de un punto de recarga de agua registrado en el track.
* **Calidad de Sonido y Gestion Inteligente de Audio**:
  * Tono previo de atencion (Pre-Chime): emite un pulso acustico antes de hablar que despierta los auriculares Bluetooth y evita perdidas de inicio de frase.
  * Cadencia vocal optimizada (0.95x) para una comprension limpia incluso con fuerte viento.
  * Motor TextToSpeech nativo con atenuacion de musica (audio focus ducking) y filtro anti-spam dinamicamente priorizado.

---

## VERSION 2.0: LAS 3 NOVEDADES REVOLUCIONARIAS

### 1. Thermal Slope Shading & Dynamic Apex (Nuevo Estilo Altimétrico 3D)
* **Sombreado Topográfico Dinámico (Faux-3D Hillshade)**: El perfil ya no es un dibujo plano. Se simula una fuente de luz cenital oblicua sobre las aristas del puerto, generando sombras y relieve real esculpido con producto escalar según las normales de pendiente.
* **Marcadores de Apex en Herraduras**: Detección geométrica de las curvas más cerradas y paellas críticas, clavando marcadores flotantes con la pendiente local y la distancia de salida.

### 2. Target Cadence & Virtual Gear Wall (Telemetría Mecánica Predictiva)
* **Muro de Desarrollo (Gear Wall)**: Fractura visual de la montaña con trama estriada carmesí de advertencia (`⚠️ GEAR WALL`) en rampas extremas (≥16%) donde la relación desarrollo/velocidad hace inviable sostener una cadencia óptima sentado.
* **Desarrollo Recomendado Proyectado**: Algoritmo en tiempo real que predice el desarrollo plato/corona aconsejado (`⚙️ 34x32`, `34x34`, etc.) en la base del gráfico para mantener tu cadencia objetivo sin atrancarte.

### 3. Grand Tour W'bal Burn Rate & Failure Point (Gestión Metabólica Pro)
* **Línea de Fuego Dinámica W'bal**: Monitoreo de tu tanque anaeróbico ($W'$) según tu FTP y $W'_{max}$, con recarga bajo umbral y consumo por encima de potencia crítica.
* **Punto de Quiebre Proyectado (Estimated Failure Point)**: Marca en el propio perfil de la subida los metros o kilómetros exactos donde se agotará tu reserva si mantienes el ritmo actual (`⚡ Failure Point`).

---

## VERSIÓN 1.1.0 ELITE: PUERTOS DE MONTAÑA DEFINIDOS POR USUARIO (POIs)

La novedad más esperada para el cicloturismo y competición de élite: **definir con exactitud milimétrica qué subidas son realmente puertos de montaña y evitar que los algoritmos automáticos rompan o dividan un puerto en dos por tener llanos o descansillos intermedios**.

### ¿Cómo funciona?
1. **Detección por POIs en tu ruta (Komoot, Strava, RideWithGPS o Karoo Dashboard)**:
 - Marca un punto de inicio: `INICIO: NombreDelPuerto` (ej: `INICIO: Puerto de Navacerrada`).
 - Marca el punto de coronación: `CIMA: NombreDelPuerto` (ej: `CIMA: Puerto de Navacerrada`).
 - *O Cima única*: Si solo marcas `CIMA: Morcuera` o `PUERTO: Tourmalet`, el algoritmo de AltGraph retrocede de forma inteligente por el relieve hasta encontrar el pie de puerto natural.
2. **Categorización Oficial y Forzada**:
 - **Automática según Vuelta a España / APM**: AltGraph calcula la distancia total, desnivel acumulado, pendiente media y le asigna su categoría oficial (4ª, 3ª, 2ª, 1ª o Especial/HC).
 - **Categoría Manual Forzada**: Si añades la categoría entre corchetes (ej: `CIMA: Morcuera [1C]`, `[2C]`, `[ESP]` o `[HC]`), el sistema la respeta directamente.
3. **Prevalencia Total**:
 - Tus puertos de usuario **prevalecen sobre cualquier puerto detectado automáticamente** por el ciclocomputador, fusionando descansillos y mostrando el nombre real en el **Visor de Puertos**, en el **Perfil TV 2D** y en la **Barra de Ruta**.
4. **Persistencia por Ruta y Catálogo Global GPS (Estilo Dashboard)**:
 - **A nivel de Ruta**: El puerto queda guardado para la ruta activa. Aunque vuelvas a cargarla en otra sesión sin los POIs originales, AltGraph recuerda y reactiva tus puertos personalizados de inmediato.
 - **A nivel Global (GPS)**: Cada puerto se almacena con sus coordenadas geográficas exactas de inicio y cima en una biblioteca global del dispositivo. ¡Cualquier otra ruta que pase por ese mismo inicio y cima reconocerá y activará automáticamente el puerto!
5. **Iconos de Ciclistas Rediseñados**:
 - Nuevos iconos vectoriales de ciclista en posición aerodinámica de contrarreloj / triatlón (postura acoplada, casco aero de gota y bicicleta de competición), ampliados para máxima legibilidad en la barra de avisos.

## NUEVA INTEGRACIÓN: WIDGET KGHOST EN RADAR ALTIMÉTRICO (v1.0.85 ELITE)

En las Funciones Radar Elite ahora puedes activar el **Gap de [KGhost](https://github.com/lockevod/KGhost)**, permitiéndote visualizar en tiempo real en la barra de avisos del Radar Altimétrico la comparativa frente al ciclista virtual (Ghost):
- **Visualización Dual Profesional**: Ciclista real en rojo burdeos y ciclista Ghost en gris claro con sombreado sutil, conectados mediante una flecha dinámica que apunta hacia el líder de la carrera.
- **Posicionamiento Táctico en Tiempo Real**: Si vas por delante, tu ciclista aparecerá a la cabeza (a la derecha en modo horizontal o arriba en vertical). Si el Ghost va liderando, él tomará la delantera visual.
- **Métricas de Rendimiento**: Diferencia precisa en tiempo y distancia en vivo (ej. `+4:46 / +3.7 km`).
- **Alternancia Inteligente**: Cicla suavemente cada 4 segundos entre el widget del Ghost y los avisos tácticos de puertos y muros para no perder información crítica.
- **Agradecimiento y Colaboración Especial**: Esta funcionalidad es posible gracias a la estrecha colaboración entre **AltGraph** y la aplicación [**KGhost**](https://github.com/lockevod/KGhost) desarrollada para Hammerhead Karoo. Para disfrutar de esta característica se requiere tener instalada la app [**KGhost**](https://github.com/lockevod/KGhost), a cuyos desarrolladores les agradecemos enormemente su trabajo y cooperación para llevar el rendimiento ciclista al siguiente nivel.

<p align="center">
 <img src="art/screenshot_kghost_settings.png" width="230" alt="Ajuste Gap KGhost en Radar Elite" />
 <img src="art/screenshot_kghost_radar.png" width="230" alt="KGhost Widget en Radar Altimétrico" />
</p>

## VERSIÓN 1.0.80: DIFUMINADO DE RUTA EN MAPA BASE E ICONOS OPTIMIZADOS

- **Difuminado de pendientes en Mapa Base**: Al igual que en la vista de radar clásico, se añade la opción de difuminar y suavizar las transiciones de color a lo largo de la traza de la ruta coloreada en el mapa base.
- **Iconos oficiales estandarizados**: Corrección del icono de la app y mipmaps con formato estándar cuadrado y resolución nítida para la sección Acerca de y la Karoo Extension Store.
- **Disponible en todos los idiomas**: Interfaz traducida en Español, Inglés, Francés, Italiano, Alemán y Portugués.

## VERSIÓN 1.0.78: PERFIL TV 2D (ELITE)

- **Perfil TV 2D (Novedad ELITE)**: Se ha añadido un nuevo campo de datos que replica los gráficos altimétricos estilo retransmisión ciclista (Giro/Tour). Dibuja la silueta de toda la etapa y rellena dinámicamente con un degradado en tu color neón favorito (Verde Clásicas, Blanco, Azul, Amarillo Tour, Rojo La Vuelta o Rosa Giro de Italia) la zona pedaleada, mostrando la posición exacta en tiempo real.
- **Detección y Lista de Puertos**: Sombra y traza los puertos en el perfil y en el minimapa en tono gris claro contrastado, con una cabecera centrada y listado detallado de categorías, distancias y pendientes.
- **Rotación Apaisada**: Incluye un ajuste exclusivo en el menú Elite para girar el gráfico 90º, ideal para colocar el campo de datos en vertical pero disfrutar del gráfico en su máxima anchura visual.
<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/rutapuritoTV.png" width="500" alt="TV Profile Blanco" />
</p>
<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltv.png" width="250" alt="TV Profile Amarillo" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltv1.png" width="250" alt="TV Profile Rosa" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltvve.png" width="250" alt="TV Profile Rojo" />
</p>

## VERSIÓN 1.0.44: PACING DINÁMICO Y DIFUMINADO

- **Power Guide / Pacing (Novedad ELITE)**: Se ha añadido un nuevo sistema inteligente al Radar Altimétrico. Basándose en tu FTP, Altgraph calculará en tiempo real los vatios ideales para cada tramo del puerto y te mostrará alertas de estrategia en la pantalla (Ej. ' OBJETIVO: 240W' o ' APRIETA: 300W'). ¡Tu propio director deportivo en el manillar!
- **Difuminado de pendientes (Novedad ELITE)**: Opción para suavizar las transiciones visuales entre bloques de distintas pendientes en el Radar Altimétrico (Vista Estándar). En lugar de cortes bruscos, los colores se funden elegantemente creando un degradado suave a lo largo del terreno.

<p align="center"><img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_smooth_gradients_v2.png" width="400" alt="Smooth Gradients" /></p>

## VERSIÓN 1.0.43: TEXTURAS DE TERRENO (GRAVEL/MTB)
**Texturizado por Superficie (Novedad ELITE)**: Se ha añadido un nuevo interruptor en el Panel de Control Elite para activar texturas en la cinta 3D. Ahora, si activas esta opción, el motor de renderizado intercalará de forma dinámica patrones visuales de Grava (puntos oscuros) y Trail (líneas de sendero cruzadas) sobre los colores habituales del desnivel.

* Nota: Actualmente funciona en modo de pre-visualización (Mock) para mostrar el nuevo motor gráfico. La textura coincidirá de forma exacta con el terreno real en cuanto Hammerhead libere los datos de "Superficie" en su SDK para desarrolladores.*

## ACTUALIZACIÓN MASIVA (v1.0.10 - v1.0.40): ESTABILIDAD, RESOLUCIÓN Y PRECISIÓN

Esta serie de actualizaciones se ha centrado en pulir el motor interno de seguimiento de rutas y dar más control al usuario Elite:

- **Resolución de Radar Personalizable (Novedad ELITE)**: Se ha añadido un nuevo menú desplegable para forzar la resolución del Radar Altimétrico a gusto del usuario. En lugar de usar la escala "Auto" adaptativa al zoom, ahora puedes obligar al radar a diseccionar el terreno cada **20m, 50m, 100m, 150m, 300m, 500m o 1km**. Ideal para no perderse ninguna micro-rampa en falsos llanos.
- **Motor de Tracking Blindado (Adiós a los saltos al km0)**: Se ha reescrito por completo el algoritmo de seguimiento GPS sobre el polyline. Se acabaron los molestos reinicios a 0 metros y la suma ilógica de distancias cuando el Karoo recalcula una ruta, recorta el polyline por un puerto (Climb Detect), o cuando recargas manualmente un track a mitad de trayecto. Ahora el anclaje a tu coordenada real es matemático y milimétrico.
- **Corrección Gráfica del Radar (Black gap fix)**: Solucionado un defecto visual en el cálculo dinámico de la anchura de los bloques de pendiente que causaba que el radar no llegara hasta el borde izquierdo de la pantalla dejando un hueco negro.
- **Nuevo Icono y Limpieza Visual**: Rediseño del icono oficial de la extensión de Karoo por un escudo minimalista mucho más integrado con la interfaz del sistema.
- **Traducciones Nativas Perfectas**: Revisión de la codificación UTF-8 y despliegue del 100% de los nuevos textos en Español, Inglés, Francés, Alemán, Italiano y Portugués.
- **OTA Updates (Auto-Actualizador)**: Mejoras internas en el sistema de auto-actualización del Karoo y corrección de firmas duplicadas que impedían instalar algunas versiones previas.

## VERSIÓN 1.0.9: HISTOGRAMA DE ZONAS ELITE

- **NUEVA FUNCIÓN ELITE (v1.0.9) - Zonas de Dureza (Histograma %)**: ¡Nuevo campo de datos visual! Analiza tu ruta en tiempo real viendo exactamente qué porcentaje de distancia y tiempo (absoluto) has pasado en cada una de las 8 franjas de pendiente (desde Bajada hasta Extrema >17%). Incluye colores 100% integrados con el Radar Altimétrico, tamaño dinámico de texto y se activa automáticamente con tu clave de Suscripción Elite.

<p align="center"><img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_gradient_zones.png" width="300" alt="Gradient Zones" /></p>

## VERSIÓN 1.0.6: CORRECCIÓN DE INSTALACIÓN Y MEJORAS 3D

- **Rendimiento 3D y fluidez**: Solucionado un problema severo de agotamiento de memoria y bloqueos en el dispositivo (*Garbage Collection thrashing*). Los modelos de altimetría tridimensional y picos topográficos han sido optimizados, lo que resulta en un rendimiento gráfico extremadamente fluido y un menor consumo de batería.
- **Fallo de firmas y Auto-actualización**: Corregido el error de instalación (`INSTALL_PARSE_FAILED_NO_CERTIFICATES`) provocado por la ausencia de certificados en el APK. Ahora las descargas manuales y las auto-actualizaciones directas desde el Karoo se instalan sin problemas.


## VERSIÓN 1.0.5: ESCALA DINÁMICA Y AVISOS OPCIONALES

- **NUEVA FUNCIÓN ELITE - Avisos Dinámicos Opcionales**: Ahora puedes activar o desactivar los avisos dinámicos de ("Muro", "Próximo Puerto", "Metros para Coronar") desde la pestaña ELITE en la configuración de la app. Al desactivarlos, el radar altimétrico 3D se expandirá automáticamente para ocupar todo el espacio disponible, ¡ofreciendo un área de visión mucho mayor!
- **Ajuste de Escala Dinámica en Campos Múltiples**: Hemos reprogramado la lógica visual de la escala kilométrica inferior. Los textos (0m, 50m, 1km...) ahora calculan el espacio de forma inteligente. Esto arregla un problema visual donde los números se cortaban al usar el radar en pantallas con múltiples campos de datos divididos.
- **Calibración Genuina de GPS**: El progreso del radar de Altimetría ahora está matemáticamente anclado al avance real del GPS de tu Karoo (y no únicamente a la línea de ruta teórica), solucionando problemas de desfase en rutas muy largas.
- **Lógica de renderizado**: Solucionado un solapamiento gráfico que ocurría al ocultar la barra de avisos dinámicos en vistas apaisadas.

> [!NOTE]
> **Ruta de Mapa Coloreada por Gradiente (Match Perfecto)**: La línea de ruta dibujada sobre el mapa topográfico ahora se pinta de colores en tiempo real indicando la dureza de la pendiente. Usa exactamente la misma escala matemática rigurosa que el Radar Altimétrico, permitiendo que ambos coincidan milimétricamente. Además, hemos diseñado el trazado para sobreponerse perfectamente a la línea nativa del Karoo.

| Ruta Completa Coloreada | Detalle de Tramos Duros | Vista de Puerto Individual |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors.png" width="220" alt="Ruta 1" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors_2.png" width="220" alt="Ruta 2" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors_3.png" width="220" alt="Puerto" /> |


## VERSIÓN 1.0.4: PRECISIÓN GPS MILIMÉTRICA

- **Corrección Crítica de Sincronización GPS (Corner Cutting Fix)**: Se ha reescrito por completo el motor matemático de cálculo de distancias para incorporar un *Calibrador Escalar Dinámico*. A partir de ahora, las distancias matemáticas simplificadas de la ruta se estiran y adaptan milimétricamente a las distancias reales reportadas por la telemetría del Karoo sobre el asfalto. Tu avance en el radar y el perfil coinciden a la perfección con la realidad, mostrando los porcentajes verdaderos justo bajo tu rueda desde el kilómetro cero hasta el final de la ruta.
- **Reparación del Desfase de Puntero (X-Axis)**: Solucionados todos los problemas de compresión del eje X que causaban que la pantalla te advirtiera de muros o descansos con retraso.
- **Actualización del Motor de Renderizado**: Optimización de la generación de las Curvas de Herradura dinámicas en tiempo real.

## VERSIÓN 1.0.3: CORRECCIÓN DE DISTANCIA Y RUTA

- **Corrección del Radar Altimétrico:** Se ha solucionado un error crítico que provocaba que el radar y el marcador de progreso del ciclista volvieran erróneamente al kilómetro 0 (km 0) al iniciar un puerto o tras recorrer varios kilómetros.
- **Progreso de ruta continuo:** Ahora la aplicación compensa correctamente los recortes internos de la ruta (polyline) que hace el GPS Karoo. La distancia recorrida, la barra inferior y los avisos mantendrán su progreso global continuo a lo largo de todo tu recorrido.

## VERSIÓN 1.0.2: CORRECCIONES CRÍTICAS

- **Corrección de Bug en Rutas Circulares/Ida y Vuelta**: Solucionado un problema donde el GPS se anclaba erróneamente al final de la ruta al inicio de la misma, haciendo que la gráfica avanzara en retroceso ("snap-to-end bug").
- **Mejora en la Interfaz (Radar)**: El indicador de pendiente máxima ahora muestra una flecha de color (Roja para ascenso, Azul Oscuro para descenso) sobre el porcentaje de desnivel, mejorando su visibilidad y estilo.

## NOVEDADES VERSIÓN 1.0.0: RADAR ALTIMÉTRICO Y EXPERIENCIA PRO

¡Hemos alcanzado la versión **1.0.0**! Esta actualización trae un rediseño completo de la experiencia, haciendo que el control y la visualización sean más precisos y profesionales que nunca.

### Radar Altimétrico (Nuevo Modo de Vista 3D)
El nuevo modo **Radar Altimétrico** se superpone a tu mapa de Karoo permitiendo ver tanto la navegación pura como el relieve de lo que tienes por delante, todo integrado de manera exquisita en la misma pantalla.
<p align="center">
 <img src="art/screenshot_radar_altimetrico.png" width="400" />
</p>

### Nuevas Funcionalidades y Mejoras:
- **Barra de Zonas de Entrenamiento**: Integración completa de la barra inferior de colores (7 zonas) basada en tus datos de potenciómetro o frecuencia cardíaca en el modo Radar Altimétrico.
- **Control Fino de Zoom (+ / -)**: Sustitución de la antigua lupa por botones dedicados de **[+]** y **[-]**. Ahora puedes bajar la escala **hasta bloques de 50 metros** saltándote el algoritmo de "Zoom Inteligente" si deseas control manual absoluto.
- **Desplazamiento Horizontal (< / >)**: Nuevos botones interactivos en la vista del perfil que permiten arrastrar (panear) la gráfica libremente a izquierda y derecha sin alterar la escala. ¡Anticípate a la subida!
- **Modo Apaisado (Landscape) Nativo**: Soporte total para Karoo montado en horizontal. Ahora los botones táctiles y el perfil se re-orientan perfectamente de acuerdo a tu campo visual, situando los controles táctiles de forma ergonómica en los bordes de la pantalla.
- **Icono del Ciclista en Tiempo Real**: La bola (posición actual del ciclista) ahora avanza fluidamente a través del perfil gráfico y de los colores de desnivel, dándote un feedback inmediato de dónde estás en la ruta.
- **Brújula Dinámica**: Ocultación inteligente de la brújula en las vistas que no son de Mapa Isométrico Global, limpiando la interfaz para mostrar solo lo relevante.

## Capturas en Pantalla Real de Karoo 3

| Pestaña Estilo | Menú de Selección | Dashboard Completo |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_settings_estilo.png" width="220" alt="Panel Estilo" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_data_selection.png" width="220" alt="Menú Selección" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_dashboard_completo.png" width="220" alt="Dashboard Completo" /> |

| Altimetría 3D (200m) | Altimetría 3D (1km) | Altimetría 3D (10km) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile.png" width="220" alt="Altimetría 3D 200m" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_1km.png" width="220" alt="Altimetría 3D 1km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_10km.png" width="220" alt="Altimetría 3D 10km" /> |

- **Ajustes Independientes (v0.7.0)**: Ahora puedes configurar de forma separada el estilo 3D (Clásico, Isométrico, etc.) para la Gráfica Global y para el Visor de Puertos desde los ajustes.
- **Rotación de Pantalla (v0.7.0)**: Ajusta el modo apaisado (Girar 90°) de manera separada para la gráfica global y el visor de puertos.

| Altimetría 3D (20km) | Altimetría 3D (200km) | Visor de Puertos - 3ª Cat |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_20km.png" width="220" alt="Altimetría 3D 20km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_200km.png" width="220" alt="Altimetría 3D 200km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer.png" width="220" alt="Visor de Puertos 3ª Cat" /> |

| Visor de Puertos - Especial C.E. | Visor de Puertos (Isométrico) | GPS Isométrico (Global) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer_especial.png" width="220" alt="Visor de Puertos Especial CE" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer_iso.png" width="220" alt="Visor de Puertos Isométrico" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_gps.png" width="220" alt="GPS Isométrico Global" /> |

---
## Portal Web Oficial y Soporte Multilingüe (6 Idiomas)
Visita el **[Portal Web Oficial de ALTGRAPH (davoe75.github.io/ALTGRAPH)](https://davoe75.github.io/ALTGRAPH/)** para la documentación interactiva en español, inglés, francés, italiano, alemán y portugués.

## ALTGRAPH ELITE (v0.7.0)
- **Strava Live Segments 3D (Beta):** Simulación en vivo (KOM Ghost) en puertos de alta dureza.
- **Wind & Weather Overlay:** Integración nativa (Open-Meteo) para representar dirección del viento en vivo mediante vectores 3D (Headwind/Tailwind).
## Novedades
- **NUEVA FUNCIÓN ELITE (v1.0.9) - Zonas de Dureza (Histograma %)**: ¡Nuevo campo de datos visual! Analiza tu ruta en tiempo real viendo exactamente qué porcentaje de distancia y tiempo (absoluto) has pasado en cada una de las 8 franjas de pendiente (desde Bajada hasta Extrema >17%). Incluye colores 100% integrados con el Radar Altimétrico, tamaño dinámico de texto y se activa automáticamente con tu clave de Suscripción Elite.
 y Funciones Destacadas (v0.7.0 ELITE)
### Visor de Puertos de Montaña (NUEVO en v0.4.5+)
La funcionalidad más demandada por la comunidad ciclista. Un **campo de datos a pantalla completa** dedicado exclusivamente a la visualización integral de los puertos de montaña detectados automáticamente en tu ruta cargada:
- **Navegación por puertos**: Flechas `<` y `>` para explorar todos los puertos de la ruta antes de salir o durante la marcha.
- **Información de cada puerto**: Longitud exacta, desnivel acumulado, kilómetros restantes hasta el inicio y categoría oficial.
- **Categorización estilo La Vuelta a España**: Motor APM propio que calcula y asigna categoría **3ª, 2ª, 1ª Cat o Especial C.E.** con los mismos criterios que los grandes corredores de ciclismo profesional.
- **Perfil altimétrico 3D del puerto**: Visualización completa del perfil de cada puerto con el estilo gráfico 3D de ALTGRAPH.
- **Cotas topográficas de los tres picos más altos**: Detecta automáticamente los 3 puntos más elevados del recorrido y los marca con un triángulo y cota en metros.
- **Líneas verticales de kilómetros destacadas**: Las líneas que corresponden a los kilómetros enteros en el eje X se representan más gruesas y oscuras que las divisiones de sub-bloque.
- **Leyenda de escala inferior**: Dos líneas de información debajo de la gráfica indican en todo momento `Cada bloque = Xkm` y `Cada sub-bloque = Xm` para contextualizar la escala visual.
- **Baliza del ciclista inteligente**: La bola luminosa del ciclista solo aparece sobre la gráfica del puerto cuando el ciclista llega físicamente al kilómetro de inicio del puerto. Antes, la pantalla muestra el perfil completo limpio.
- **Botones de zoom `+` y `−`** (posición ajustada para no solaparse con las cotas del eje Y).
- **Texto del eje X más grande**: Etiquetas de distancia kilométrica más legibles.
- **Internacionalización completa**: Todos los textos disponibles en Español, English, Français, Italiano y Deutsch.
### Suite de 6 Modelos de Altimetría Revolucionarios (Conmutables al vuelo)
Permite al ciclista elegir entre 6 formas visuales de interpretar la montaña desde la tarjeta superior de la pestaña ** Estilo** de la extensión:
1. ** Clásica 3D (Por defecto)**: Perfil profesional con bisel 3D sutil y estilizado, degradado monocromático suave del 0 al 15%, cotas de altitud rotadas y cápsulas oscuras de alto contraste con tipografía nítida para porcentajes.
2. ** Horizonte Isométrico (`Horizonte Iso`)**: Perspectiva de cabina (*cockpit 3D*) proyectada en profundidad hacia el horizonte, carril central discontinuo tipo pista de despegue y **haz de luz frontal dinámico** proyectado por la baliza del ciclista que se inclina según la pendiente física de la rampa inminente.
3. ** Oasis y Crisoles Tácticos (`Oasis Tácticos`)**: Detección inteligente de descansillos de recuperación ($\le 3\%$ y $\ge 30\text{m}$) iluminados en azul hielo con insignias dinámicas ` OASIS [distancia]m`, crisoles de fuego para rampas críticas ($\ge 12\%$) con insignias tácticas ` MURO [distancia]m`, y bruma atmosférica de hipoxia a altitudes $\ge 1400\text{m}$.
4. ** Campo de Fuerza y Fatiga (`Campo Fuerza`)**: Relieve con líneas gravitatorias de tensión ancladas con precisión de píxel a la pendiente, onda cinética senoidal en la base (cian en avance con inercia, carmesí rápido cuando la pendiente frena la cadencia) y línea guía de ritmo ascensional (VAM) flotando suavemente sobre el perfil.
5. ** Monolito de Obsidiana y Plasma (`Monolito`)**: Montaña esculpida en cristal de obsidiana facetado oscuro (`#151D2C` a `#04070D`), faceta superior 3D en cristal pulido, núcleo interior de plasma radiante y cresta superior en haz láser blanco con resplandor neón celeste.
6. ** Mapa Isométrico Global (`GPS Real`)**: El motor intercepta los datos de Latitud y Longitud nativos de tu ruta `.fit` o GPX y dibuja la montaña sobre una cuadrícula isométrica real imitando a vista de pájaro el trazado topográfico físico de la carretera (con sus curvas y herraduras exactas).
### Escala de Gradientes Intensa de Alta Visibilidad

| Pendiente | Color | Tonalidad | Sensación / Terreno |
| :--- | :---: | :--- | :--- |
| **≤ -10.0%** | | Azul marino oscuro | Descenso muy pronunciado |
| **-10.0% a -5.0%** | | Azul oscuro | Descenso medio |
| **-5.0% a -2.0%** | | Azul medio | Descenso suave |
| **-2.0% a < 0.0%** | | Azul claro celeste | Falso llano bajada |
| **0.0% a 3.0%** | | Verde bosque intenso | Llano / Falso llano subida |
| **3.0% a 5.0%** | | Amarillo fuerte | Subida moderada |
| **5.0% a 8.0%** | | Naranja intenso | Subida exigente |
| **8.0% a 10.0%** | | Naranja oscuro / teja | Rampa dura |
| **10.0% a 13.0%** | | Rojo intenso | Muro duro |
| **13.0% a 17.0%** | | Granate rojo oscuro | Muro muy duro |
| **> 17.0%** | | Negro azabache | Pendiente extrema (>17%) |
### Ventana Rodante Cuántica de 50m y Avance Físico
* El faro del ciclista asciende físicamente por el contorno superior de la pendiente de 0 a 50m.
* Al completar cada múltiplo de 50 metros, la ventana se desplaza limpiamente 50m a la izquierda sin saltos abruptos de escala.
### Resolución Adaptativa Multiescala
* $\le 500\text{m}$: Sub-bloques de **50m** dentro de bloques de 100m.
* $500\text{m}$ a $5\text{km}$: Bloques de **100m** (bloques mayores de 500m).
* $5\text{km}$ a $20\text{km}$: Bloques de **500m** (bloques mayores de 2km).
* $20\text{km}$ a $50\text{km}$: Bloques de **1km** (bloques mayores de 5km).
* $> 100\text{km}$: Tramos de **10km** (bloques mayores de 20km).
### Arquitectura Zero-Allocation para Karoo 3
* Canvas de renderizado sin asignación de memoria: cero pausas del recolector de basura (GC) en segundo plano.
* Reutilización de búfer `Bitmap` y `Canvas` en tiempo real.
### Encabezado Triple y Telemetría
* Lectura en vivo de **PENDIENTE ACTUAL**, **PENDIENTE MEDIA** del tramo visible y **PENDIENTE MÁXIMA**.
* Detección vectorial de curvas de herradura (tornanti), filtro de hitos POIs (Pueblos, Fuentes, Miradores, Cimas), método topográfico exacto, ritmo VAM objetivo e Índice Grado de Fatiga (GF).

## ALTGRAPH vs Climber Nativo de Karoo
ALTGRAPH no sustituye el Climber nativo, sino que lo complementa ofreciendo una **vista gráfica integral** y personalizable como un campo de datos (`Data Field`) o a pantalla completa. Sus principales diferencias son:
- **Resolución Adaptativa y Renderizado Continuo**: El perfil avanza físicamente en ventanas rodantes de 50m. Las barras no pegan "saltos" estáticos, fluyen hacia ti con la cadencia de tu pedaleo.
- **Modelos de Visualización**: El nativo tiene una vista fija; ALTGRAPH te ofrece 5 modelos revolucionarios (Clásica 3D, Horizonte Isométrico, Oasis Tácticos, Campo de Fuerza y Monolito).
- **Escalas Dinámicas al Toque**: Puedes cambiar instantáneamente el zoom de la ruta (200m, 1km, 10km, 20km, 50km, etc.) simplemente tocando el botón de lupa sin salir de tu entrenamiento.
- **Grado de Fatiga (GF)**: Única herramienta en Karoo que calcula la dureza científica de un puerto basándose en el coeficiente APM (Altimetrías de Puertos de Montaña).
- **Visor de Puertos de Montaña**: Campo dedicado con perfil completo de cada puerto, categorización estilo La Vuelta y leyenda de escala dinámica.

## Características y Funciones en Detalle
### Campos de Datos Exclusivos (Dashboard Táctico)
Además del motor gráfico, ALTGRAPH expone métricas avanzadas como campos individuales para que diseñes tu pantalla perfecta:
- **Estratega de Altimetría**: Muestra un bloque visual inteligente con el resumen de los próximos kilómetros. Divide el horizonte en tramos de color para que sepas de un vistazo rápido si lo que viene es puerto duro (rojo), descanso (verde) o terreno rompepiernas.
- **Visor de Puertos 3D**: Explora de forma independiente cada puerto de montaña detectado en tu ruta. Se renderiza a pantalla completa con navegación táctil, mostrando longitud, desnivel, kilómetros restantes, pendiente media y máxima, y categorización oficial tipo **La Vuelta a España** (3ª, 2ª, 1ª Cat o Especial C.E.) calculada matemáticamente. Incluye perfil 3D completo con cotas topográficas, leyenda de escala y baliza del ciclista inteligente.
- **Grado de Fatiga (GF)**: Motor científico basado en el coeficiente APM que evalúa la dureza real del puerto en vivo, mostrándote un coeficiente numérico de desgaste.
- **Ritmo VAM Objetivo**: Define tu VAM (Velocidad Ascensional Media) ideal en la configuración. Este campo calcula la pendiente exacta bajo tus ruedas y te dicta a qué **velocidad (km/h)** debes rodar en ese instante para cumplir tu objetivo en la cima.
- **Tendencia 3D y Rampa Máxima**: Te avisa de si la pendiente se está endureciendo o suavizando antes de que tus piernas lo noten.
### Navegación y Topografía Avanzada
- **Iconos Topográficos Oficiales**: Identificación de Cimas, Puertos de Montaña (Map-Pin), Pueblos y Fuentes extraídos directamente de la ruta o del relieve.
- **Detección Matemática de Curvas**: El algoritmo detecta giros cerrados (tornanti/herraduras) y te avisa gráficamente.
- **Cálculo Topográfico Puro**: Opcionalmente, puedes calcular las distancias en base a proyección horizontal para un rigor absoluto en puertos extremos de alta montaña.
- **Temas Oscuros y de Alto Contraste**: Interfaz diseñada para una legibilidad instantánea bajo el sol directo o con gafas fotocromáticas.

## Instalación en Karoo 2 y Karoo 3
Al estar basada en el SDK oficial `karoo-ext`, la instalación **no requiere root** ni modificaciones peligrosas del sistema operativo. Es 100% segura.
**Vía Sideloading (Recomendado para Karoo 3)**
1. Descarga el archivo `.apk` de la última versión desde la sección [Releases](https://github.com/DAVOE75/ALTGRAPH/releases).
2. Envíalo a tu Karoo usando la app oficial **Hammerhead Companion** en tu smartphone.
3. Una vez instalada, la extensión ALTGRAPH buscará actualizaciones futuras de manera automática leyendo el `manifest.json`.
**Vía ADB (Avanzado)**
1. Habilita las Opciones de Desarrollador y la depuración USB en tu dispositivo Karoo.
2. Conecta el dispositivo al PC y ejecuta: `adb install -r altgraph.apk`

## Configuración Inicial
Para dar vida a ALTGRAPH en tu pantalla de entrenamiento:
1. En tu Karoo, ve a **Profiles** (Perfiles de usuario) y edita tu perfil habitual (ej: Carretera o MTB).
2. Edita una de las páginas de datos y selecciona la disposición (layout) que prefieras (soporta desde el bloque gráfico central hasta pantalla completa 100%).
3. Toca la celda para elegir el campo, baja a la sección de extensiones y elige **ALTGRAPH**.
4. ¡Opcional!: Abre la app compañera de ALTGRAPH desde el cajón principal de apps (App Launcher) para ajustar tus preferencias, como el modelo 3D por defecto o tu VAM objetivo.

## Arquitectura y Cómo Funciona
- **Integración Nativa Total**: Extrae la ruta, el track y el progreso en vivo desde el `OnNavigationState` de la API oficial `karoo-ext`. Utiliza los mismos datos en crudo que el sistema de escalada de Hammerhead.
- **Procesamiento de Telemetría**: El progreso del ciclista se triangula cruzando el flujo `DISTANCE_TO_DESTINATION` con la polilínea de elevación original, filtrando errores del GPS.
- **Renderizado Zero-Allocation**: Todo el motor gráfico 3D ha sido programado sobre un Canvas puro en Android. No se generan objetos "basura" en bucle (Zero GC pauses), lo que garantiza 0 tirones (lags) visuales y un impacto mínimo en la batería.

## Limitaciones Conocidas
- Si te sales de la ruta cargada (Off-Route), el gráfico dejará de avanzar hasta que el sistema de navegación recalcule o vuelvas a la trazada oficial.
- Si Karoo no proporciona la polilínea de elevación para una ruta importada de terceros, ALTGRAPH se basará en medias para trazar el perfil, disminuyendo la fidelidad hiperrealista.

#### Roadmap y Próximos Avances (Free-Ride Mode)

El próximo gran hito en el desarrollo de ALTGRAPH es la **Generación Altimétrica en Tiempo Real (Modo Free-Ride)**.
Actualmente la extensión requiere cargar una ruta (GPX) para obtener los perfiles. Tan pronto como Hammerhead libere y habilite el acceso a los datos de elevación inminente en su SDK para desarrolladores externos, **ALTGRAPH generará la gráfica 3D y todas sus métricas tácticas sobre la marcha**, sin necesidad de llevar un track cargado. Podrás salir a explorar libremente y la montaña se dibujará frente a ti en tiempo real.

## Compilación para Desarrolladores
El proyecto utiliza Gradle y Kotlin. Requiere JDK 17 y Android SDK (Plataforma 34).
```bash
./gradlew assembleDebug # Compila el APK de prueba
./gradlew testDebugUnitTest # Ejecuta los test matemáticos
```

## Créditos y Agradecimientos
- Construido sobre el SDK oficial **[karoo-ext](https://github.com/hammerheadnav/karoo-ext)** de Hammerhead (Licencia Apache 2.0).
- Inspirado por la comunidad open-source de modding para Karoo (como la mítica extensión *Ki2* o *Climber+*).
- Desarrollado por **David García Pascual**.

#### Fuentes

Saira y Oswald se incluyen bajo la [SIL Open Font License 1.1](app/src/main/assets/fonts/OFL-Saira-Oswald.txt) (Copyright 2020 The Saira Project Authors, Copyright 2016 The Oswald Project Authors). Se usan sin modificar, como archivos de fuente incluidos; el texto de la licencia se distribuye con la app.

#### Licencia y Descargo de Responsabilidad

Copyright © 2026 David García Pascual. **Todos los derechos reservados.** El código y los recursos de ALTGRAPH son obra original del autor y se publican solo para consulta. No se permite copiarlos, modificarlos, redistribuirlos ni reutilizarlos en otros proyectos sin permiso previo por escrito. Consulta el archivo [LICENSE](LICENSE). Las funciones ELITE están actualmente gratuitas y serán de pago por suscripción en el futuro.
*Descargo de responsabilidad: Esta extensión no está afiliada, respaldada, patrocinada ni soportada por Hammerhead o SRAM. Úsala bajo tu propio riesgo y, por favor, mantén siempre los ojos en la carretera y las manos en el manillar.*

---

## Apoya el proyecto

Si esta extensión te ha resultado útil y quieres apoyar su continuo desarrollo:

<div align="center">
 <a href="https://buymeacoffee.com/hesiox" target="_blank">
 <img src="https://img.shields.io/badge/_Invítame_a_un_café-FFDD00?style=for-the-badge&logo=buymeacoffee&logoColor=black" alt="Invítame a un café" />
 </a>
</div>
