package org.ahorcado;

public class Juego {

    private final BancoPalabras banco;
    private Partida partida;

    public Juego() {
        banco = new BancoPalabras();
    }

    public void jugar() {
        partida = new Partida(banco.palabraAleatoria());
        System.out.println("=== JUEGO DEL AHORCADO ===");
        System.out.println("Palabra: " + partida.getPalabraOculta());
    }
}