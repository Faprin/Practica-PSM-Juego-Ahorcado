package org.ahorcado;

public class Dibujo {

    public String dibujar(int fallos) {
        int f = Math.max(0, Math.min(fallos, Partida.MAX_FALLOS));
        char cabeza = f >= 1 ? 'O' : ' ';
        char tronco = f >= 2 ? '|' : ' ';
        char brazoIzq = f >= 3 ? '/' : ' ';
        char brazoDer = f >= 4 ? '\\' : ' ';
        char piernaIzq = f >= 5 ? '/' : ' ';
        char piernaDer = f >= 6 ? '\\' : ' ';
        return String.join("\n",
                "  +---+",
                "  |   |",
                "  " + cabeza + "   |",
                " " + brazoIzq + tronco + brazoDer + "  |",
                " " + piernaIzq + " " + piernaDer + "  |",
                "      |",
                "=========");
    }
}