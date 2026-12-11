package org.ahorcado;

public class Partida {

    private final String palabraSecreta;

    public Partida(String palabraSecreta) {
        if (palabraSecreta == null || palabraSecreta.isBlank()) {
            throw new IllegalArgumentException("La palabra secreta no puede estar vacía");
        }
        this.palabraSecreta = palabraSecreta.trim().toUpperCase();
    }

    /** Un guion bajo por cada letra, separados por espacios. */
    public String getPalabraOculta() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append('_');
        }
        return sb.toString();
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }
}