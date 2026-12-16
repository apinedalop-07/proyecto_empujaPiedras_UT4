package edu.masanz.da.ut4.vista.consola;

import java.util.Scanner;

public class GUI {

    private static Scanner scanner = new Scanner(System.in);

    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CIAN = "\u001B[36m";
    public static final String BLANCO = "\u001B[37m";

    public static void mostrarTitulo() {
        System.out.println("PROYECTO UT4");
    }

    public static void mostrarMenu() {
        System.out.println();
        System.out.println("Opciones disponibles:");
        System.out.println("\tW. Mover arriba");
        System.out.println("\tA. Mover izquierda");
        System.out.println("\tS. Mover abajo");
        System.out.println("\tD. Mover derecha");
        System.out.println("\t0. Salir");
    }

    public static void mostrarCasilla(String simbolo) {
        String pintar = simbolo;

        pintar = "T".equals(pintar) ? ROJO + pintar + RESET: pintar;
        pintar = "+".equals(pintar) ? VERDE + pintar + RESET: pintar;
        pintar = "P".equals(pintar) ? AZUL + pintar + RESET: pintar;
        pintar = "#".equals(pintar) ? AMARILLO + pintar + RESET: pintar;
        pintar = "S".equals(pintar) ? CIAN + pintar + RESET: pintar;

        System.out.print("[" + pintar + "]");
    }

    public static void nuevaLinea() {
        System.out.println();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static String pedirAccion() {
        System.out.print("Introduce una acción: ");

        String accion = scanner.nextLine();

        if (accion.isBlank()){
            return "0";
        }

        return accion.toUpperCase();
    }
}