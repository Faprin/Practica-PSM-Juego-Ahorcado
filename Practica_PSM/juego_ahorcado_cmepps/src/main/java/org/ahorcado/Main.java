package org.ahorcado;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Juego juego = new Juego(new BancoPalabras(), new Dibujo(), entrada);

        System.out.println("1) Jugar contra el sistema");
        System.out.println("2) Competición de dos jugadores");
        System.out.print("Elige modo: ");
        if (entrada.hasNextLine() && entrada.nextLine().trim().equals("2")) {
            new Competicion(juego, entrada).jugar();
        } else {
            juego.jugar();
        }
    }
}