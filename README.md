# Kata 2 – Entrada, salida y carga de datos

**Rama final evaluable:** `master`

## Objetivo

Leer un pequeño CSV de videojuegos desde un `InputStream`, convertir cada fila en una entidad,
calcular cuántos juegos hay de cada género y escribir el resumen en un `OutputStream`. La misma
lógica funciona con varios orígenes (fichero, recurso local, memoria) y varios destinos (consola,
fichero, memoria).

## Requisitos

| Herramienta | Versión |
|---|---|
| JDK | **25 o superior** (`maven.compiler.release` = 25) |
| Maven | 3.9 o superior (o el Maven integrado de IntelliJ) |
| Dependencias | Ninguna en ejecución; JUnit 5 para las pruebas |

## Compilar y ejecutar

```bash
mvn compile exec:java
```

Sin argumentos lee el recurso `games.csv`. Con un argumento lee ese fichero:

```bash
mvn compile exec:java -Dexec.args="otra/ruta/games.csv"
```

En PowerShell, el parámetro va entero entre comillas: `"-Dexec.args=…"`.

Salida en consola (y el resumen del fichero también en `resultado.txt`, que está ignorado por Git):

```text
=== DATOS DESDE FICHERO ===
Videojuegos por genero:
Sandbox: 1
Simulation: 1
Strategy: 2

=== DATOS DESDE MEMORIA ===
Videojuegos por genero:
Sandbox: 1
Simulation: 1
Strategy: 2
```

## Dataset

`src/main/resources/games.csv`:

```text
name,genre
Minecraft,Sandbox
Civilization VI,Strategy
Stellaris,Strategy
The Sims 4,Simulation
```

Cada fila se convierte en un `Game(name, genre)`.

## Estructura y clases principales

```text
src/main/java/software/ulpgc/katas/
├── Game.java                      Entidad: una fila del dataset
├── GameLoader.java                Interfaz de carga (puerto): List<Game> load()
├── CsvGameParser.java             Convierte un InputStream CSV en juegos (cabecera, separador, validación)
├── InvalidGameDataException.java  Error de formato con el número de línea
├── FileGameLoader.java            Adaptador: lee de un fichero
├── ResourceGameLoader.java        Adaptador: lee un recurso del classpath
├── MemoryGameLoader.java          Adaptador: lee de un String con ByteArrayInputStream
├── GameSummary.java               Transformación: cuenta juegos por género, ordenados (no sabe de ficheros)
├── GameSummaryWriter.java         Escribe el resumen en cualquier OutputStream
└── Main.java                      Conecta origen → transformación → destino con run(loader, output)
```

Para añadir otro origen (por ejemplo una URL) basta con una nueva clase que implemente `GameLoader`;
para otro destino basta con pasar otro `OutputStream` a `GameSummaryWriter`. `GameSummary` no cambia.

## Errores controlados

Los errores se muestran con un mensaje, sin traza de excepción:

| Caso | Mensaje | Código de salida |
|---|---|---|
| Fichero o recurso inexistente | `ERROR: No se encuentra nope.csv` | 1 |
| Fichero vacío | `ERROR en los datos: El fichero esta vacio` | 2 |
| Cabecera distinta de `name,genre` | `ERROR en los datos: Cabecera CSV incorrecta` | 2 |
| Fila con columnas de menos o de más, o un campo vacío | `ERROR en los datos: Fila invalida en la linea N` | 2 |
| Líneas en blanco | Se ignoran | — |

## Verificación

Pruebas automatizadas (`mvn test`, clase `GameSummaryTest`):

| Prueba | Resultado esperado |
|---|---|
| Fichero correcto | Sandbox 1, Simulation 1, Strategy 2 |
| Recurso del classpath | El mismo resumen |
| `ByteArrayInputStream` con los mismos datos | El mismo resumen |
| Escritura en `ByteArrayOutputStream` | El texto del resumen |
| Ruta inexistente | `FileNotFoundException` con `No se encuentra …` |
| Fichero vacío | `El fichero esta vacio` |
| Fila mal formada (`Minecraft` sin género) | `Fila invalida en la linea 2` |
| Cabecera incorrecta | `InvalidGameDataException` |
| Líneas en blanco al final | Se ignoran; mismo resumen |
| CSV con las filas en otro orden | El mismo resumen |

```text
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0 -- in software.ulpgc.katas.GameSummaryTest
[INFO] BUILD SUCCESS
```

Prueba manual de error (`-Dexec.args="nope.csv"`):

```text
=== DATOS DESDE FICHERO ===
ERROR: No se encuentra nope.csv
```

## Repeticiones

| Repetición | Rama / etiqueta | Variación |
|---|---|---|
| 1 | `try1`, etiqueta `rep1` | Otro dataset (líneas de texto, `TextLine`); misma idea de cargar → resumir → escribir |
| 2 | `try2`, etiqueta `rep2` | Transición: mezcla el dataset de texto y el de videojuegos |
| 3 | `develop` → `master` (PR #1), etiqueta `rep3` | Videojuegos; origen recurso + memoria; destino consola + fichero |

`master` contiene además la refactorización final: interfaz `GameLoader` con adaptadores, parser
CSV, excepción propia y tests. La rama `develop` se conserva como historial.

## Vídeo

[Vídeo explicativo](PON_AQUI_EL_ENLACE) (máximo 7 minutos)

## Uso de IA

Usé Claude para revisar la kata frente a la rúbrica. Me señaló que el paquete `sofware` no
coincidía con el `pom.xml` (el programa no arrancaba), que la ruta del recurso era incorrecta, que
faltaba la interfaz de carga con adaptadores y que no había tests, y me propuso el código corregido.
Revisé cada cambio, lo apliqué yo en IntelliJ y lo comprobé con `mvn test` y ejecutando el programa.