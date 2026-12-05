package edu.masanz.da.ut4.vista.consola;

import java.util.Scanner;

public class GUI {

    public static void mostrarTitulo() {
        System.out.println("PROYECTO UT4");
    }

    public static void mostrarMenu() {
        System.out.println("Opciones disponibles: ");
        System.out.println("\tW. Mover arriba");
        System.out.println("\tA. Mover izquierda");
        System.out.println("\tS. Mover abajo");
        System.out.println("\tD. Mover derecha");
        System.out.println("\t0. Salir");
    }

    public static void mostrarCasilla(String simbolo) {
        System.out.print("[" + simbolo + "]");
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
        String accion = scanner.nextLine();
        if (accion.isBlank()) {
            return "0";
        }
        return accion.toUpperCase();
    }

}
