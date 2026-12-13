```mermaid
sequenceDiagram
    actor J as Jugadores
    participant M as Main
    participant C as Competicion
    participant G as Juego
    participant P as Partida

    M->>C: jugar()
    C-->>J: pide los nombres

    loop mientras haya partidas y no hayGanador()
        C-->>J: pide la palabra al proponente
        J->>C: palabra secreta
        C-->>J: despeja la pantalla
        C->>P: new Partida(palabra)
        C->>G: jugarPartida(partida)
        G-->>C: adivinada (true o false)
        Note over C: punto al adivinador si adivinada, y al proponente si no
        C-->>J: marcador
    end

    C-->>J: anuncia al ganador
```