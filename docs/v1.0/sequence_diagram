```mermaid
sequenceDiagram
    actor J as Jugador
    participant G as Juego
    participant B as BancoPalabras
    participant P as Partida
    participant D as Dibujo

    J->>G: jugar()
    G->>B: palabraAleatoria()
    B-->>G: palabra
    G->>P: new Partida(palabra)

    loop mientras no estaGanada() ni estaPerdida()
        G->>D: dibujar(getFallos())
        D-->>G: dibujo
        G->>P: getPalabraOculta()
        P-->>G: palabra con guiones
        G-->>J: muestra dibujo, palabra y fallos
        J->>G: introduce letra
        G->>P: adivinar(letra)
        alt letra no válida
            P-->>G: INVALIDA
            G-->>J: pide una sola letra
        else está en la palabra
            P-->>G: ACIERTO
        else no está en la palabra
            P-->>G: FALLO
        end
    end

    G->>D: dibujar(getFallos())
    G-->>J: victoria o derrota y palabra secreta
```