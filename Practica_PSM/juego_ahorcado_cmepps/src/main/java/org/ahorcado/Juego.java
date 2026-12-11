package org.ahorcado;

import java.util.Scanner;

public class Juego {

    private final BancoPalabras banco;
    private final Scanner entrada;
    private Partida partida;

    public Juego() {
        banco = new BancoPalabras();
        entrada = new Scanner(System.in);
    }

    public void jugar() {
        partida = new Partida(banco.palabraAleatoria());
        System.out.println("=== JUEGO DEL AHORCADO ===");

        while (!partida.estaGanada()) {
            mostrarEstado();
            if (!entrada.hasNextLine()) {
                System.out.println("\nEntrada cerrada. Partida abandonada.");
                return;
            }
            Resultado resultado = partida.adivinar(leerLetra());
            System.out.println(switch (resultado) {
                case ACIERTO -> "¡Bien! La letra está en la palabra.";
                case FALLO -> "Esa letra no está en la palabra.";
                case INVALIDA -> "Introduce una sola letra.";
            });
        }
        System.out.println("Palabra: " + partida.getPalabraOculta());
    }

    private char leerLetra() {
        String linea = entrada.nextLine().trim();
        return linea.length() == 1 ? linea.charAt(0) : '?';
    }

    private void mostrarEstado() {
        System.out.println();
        System.out.println("Palabra: " + partida.getPalabraOculta());
        System.out.print("Introduce una letra: ");
    }
}