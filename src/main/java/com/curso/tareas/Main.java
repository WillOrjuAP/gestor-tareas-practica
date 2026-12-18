package com.curso.tareas;

import java.util.Scanner;

/**
 * Gestor de tareas en consola: punto de partida de la charla 1.
 * Seguí EJERCICIOS.md: cada ejercicio le agrega una parte a este programa.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final String[] tareas = new String[10];
    private static int cantidad = 0;

    public static void main(String[] args) {


        int opcion;
        do {
            System.out.println();
            System.out.println("=== Gestor de tareas de Will");
            System.out.println("1. Agregar Tarea");
            System.out.println("2. Listar Tareas");
            System.out.println("0. Salir");
            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    agregarTarea();
                    break;
                case 2:
                    listarTareas();
                    break;
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida");
            }


        } while (opcion != 0);
    }

    private static void mostrarMenu(){
        System.out.println(); //Salto para visualizar mejor
        System.out.println("=== Gestor de tareas de Will");
        System.out.println("1. Agregar Tarea");
        System.out.println("2. Listar Tareas");
        System.out.println("0. Salir");
    }

    private static void agregarTarea() {
        System.out.println(); //Salto para visualizar mejor
        String tarea = leerTexto("Nueva Tarea: ");
        agregarTarea(tarea);
    }

    private static void agregarTarea(String tarea) {
        if (cantidad == tareas.length) {
            System.out.println("NO entran más tareas :(");
        } else if (tarea.isEmpty()) {
            System.out.println("La tarea NO puede estar vacía. Por favor corrige...");
        } else {
            tareas[cantidad] = tarea;
            cantidad++;
            System.out.println("¡Tarea agregada!");
        }
    }

    private static void listarTareas(){
        System.out.println(); //Salto para visualizar mejor
        if (cantidad == 0) {
            System.out.println("No hay tareas. Agrega algunas...");
        }
        for (int i = 0; i < cantidad; i++) {
            System.out.println((i + 1) + "." + tareas[i]);
        }
    }

    // ------------------------------------------------------------------
    // Métodos de ayuda para leer de la consola: ya están listos, usalos.
    // ------------------------------------------------------------------

    /** Lee un número; si el usuario escribe otra cosa, lo vuelve a pedir. */
    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Ingresá un número: ");
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // descarta el Enter que deja nextInt()
        return valor;
    }

    /** Lee una línea de texto, sin espacios al principio ni al final. */
    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }
}
