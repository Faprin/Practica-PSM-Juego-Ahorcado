package org.ahorcado;

import java.util.Scanner;

public class Juego {

    private final BancoPalabras banco;
    private final Dibujo dibujo;
    private final Scanner entrada;
    private Partida partida;

    public Juego() {
        this(new BancoPalabras(), new Dibujo(), new Scanner(System.in));
    }

    public Juego(BancoPalabras banco, Dibujo dibujo, Scanner entrada) {
        this.banco = banco;
        this.dibujo = dibujo;
        this.entrada = entrada;
    }

    public void jugar() {
        System.out.println("=== JUEGO DEL AHORCADO ===");
        jugarPartida(new Partida(banco.palabraAleatoria()));
    }

    public boolean jugarPartida(Partida nueva) {
        partida = nueva;

        while (!partida.estaGanada() && !partida.estaPerdida()) {
            mostrarEstado();
            if (!entrada.hasNextLine()) {
                System.out.println("\nEntrada cerrada. Partida abandonada.");
                return false;
            }
            Resultado resultado = partida.adivinar(leerLetra());
            System.out.println(switch (resultado) {
                case ACIERTO -> "¡Bien! La letra está en la palabra.";
                case FALLO -> "Esa letra no está en la palabra.";
                case REPETIDA -> "Ya habías probado esa letra.";
                case INVALIDA -> "Introduce una sola letra.";
            });
        }
        mostrarResultadoFinal();
        return partida.estaGanada();
    }

    private char leerLetra() {
        String linea = entrada.nextLine().trim();
        return linea.length() == 1 ? linea.charAt(0) : '?';
    }

    private void mostrarEstado() {
        System.out.println();
        System.out.println(dibujo.dibujar(partida.getFallos()));
        System.out.println("Palabra: " + partida.getPalabraOculta());
        System.out.println("Fallos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS);
        System.out.println("Letras probadas: " + partida.getLetrasProbadas());
        System.out.print("Introduce una letra: ");
    }

    private void mostrarResultadoFinal() {
        System.out.println();
        System.out.println(dibujo.dibujar(partida.getFallos()));
        if (partida.estaGanada()) {
            System.out.println("¡Victoria! Has adivinado: " + partida.getPalabraSecreta());
        } else {
            System.out.println("Derrota. La palabra era: " + partida.getPalabraSecreta());
        }
    }
}