package org.ahorcado;

import java.util.List;
import java.util.Random;

public class BancoPalabras {

    private final List<String> palabras = List.of(
            "programacion", "ordenador", "teclado", "pantalla", "algoritmo",
            "variable", "compilador", "depurador", "clase", "metodo",
            "objeto", "interfaz", "servidor", "navegador", "memoria",
            "archivo", "funcion", "repositorio", "version", "defecto");
    private final Random aleatorio = new Random();

    public String palabraAleatoria() {
        return palabras.get(aleatorio.nextInt(palabras.size()));
    }
}