package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;

public class Nivel {

    private String titulo;
    private int numNivel;
    private String nivelInicial;
    private String nivelActual;
    private Personaje personaje;

    public Nivel(String titulo, String nivel, int numNivel) {
        this.titulo = titulo;
        this.numNivel = numNivel;
        this.nivelInicial = nivel;
        this.nivelActual = nivel;
        try {
            this.personaje = buscarPersonaje();
        } catch (Exception e) {
            throw new RuntimeException("El nivel no contiene ningún personaje (J).");
        }
    }

    public Personaje buscarPersonaje() {
        for (int fila = 0; fila < getFilas(); fila++) {
            for (int columna = 0; columna < getColumnas(); columna++) {
                if (Const.JUGADOR.equals(obtenerCasilla(fila, columna))) {
                    return new Personaje(fila, columna);
                }
            }
        }
        return null;
    }

    public String obtenerCasilla(int fila, int columna) {
        if (!contiene(fila, columna)) {
            return null;
        }
        int indice = fila * (getColumnas() + 1) + columna;
        return String.valueOf(nivelActual.charAt(indice));
    }

    public void modificarCasilla(int fila, int columna, String casilla) {
        if (!contiene(fila, columna)) {
            return;
        }
        int indice = fila * (getColumnas() + 1) + columna;
        StringBuilder constructor = new StringBuilder(nivelActual);
        constructor.setCharAt(indice, casilla.charAt(0));
        nivelActual = constructor.toString();
    }

    public boolean contiene(int fila, int columna) {
        return fila >= 0 && fila < getFilas() && columna >= 0 && columna < getColumnas();
    }

    public int getFilas() {
        int filas = 0;
        for (int i = 0; i < nivelActual.length(); i++) {
            if (nivelActual.charAt(i) == '\n') {
                filas++;
            }
        }
        return filas;
    }

    public int getColumnas() {
        int salto = nivelActual.indexOf('\n');
        return salto < 0 ? nivelActual.length() : salto;
    }

    public boolean estaTerminada() {
        for (int fila = 0; fila < getFilas(); fila++) {
            for (int columna = 0; columna < getColumnas(); columna++) {
                if (Const.PIEDRA.equals(obtenerCasilla(fila, columna))) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean mover(String accion) {
        if (accion == null || estaTerminada()) {
            return false;
        }
        if (!(accion == "W" && accion == "A" && accion == "S" && accion == "D")) {
            return false;
        }
        switch (accion) {
            case "W":

            case "A":

            case "S":

            case "D":

        }
        return true;
    }

    public void mostrarMapa() {
    }

    public void gestionarAccion(String accion) {
    }

    public String getTitulo() {
        return titulo;
    }

    public void reiniciar() {
    }

    public void siguienteNivel() {
    }

    public int getNumNivel() {
        return numNivel;
    }

    public String getNivelInicial() {
        return nivelInicial;
    }
}
