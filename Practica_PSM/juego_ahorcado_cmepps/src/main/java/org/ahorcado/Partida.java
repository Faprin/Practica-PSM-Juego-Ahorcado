package org.ahorcado;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

public class Partida {

    public static final int MAX_FALLOS = 6;

    private final String palabraSecreta;
    private final Set<Character> letrasProbadas = new LinkedHashSet<>();
    private int fallos;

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
        if (!letrasProbadas.add(l)) {
            return Resultado.REPETIDA;
        }
        if (palabraSecreta.indexOf(l) >= 0) {
            return Resultado.ACIERTO;
        }
        fallos++;
        return Resultado.FALLO;
    }

    public String getPalabraOculta() {
        StringBuilder sb = new StringBuilder();
        for (char c : palabraSecreta.toCharArray()) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(letrasProbadas.contains(c) ? c : '_');
        }
        return sb.toString();
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }

    public Set<Character> getLetrasProbadas() {
        return Collections.unmodifiableSet(letrasProbadas);
    }

    public int getFallos() {
        return fallos;
    }

    public boolean estaGanada() {
        for (char c : palabraSecreta.toCharArray()) {
            if (!letrasProbadas.contains(c)) {
                return false;
            }
        }
        return true;
    }

    public boolean estaPerdida() {
        return fallos >= MAX_FALLOS;
    }
}