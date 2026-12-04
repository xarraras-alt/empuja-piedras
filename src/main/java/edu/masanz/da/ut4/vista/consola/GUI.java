package edu.masanz.da.ut4.vista.consola;

import java.util.Scanner;

public class GUI {

    public static void mostrarTitulo() {
        System.out.println("PROYECTO UT4");
    }

    public static void mostrarMenu() {
        System.out.println("MENU DE ACCIONES:");
        System.out.println("W -> Moverse hacia arriba");
        System.out.println("A -> Moverse hacia la izquierda");
        System.out.println("S -> Moverse hacia abajo");
        System.out.println("D -> Moverse hacia la derecha");
        System.out.println("0 -> Salir");
    }

    public static void mostrarCasilla(String simbolo) {
    }

    public static void nuevaLinea() {
        System.out.println();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static String pedirAccion() {
        System.out.println("Introduce una acción: ");
        Scanner scanner = new Scanner(System.in);
        return null;
    }
}
