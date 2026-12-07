<<<<<<< HEAD
# 🪨 4.16 Proyecto integrador UT1–UT4: EmpujaPiedras
=======
# Proyecto integrador UT4: EmpujaPiedras
>>>>>>> df9cab88dd81adcce64d2c577ff61db43fa81954

Construye un juego en el que un personaje empuja piedras hasta colocarlas en sus destinos. Implementa el modelo y la versión de consola para que también funcionen con la interfaz JavaFX proporcionada.

## 🚀 Punto de partida

Nombre del proyecto del ejercicio: `EmpujaPiedras`.

Se entregan completas las siguientes clases. Debes utilizarlas tal como están:

| Clase proporcionada | Paquete | Función |
| --- | --- | --- |
| `AplicacionJavaFX` | `edu.masanz.da.ut4.vista.javafx` | Crea la ventana, recibe las acciones y actualiza la presentación. |
| `VistaTablero` | `edu.masanz.da.ut4.vista.javafx` | Dibuja las casillas a partir de la información de un `Nivel`. |
| `MainJavaFX` | `edu.masanz.da.ut4.app` | Inicia la aplicación gráfica. |
| `Const` | `edu.masanz.da.ut4.conf` | Contiene los símbolos y el texto de los escenarios. |

El resto de las clases se entrega vacío o con sus métodos sin implementar: `GUI`, `Personaje`, `Nivel`, `Util` y `MainConsola`. Debes completar también sus constructores, accesores y métodos de salida. Respeta los paquetes, los nombres, las firmas y los tipos que necesitan las clases proporcionadas.

La base incluye las firmas y compila con JDK 25. Los métodos con retorno contienen únicamente `0`, `false` o `null`, según corresponda; los constructores y métodos `void` están vacíos. Debes declarar los atributos necesarios y completar la lógica para que el juego funcione.

## 📜 Reglas del juego

- El tablero tiene filas y columnas. Las coordenadas empiezan en cero y se expresan siempre como `(fila, columna)`.
- `W` mueve arriba, `A` a la izquierda, `S` abajo y `D` a la derecha. Cada acción intenta avanzar una casilla.
- El personaje puede desplazarse a una casilla libre. Su posición debe quedar actualizada tanto en el tablero como en el objeto `Personaje`.
- Si la casilla siguiente contiene una piedra sin colocar, solo puede empujarla cuando la casilla situada justo después, en la misma dirección, está libre o contiene un destino.
- Al empujar, el personaje ocupa la antigua posición de la piedra. Si esta llega a suelo libre, sigue siendo una piedra sin colocar; si llega a un destino, pasa a ser una piedra colocada.
- No se puede salir del tablero, empujar dos piedras juntas ni empujar una piedra fuera de los límites.
- En esta versión, una piedra colocada queda fija: no vuelve a empujarse. El personaje tampoco entra directamente en un destino vacío ni en una casilla con una piedra colocada.
- Una acción rechazada no cambia el tablero ni la posición del personaje.
- El nivel está terminado cuando ya no quedan piedras sin colocar. A partir de ese momento se rechazan los movimientos.
- Reiniciar recupera el texto inicial del nivel y reconstruye el personaje en su posición inicial.

Los símbolos están definidos en `Const`. Su significado es:

| Símbolo | Constante | Significado |
| --- | --- | --- |
| `.` | `Const.LIBRE` | Casilla libre. |
| `J` | `Const.JUGADOR` | Personaje. |
| `P` | `Const.PIEDRA` | Piedra sin colocar. |
| `D` | `Const.DESTINO` | Destino vacío, que puede recibir una piedra. |
| `*` | `Const.COLOCADA` | Piedra colocada en un destino. |
| `+` | `Const.SUPERPUESTO` | Constante disponible, sin intervención en las reglas de movimiento de esta versión. |

## 🏗️ Organización y responsabilidades

El paquete base es `edu.masanz.da.ut4`. Debes implementar estas cinco clases:

| Paquete | Clase | Responsabilidad |
| --- | --- | --- |
| `vista.consola` | `GUI` | Lectura de acciones y salida de texto. |
| `modelo` | `Personaje` | Fila y columna del personaje. |
| `modelo` | `Nivel` | Tablero, personaje, consultas, movimientos, reinicio y cambio de escenario. |
| `utilidades` | `Util` | Creación de un nivel a partir de `Const.NIVELES` y consulta de la cantidad de escenarios. |
| `app` | `MainConsola` | Inicio y desarrollo de la partida de texto. |

El tablero se conserva como un `String` con saltos de línea. Las piedras y los destinos se representan mediante sus símbolos dentro de esa cadena. No es necesario crear clases para cada piedra o destino ni almacenar las casillas en arrays, colecciones o listados enlazados.

Las dos interfaces utilizan el mismo `Nivel`. La vista gráfica consulta sus casillas y solicita movimientos; no debes duplicar las reglas en JavaFX. `Nivel` también dispone de métodos para mostrar el mapa y gestionar acciones de consola mediante `GUI`.

## 💻 GUI: entrada y salida de consola

Todos sus métodos son estáticos. La entrada se comparte mediante un `Scanner`. Implementa:

| Método | Comportamiento |
| --- | --- |
| `void mostrarTitulo()` | Imprime `PROYECTO UT4`. |
| `void mostrarMenu()` | Presenta `W`, `A`, `S` y `D` como direcciones y `0. Salir` al final. |
| `void mostrarCasilla(String simbolo)` | Imprime una casilla entre corchetes, sin salto de línea. Permite aplicar los colores ANSI de la presentación de consola. |
| `void nuevaLinea()` | Termina la línea actual. |
| `void mostrarMensaje(String mensaje)` | Imprime el mensaje recibido en una línea. |
| `String pedirAccion()` | Muestra `Introduce una acción: `, lee una línea y la devuelve en mayúsculas. Una entrada en blanco devuelve `"0"`. |

El menú de consola tiene este contenido:

```text
Opciones disponibles:
  W. Mover arriba
  A. Mover izquierda
  S. Mover abajo
  D. Mover derecha
  0. Salir
```

La consola utiliza este menú de movimiento y salida. Reiniciar y avanzar de nivel son controles de la interfaz gráfica.

## 🧍 Personaje: posición actual

La clase contiene dos atributos privados de tipo `int`: `fila` y `columna`. Implementa el constructor `Personaje(int fila, int columna)` y los métodos `getFila()`, `setFila(int fila)`, `getColumna()` y `setColumna(int columna)`.

El constructor establece las coordenadas recibidas; los accesores permiten consultar y actualizar cada una. El personaje no lee del teclado ni dibuja el tablero. Su posición inicial para el reinicio se obtiene del texto inicial del nivel.

## 🗺️ Nivel: estado y consultas

El estado incluye `titulo`, `numNivel`, `nivelInicial`, `nivelActual` y una referencia a `Personaje`. Tanto el tablero inicial como el actual son cadenas con una fila por línea.

| Constructor o método | Comportamiento |
| --- | --- |
| `Nivel(String titulo, String nivel, int numNivel)` | Guarda el título, el número y el texto recibido como tablero inicial y actual. Localiza al personaje; si no hay ninguna casilla `J`, rechaza la construcción con una `RuntimeException`. |
| `Personaje buscarPersonaje()` | Devuelve un personaje situado en la primera casilla `J` del tablero actual, o `null` si no encuentra ninguna. |
| `String obtenerCasilla(int fila, int columna)` | Devuelve el símbolo de esa posición como un `String` de un carácter. Fuera del tablero devuelve `null`. Los saltos de línea no son casillas. |
| `void modificarCasilla(int fila, int columna, String casilla)` | Sustituye el símbolo de una casilla existente. Fuera del tablero no cambia nada. Los símbolos utilizados tienen un carácter. |
| `boolean contiene(int fila, int columna)` | Indica si ambas coordenadas pertenecen al tablero. |
| `int getFilas()` | Obtiene la cantidad de filas del texto del nivel. En los datos proporcionados, cada fila termina en un salto de línea. |
| `int getColumnas()` | Obtiene la anchura de la primera fila, sin contar su salto de línea. |
| `boolean estaTerminada()` | Devuelve `true` cuando no queda ninguna casilla `P` en el tablero actual. |
| `String getTitulo()`, `int getNumNivel()`, `String getNivelInicial()` | Devuelven el título, el número del escenario y el texto inicial, respectivamente. |

Las coordenadas de casilla siempre son `(fila, columna)`. En los tres escenarios dados, el personaje comienza en la fila 2, columna 1; su posición se obtiene del símbolo `J` y no debe fijarse de antemano.

## 🎮 Nivel: acciones y presentación

| Método | Comportamiento |
| --- | --- |
| `boolean mover(String accion)` | Realiza un desplazamiento o un empuje según las reglas descritas. Devuelve `true` si se realiza y `false` si se rechaza. También rechaza `null`, direcciones distintas de `W`/`A`/`S`/`D` y movimientos con el nivel terminado. Una cadena como `DD` no representa dos movimientos. |
| `void mostrarMapa()` | Muestra una línea en blanco y el tablero completo. Cada casilla se presenta mediante `GUI.mostrarCasilla` y cada fila termina con `GUI.nuevaLinea()`. |
| `void gestionarAccion(String accion)` | Recibe una acción normalizada. Para `W`/`A`/`S`/`D` solicita el movimiento y, si se acepta, comunica las nuevas coordenadas mediante `GUI`. Con `0` no modifica ni imprime nada. Para una acción desconocida muestra un aviso. |
| `void reiniciar()` | Recupera `nivelInicial` como tablero actual y vuelve a localizar al personaje en ese texto. Conserva el título y el número del nivel. |
| `void siguienteNivel()` | Carga el escenario de número siguiente mediante `Util.generarNivel` y sustituye el título, el número, el texto inicial, el tablero actual y el personaje del nivel que se está utilizando. |

No se pide llevar contadores de movimientos o empujes. La representación procede directamente del tablero actual: no se superpone una `J` al dibujar sobre un terreno separado.

## 🛠️ Util y formato de los escenarios

`Const.NIVELES` reúne los tres escenarios. Cada bloque empieza por un título y continúa con las filas del tablero. La línea `---` separa dos escenarios y no se coloca después del último. Las filas utilizan puntos para las casillas libres y terminan en `\n`.

Implementa estos métodos estáticos de `Util`:

- `Nivel generarNivel(int n)`: obtiene el título y el tablero del escenario solicitado y crea un `Nivel` con el número recibido. La numeración interna empieza en cero.
- `int getTotalNiveles()`: obtiene la cantidad de escenarios definidos en `Const.NIVELES`. La constante proporcionada contiene tres escenarios.

Trabaja con el formato de la constante entregada y las operaciones de `String`. No es necesario construir un listado de objetos `Nivel` para seleccionar un escenario.

| Número interno | Título | Filas × columnas | Piedras / destinos |
| --- | --- | --- | --- |
| `0` | Primer empuje | `5 × 6` | `1 / 1` |
| `1` | Dos entregas | `6 × 7` | `2 / 2` |
| `2` | Tres caminos | `7 × 8` | `3 / 3` |

Estos son los datos del primer escenario, ya incluidos en `Const`:

```text
Primer empuje
......
......
.JP.D.
......
......
```

El título no forma parte del tablero que se entrega al constructor de `Nivel`. Al reiniciar debe recuperarse ese tablero original. El cambio de escenario utiliza otro bloque de la misma constante.

## ▶️ MainConsola y funcionamiento de la partida

Implementa `public static void main(String[] args)` en `MainConsola`. Debe mostrar el título, crear el nivel, presentar el menú y dibujar el estado inicial. Después solicita acciones hasta que se elija `0` o el nivel esté terminado. Tras cada acción distinta de `0`, gestiona su resultado y vuelve a mostrar el mapa, también cuando no se ha podido mover.

La consola inicia `Util.generarNivel(1)`, correspondiente a `Dos entregas`. La aplicación JavaFX proporcionada inicia `Util.generarNivel(0)`, correspondiente a `Primer empuje`. Se trata de partidas independientes.

Una línea vacía permite salir porque `GUI.pedirAccion()` devuelve `"0"`. La entrada en minúsculas se convierte a mayúsculas. Al salir o completar el nivel no se solicita otra acción.

Extracto de la salida inicial de consola:

```text
PROYECTO UT4

Opciones disponibles:
  W. Mover arriba
  A. Mover izquierda
  S. Mover abajo
  D. Mover derecha
  0. Salir

[.][.][.][.][.][.][.]
[.][.][.][.][.][.][.]
[.][J][P][.][.][D][.]
[.][.][.][.][P][D][.]
[.][.][.][.][.][.][.]
[.][.][.][.][.][.][.]
Introduce una acción:
```

## 🖥️ Integración con JavaFX

Ejecuta el método `main` de `edu.masanz.da.ut4.app.MainJavaFX` desde IntelliJ IDEA. Las clases de la interfaz gráfica se entregan completas y no deben modificarse.

- `W`, `A`, `S` y `D`, o sus botones, llaman al movimiento del nivel.
- `R` y el botón **Reiniciar** solicitan el reinicio.
- `N` y el botón **Siguiente nivel** solicitan el avance. El botón queda habilitado cuando el nivel está terminado.
- La cabecera consulta el número y el título del nivel y `Util.getTotalNiveles()`.
- `VistaTablero` consulta `getFilas()`, `getColumnas()` y `obtenerCasilla(fila, columna)` para representar el estado actual.

La presentación gráfica distingue el personaje en azul, las piedras sin colocar en gris, los destinos con un aro rosa y las piedras colocadas en verde. Debes proporcionar los símbolos correctos desde `Nivel` para que la vista los dibuje.

## ✅ Ejemplos y comprobaciones

En *Primer empuje*, dos acciones `D` consecutivas empujan la piedra hasta el destino. Estos son extractos de la fila 2 del tablero, no pantallas completas:

```text
Inicial:           [.][J][P][.][D][.]
Después de D:      [.][.][J][P][D][.]
Después de otra D: [.][.][.][J][*][.]
```

Después del segundo empuje no queda ninguna `P`, por lo que el nivel está terminado y un nuevo movimiento se rechaza. Reiniciar recupera la fila inicial y vuelve a permitir el juego.

En una partida de consola que sigue activa, un movimiento aceptado puede mostrar:

```text
Introduce una acción: d
Te has desplazado a la fila 2, columna 2.
```

A continuación se muestra el mapa completo. Un movimiento bloqueado no añade un mensaje de desplazamiento y deja el tablero igual.

| Comprobación | Resultado esperado |
| --- | --- |
| Consultar una casilla fuera de los límites. | Devuelve `null`. |
| Modificar una casilla fuera de los límites. | El tablero permanece igual. |
| Movimiento a una casilla libre. | La posición anterior queda libre; el tablero y el personaje coinciden en la nueva posición. |
| Empuje hacia suelo libre o hacia un destino. | El personaje ocupa el lugar anterior de la piedra y esta queda como `P` o `*`, respectivamente. |
| Empuje contra otra piedra, una piedra colocada o el límite. | Se rechaza sin cambios. |
| Intento de entrar directamente en `D` o en `*`. | Se rechaza sin cambios. |
| Acción desconocida o `null` en `mover`. | Devuelve `false` sin modificar el nivel. |
| Completar un escenario y reiniciarlo. | Se recuperan el tablero y la posición iniciales; el título y el número se conservan. |
| Pasar del escenario 0 al 1 y del 1 al 2. | Se actualizan título, número, ambos textos y personaje dentro del objeto `Nivel` utilizado. |
| Crear dos niveles a partir de la misma constante. | Mover o reiniciar uno no modifica el estado del otro. |
<<<<<<< HEAD

## 📦 Entrega y revisión

Entrega el proyecto con las cinco clases completadas y las cuatro clases proporcionadas sin modificar. Revisa los tres escenarios y comprueba el comportamiento tanto en consola como en JavaFX.

Documenta con Javadoc los métodos que implementes y prepara una comprobación de movimiento válido, un empuje, un rechazo, la finalización y el reinicio. El código debe ser legible y utilizar las constantes disponibles para los símbolos del tablero.

Si entregas un ZIP, excluye `target`, clases compiladas y carpetas del IDE.
=======
>>>>>>> df9cab88dd81adcce64d2c577ff61db43fa81954
