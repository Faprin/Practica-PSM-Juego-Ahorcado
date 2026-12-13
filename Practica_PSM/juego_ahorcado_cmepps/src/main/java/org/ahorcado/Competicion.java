package org.ahorcado;

import java.util.Scanner;

public class Competicion {

    public static final int PARTIDAS = 5;
    private static final int VICTORIAS_NECESARIAS = PARTIDAS / 2 + 1;

    private final Juego juego;
    private final Scanner entrada;
    private final String[] jugadores = new String[2];
    private final int[] victorias = new int[2];

    public Competicion(Juego juego, Scanner entrada) {
        this.juego = juego;
        this.entrada = entrada;
    }

    public void jugar() {
        System.out.println("=== MODO COMPETICIÓN ===");
        for (int i = 0; i < 2; i++) {
            jugadores[i] = pedirNombre(i + 1);
        }

        for (int ronda = 0; ronda < PARTIDAS && !hayGanador(); ronda++) {
            int proponente = ronda % 2;
            int adivinador = 1 - proponente;
            System.out.printf("%n--- Partida %d: propone %s, adivina %s ---%n",
                    ronda + 1, jugadores[proponente], jugadores[adivinador]);

            String palabra = pedirPalabra(jugadores[proponente], jugadores[adivinador]);
            if (palabra == null) {
                System.out.println("Entrada cerrada. Competición abandonada.");
                return;
            }
            boolean adivinada = juego.jugarPartida(new Partida(palabra));
            int ganador = adivinada ? adivinador : proponente;
            victorias[ganador]++;
            System.out.println("Punto para " + jugadores[ganador] + ".");
            System.out.println("Marcador: " + jugadores[0] + " " + victorias[0]
                    + " - " + victorias[1] + " " + jugadores[1]);
        }
        System.out.println("\n¡Gana la competición " + jugadores[victorias[0] > victorias[1] ? 0 : 1] + "!");
    }

    private boolean hayGanador() {
        return victorias[0] >= VICTORIAS_NECESARIAS || victorias[1] >= VICTORIAS_NECESARIAS;
    }

    private String pedirNombre(int numero) {
        System.out.print("Nombre del jugador " + numero + ": ");
        String nombre = entrada.hasNextLine() ? entrada.nextLine().trim() : "";
        return nombre.isEmpty() ? "Jugador " + numero : nombre;
    }

    private String pedirPalabra(String proponente, String adivinador) {
        while (true) {
            System.out.print(proponente + ", escribe la palabra secreta (" + adivinador + " no debe mirar): ");
            if (!entrada.hasNextLine()) {
                return null;
            }
            String palabra = entrada.nextLine().trim();
            if (!palabra.isEmpty() && palabra.chars().allMatch(Character::isLetter)) {
                System.out.println("\n".repeat(50));
                return palabra;
            }
            System.out.println("La palabra solo puede tener letras, sin espacios.");
        }
    }
}