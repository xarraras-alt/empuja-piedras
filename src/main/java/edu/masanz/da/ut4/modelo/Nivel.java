package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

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
        accion = accion.trim().toUpperCase();
        int direccionFila;
        int direccionColumna;
        switch (accion) {
            case "W":
                direccionFila = -1;
                direccionColumna = 0;
                break;
            case "A":
                direccionFila = 0;
                direccionColumna = -1;
                break;
            case "S":
                direccionFila = 1;
                direccionColumna = 0;
                break;
            case "D":
                direccionFila = 0;
                direccionColumna = 1;
                break;
            default:
                return false;
        }

        int fila = personaje.getFila();
        int columna = personaje.getColumna();
        int filaDestino = fila + direccionFila;
        int columnaDestino = columna + direccionColumna;
        String casillaDestino = obtenerCasilla(filaDestino, columnaDestino);

        if (Const.LIBRE.equals(casillaDestino)) {
            moverPersonaje(fila, columna, filaDestino, columnaDestino);
            return true;
        }

        if (Const.PIEDRA.equals(casillaDestino)) {
            int filaDespues = filaDestino + direccionFila;
            int columnaDespues = columnaDestino + direccionColumna;
            String casillaDespues = obtenerCasilla(filaDespues, columnaDespues);
            if (Const.LIBRE.equals(casillaDespues)) {
                modificarCasilla(filaDespues, columnaDespues, Const.PIEDRA);
            } else if (Const.DESTINO.equals(casillaDespues)) {
                modificarCasilla(filaDespues, columnaDespues, Const.COLOCADA);
            } else {
                return false;
            }
            moverPersonaje(fila, columna, filaDestino, columnaDestino);
            return true;
        }

        return false;
    }

    private void moverPersonaje(int fila, int columna, int filaDestino, int columnaDestino) {
        modificarCasilla(filaDestino, columnaDestino, Const.JUGADOR);
        modificarCasilla(fila, columna, Const.LIBRE);
        personaje.setFila(filaDestino);
        personaje.setColumna(columnaDestino);
    }

    public void mostrarMapa() {
        GUI.nuevaLinea();
        for (int fila = 0; fila < getFilas(); fila++) {
            for (int columna = 0; columna < getColumnas(); columna++) {
                GUI.mostrarCasilla(obtenerCasilla(fila, columna));
            }
            GUI.nuevaLinea();
        }
    }

    public void gestionarAccion(String accion) {
        if (accion == null) {
            System.out.println("Accion no disponible");
        }
        accion = accion.trim().toUpperCase();
        switch (accion) {
            case "W":
            case "A":
            case "S":
            case "D":
                if (mover(accion)) {
                    GUI.mostrarMensaje("Te has desplazado a la fila " + personaje.getFila() + ", columna "
                            + personaje.getColumna() + ".");
                }
                break;
            case "0":
                break;
            default:
                GUI.mostrarMensaje("Acción no válida: " + accion);
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void reiniciar() {
        nivelActual = nivelInicial;
        personaje = buscarPersonaje();
    }

    public void siguienteNivel() {
        Nivel siguiente = Util.generarNivel(numNivel + 1);
        this.titulo = siguiente.getTitulo();
        this.numNivel = siguiente.getNumNivel();
        this.nivelInicial = siguiente.getNivelInicial();
        this.nivelActual = siguiente.nivelActual;
        this.personaje = siguiente.personaje;
    }

    public int getNumNivel() {
        return numNivel;
    }

    public String getNivelInicial() {
        return nivelInicial;
    }
}
