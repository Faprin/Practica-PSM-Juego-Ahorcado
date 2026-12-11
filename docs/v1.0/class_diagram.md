```mermaid
classDiagram
    class Juego {
        -BancoPalabras banco
        -Dibujo dibujo
        -Scanner entrada
        -Partida partida
        +Juego()
        +Juego(BancoPalabras banco, Dibujo dibujo, Scanner entrada)
        +jugar() void
        -leerLetra() char
        -mostrarEstado() void
        -mostrarResultadoFinal() void
    }

    class Partida {
        +MAX_FALLOS int
        -String palabraSecreta
        -Set~Character~ aciertos
        -int fallos
        +Partida(String palabraSecreta)
        +adivinar(char letra) Resultado
        +getPalabraOculta() String
        +getPalabraSecreta() String
        +getFallos() int
        +estaGanada() boolean
        +estaPerdida() boolean
    }

    class Resultado {
        <<enumeration>>
        ACIERTO
        FALLO
        INVALIDA
    }

    class BancoPalabras {
        -List~String~ palabras
        -Random aleatorio
        +palabraAleatoria() String
    }

    class Dibujo {
        +dibujar(int fallos) String
    }

    Juego --> Partida : gestiona
    Juego --> BancoPalabras : pide palabra
    Juego --> Dibujo : muestra fallos
    Partida ..> Resultado : devuelve
    Dibujo ..> Partida : usa MAX_FALLOS
```