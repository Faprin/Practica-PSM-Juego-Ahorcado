```mermaid
classDiagram
    class Main {
        +main(String[] args) void
    }

    class Juego {
        -BancoPalabras banco
        -Dibujo dibujo
        -Scanner entrada
        -Partida partida
        +Juego()
        +Juego(BancoPalabras banco, Dibujo dibujo, Scanner entrada)
        +jugar() void
        +jugarPartida(Partida nueva) boolean
        -leerLetra() char
        -mostrarEstado() void
        -mostrarResultadoFinal() void
    }

    class Competicion {
        +PARTIDAS int
        -VICTORIAS_NECESARIAS int
        -Juego juego
        -Scanner entrada
        -String[] jugadores
        -int[] victorias
        +Competicion(Juego juego, Scanner entrada)
        +jugar() void
        -pedirNombre(int numero) String
        -pedirPalabra(String proponente, String adivinador) String
        -hayGanador() boolean
    }

    class Partida {
        +MAX_FALLOS int
        -String palabraSecreta
        -Set~Character~ letrasProbadas
        -int fallos
        +Partida(String palabraSecreta)
        +adivinar(char letra) Resultado
        +getPalabraOculta() String
        +getPalabraSecreta() String
        +getLetrasProbadas() Set~Character~
        +getFallos() int
        +estaGanada() boolean
        +estaPerdida() boolean
    }

    class Resultado {
        <<enumeration>>
        ACIERTO
        FALLO
        REPETIDA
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

    Main --> Juego : modo 1
    Main --> Competicion : modo 2
    Competicion --> Juego : jugarPartida
    Competicion ..> Partida : crea
    Juego --> Partida : gestiona
    Juego --> BancoPalabras : pide palabra
    Juego --> Dibujo : muestra fallos
    Partida ..> Resultado : devuelve
    Dibujo ..> Partida : usa MAX_FALLOS
```