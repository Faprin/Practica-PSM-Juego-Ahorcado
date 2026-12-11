package org.ahorcado;

import java.util.HashSet;
import java.util.Set;

public class Partida {

    private final String palabraSecreta;
    private final Set<Character> aciertos = new HashSet<>();

    public Partida(String palabraSecreta) {
        if (palabraSecreta == null || palabraSecreta.isBlank()) {
            throw new IllegalArgumentException("La palabra secreta no puede estar vacía");
        }
        this.palabraSecreta = palabraSecreta.trim().toUpperCase();
    }

    public Resultado adivinar(char letra) {
        if (!Character.isLetter(letra)) {
            return Resultado.INVALIDA;
        }
        char l = Character.toUpperCase(letra);
        if (palabraSecreta.indexOf(l) >= 0) {
            aciertos.add(l);
            return Resultado.ACIERTO;
        }
        return Resultado.FALLO;
    }

    public String getPalabraOculta() {
        StringBuilder sb = new StringBuilder();
        for (char c : palabraSecreta.toCharArray()) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(aciertos.contains(c) ? c : '_');
        }
        return sb.toString();
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }

    public boolean estaGanada() {
        for (char c : palabraSecreta.toCharArray()) {
            if (!aciertos.contains(c)) {
                return false;
            }
        }
        return true;
    }
}