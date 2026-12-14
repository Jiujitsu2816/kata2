[README.md](https://github.com/user-attachments/files/36345783/README.md)
# Kata 2 – Entrada, salida y carga de datos

<!-- Antes de subir este README: sustituye todo lo marcado con TODO y borra estos comentarios. -->

**Rama final evaluable:** `master`

## Objetivo

Leer un pequeño CSV de videojuegos desde un `InputStream`, convertir cada fila en una entidad,
calcular cuántos juegos hay de cada género y escribir el resumen en un `OutputStream`. La misma
lógica funciona con varios orígenes (fichero, recurso local, memoria) y varios destinos (consola,
fichero, memoria).

## Requisitos

| Herramienta | Versión |
|---|---|
| JDK | **25 o superior** |
| Maven | 3.9 o superior |
| Dependencias | Ninguna en ejecución; JUnit 5 para las pruebas |

## Compilar y ejecutar

```bash
mvn compile exec:java
```

Salida en consola (y el mismo texto en `resultado.txt`, que está ignorado por Git):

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
├── Game.java                 Entidad: una fila del dataset
├── GameLoader.java           Interfaz de carga (puerto): List<Game> load()
├── CsvGameParser.java        Convierte un InputStream CSV en juegos (cabecera, separador, validación)
├── FileGameLoader.java       Adaptador: lee de un fichero con FileInputStream
├── ResourceGameLoader.java   Adaptador: lee un recurso del classpath
├── MemoryGameLoader.java     Adaptador: lee de un String con ByteArrayInputStream
├── GameSummary.java          Transformación: cuenta juegos por género (no sabe de ficheros)
├── GameSummaryWriter.java    Escribe el resumen en cualquier OutputStream
└── Main.java                 Conecta origen → transformación → destino
```

<!-- TODO: si no aplicas la refactorización a interfaz + adaptadores, deja aquí las clases reales. -->

Para añadir otro origen (por ejemplo una URL) basta con una nueva clase que implemente `GameLoader`;
para otro destino basta con pasar otro `OutputStream` a `GameSummaryWriter`. `GameSummary` no cambia.

## Errores controlados

| Caso | Mensaje |
|---|---|
| Fichero o recurso inexistente | `No se encuentra games.csv` (sin traza de excepción) |
| Fichero vacío | `El fichero esta vacio` |
| Cabecera distinta de `name,genre` | `Cabecera CSV incorrecta` |
| Fila con columnas de menos o de más, o un campo vacío | `Fila invalida en la linea N` |
| Líneas en blanco | Se ignoran |

## Verificación

Pruebas automatizadas (`mvn test`), una por cada caso del enunciado:

| Prueba | Resultado esperado |
|---|---|
| Fichero correcto | Sandbox 1, Simulation 1, Strategy 2 |
| `ByteArrayInputStream` con los mismos datos | El mismo resumen |
| Escritura en `ByteArrayOutputStream` | El texto del resumen |
| Ruta inexistente | Error controlado con mensaje claro |
| Fichero vacío | `El fichero esta vacio` |
| Fila mal formada (`Minecraft` sin género) | `Fila invalida en la linea 2` |
| CSV con las filas en otro orden | El mismo resumen |

<!-- TODO: pega la salida de mvn test. -->

## Repeticiones

| Repetición | Rama / etiqueta | Variación |
|---|---|---|
| 1 | `try1` | <!-- TODO: era otro dataset (líneas de texto); explica o rehaz --> |
| 2 | `try2` | <!-- TODO --> |
| 3 | `develop` → `master` (PR #1) | Origen recurso + memoria; destino consola + fichero |
| 4 | <!-- TODO --> | <!-- TODO --> |

## Vídeo

[Vídeo explicativo](TODO) <!-- máximo 7 minutos -->

## Uso de IA

<!-- TODO: describe con honestidad cómo usaste la IA. -->
