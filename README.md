# Ahorcado — Práctica PSM (CMEPPS 2026/2027)

Juego del ahorcado en Java para consola. Se desarrolla de forma individual en dos incrementos para practicar la **medición del proceso de software** con PSM/PSM-CID, Process Dashboard y GitHub.

**Autor:** José Manuel Domínguez Segura
**Asignatura:** CMEPPS — Grado en Ingeniería Informática, Universidad de Huelva

## Versiones

| Versión | Contenido |
|---|---|
| **v1.0** | Partida contra el sistema: palabra elegida de un conjunto predefinido, letras acertadas en todas sus posiciones, máximo de 6 fallos con el ahorcado dibujado progresivamente, y mensaje de victoria o de derrota. |
| **v1.1** | Modo competición de dos jugadores al mejor de cinco partidas: los roles se alternan, quien propone la palabra no se la muestra al rival, los resultados se acumulan hasta que hay ganador, y una letra repetida no consume un nuevo intento. |

## Requisitos

- Java 17 o superior
- Maven 3.x

## Compilar y ejecutar

```bash
mvn -q compile
java -cp target/classes ahorcado.Main
```

Al arrancar (a partir de v1.1) se elige el modo: `1` para jugar contra el sistema y `2` para la competición de dos jugadores. En v1.0 la partida contra el sistema empieza directamente.

## Cómo se juega

- Escribe una letra y pulsa Intro. Las letras acertadas aparecen en todas sus posiciones.
- Cada letra que no está en la palabra suma un fallo y añade una parte al dibujo. Con 6 fallos pierdes.
- En el modo competición, el proponente escribe la palabra secreta (la pantalla se despeja para que el rival no la vea) y el otro jugador la adivina. En la partida siguiente se invierten los roles. Gana quien consiga 3 victorias.

## Estructura del repositorio

```text
src/main/java/ahorcado/   código fuente
docs/                     plan de medición (E1), diagramas de diseño e informes (E2, E4)
metrics/                  exportaciones de Process Dashboard y datos estructurados de E3
```

Clases principales:

| Clase | Responsabilidad |
|---|---|
| `Main` | Punto de entrada |
| `Juego` | Bucle de juego y entrada/salida por consola |
| `Partida` | Estado y reglas de una partida |
| `Resultado` | Resultado de intentar una letra |
| `BancoPalabras` | Conjunto predefinido de palabras |
| `Dibujo` | Dibujo del ahorcado según los fallos |
| `Competicion` | Modo de dos jugadores (v1.1) |

## Medición

El proceso se mide según el plan de medición PSM entregado en E1 (carpeta `docs/`):

- **Process Dashboard (PSP1):** esfuerzo y defectos por fase en cada incremento.
- **GitHub Project:** historias de usuario (issues), unidades comprometidas y completadas, y fechas de inicio y fin.
- **Milestones:** E1 (plan), E2 (v1.0), E3 (v1.1 y mediciones) y E4 (informe individual).
- **Releases:** `v1.0` y `v1.1`, cada una con su tag y su commit identificable.

Los commits referencian el issue en el que se trabaja (`feat(#n): ...`). El historial y las etiquetas no se reescriben.
