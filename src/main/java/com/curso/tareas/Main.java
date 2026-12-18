package com.curso.tareas;

import com.curso.tareas.model.Tarea;

import java.util.*;

/**
 * Gestor de tareas en consola: punto de partida de la charla 1.
 * Seguí EJERCICIOS.md: cada ejercicio le agrega una parte a este programa.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final Map<Long, Tarea> tareas = new HashMap<>();
    private static long proximoId = 1;

    public static void main(String[] args) {


        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    agregarTarea();
                    break;
                case 2:
                    listarTareas();
                    break;
                case 3:
                    completarTarea();
                    break;
                case 4:
                    eliminarTarea();
                    break;
                case 5:
                    buscarTareas();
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
        System.out.println("3. Completar tarea");
        System.out.println("4. Eliminar tarea");
        System.out.println("5. Buscar tareas");
        System.out.println("0. Salir");
    }

    private static void agregarTarea() {
        System.out.println(); //Salto para visualizar mejor
        String tarea = leerTexto("Nueva Tarea: ");
        agregarTarea(tarea);
    }

    private static void agregarTarea(String tareainput) {
        System.out.println(); //Salto para visualizar mejor
        if (tareainput.isEmpty()) {
            System.out.println("La próxima tarea no puede estar vacia");
            return;
        }
        Tarea tarea = new Tarea(proximoId, tareainput);
        tareas.put(tarea.getId(), tarea);
        proximoId++;
        System.out.println("Tarea agregada con ID " + tarea.getId());
    }

    private static void listarTareas(){
        System.out.println(); //Salto para visualizar mejor
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas. Agrega algunas...");
        } else {    //Se agrega para hacerlo más claro, en el ejemplo no existe
            List<Tarea> lista = new ArrayList<>(tareas.values());
            lista.sort((a, b) -> a.getId().compareTo(b.getId()));
            for (Tarea tarea : lista) {
                System.out.println(tarea);
            }
        }
    }

    private static void completarTarea(){
        System.out.println(); //Salto para visualizar mejor
        long id = leerEntero("ID del tarea a completar: ");
        Tarea tarea = tareas.get(id);

        System.out.println(); //Salto para visualizar mejor
        if (tarea == null) {
            System.out.println("No existe la tarea con el ID " + id);
        } else {
            tarea.completar();
            System.out.println("Tarea con el ID " + id + " completada!");
        }
    }

    private static void eliminarTarea(){
        System.out.println(); //Salto para visualizar mejor
        long id = leerEntero("ID del tarea a eliminar: ");

        System.out.println(); //Salto para visualizar mejor
        if (tareas.remove(id) == null) {
            System.out.println("No existe tarea con ID " + id);
        } else  {
            System.out.println("¡Tarea eliminada!");
        }
    }

    private static void buscarTareas(){
        System.out.println(); //Salto para visualizar mejor
        String texto = leerTexto("Texto a buscar: ").toLowerCase();
        List<Tarea> encontradas = new ArrayList<>();
        for (Tarea tarea : tareas.values()) {
            if (tarea.getTarea().toLowerCase().contains(texto)) {
                encontradas.add(tarea);
            }
        }

        System.out.println(); //Salto para visualizar mejor
        if (encontradas.isEmpty()){
            System.out.println("NO se encontraron tareas con el texto: " + texto);
        }
        for (Tarea tarea : encontradas) {
            System.out.println(tarea);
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
