package main;

import dao.TareaDAO;
import modelo.Tarea;
import java.util.List;
import java.util.Scanner;

public class Main {

    static TareaDAO dao = new TareaDAO();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n=============================");
            System.out.println("       DayDone - Menu        ");
            System.out.println("=============================");
            System.out.println("1. Insertar tarea");
            System.out.println("2. Listar tareas");
            System.out.println("3. Actualizar tarea");
            System.out.println("4. Eliminar tarea");
            System.out.println("5. Salir");
            System.out.print("Elige una opcion: ");

            opcion = leerNumero();

            switch (opcion) {
                case 1 -> insertar();
                case 2 -> listar();
                case 3 -> actualizar();
                case 4 -> eliminar();
                case 5 -> System.out.println("Hasta luego.");
                default -> System.out.println("Opcion invalida.");
            }

        } while (opcion != 5);

        sc.close();
    }

    // ── Insertar ─────────────────────────────────────────────
    static void insertar() {
        System.out.println("\n-- Nueva Tarea --");
        System.out.print("Titulo:      "); String titulo = sc.nextLine();
        System.out.print("Descripcion: "); String desc   = sc.nextLine();
        System.out.print("Fecha (YYYY-MM-DD): "); String fecha = sc.nextLine();
        System.out.print("Prioridad (Alta/Media/Baja): "); String prio = sc.nextLine();
        System.out.print("Estado (Pendiente/En progreso/Completada): "); String est = sc.nextLine();

        Tarea t = new Tarea(titulo, desc, fecha, prio, est);
        boolean ok = dao.insertarTarea(t);
        System.out.println(ok ? "Tarea insertada correctamente." : "Error al insertar.");
    }

    // ── Listar ───────────────────────────────────────────────
    static void listar() {
        System.out.println("\n-- Lista de Tareas --");
        List<Tarea> lista = dao.listarTareas();

        if (lista.isEmpty()) {
            System.out.println("No hay tareas registradas.");
        } else {
            for (Tarea t : lista) {
                System.out.println(t);
            }
        }
    }

    // ── Actualizar ───────────────────────────────────────────
    static void actualizar() {
        listar();
        System.out.print("ID de la tarea a actualizar: ");
        int id = leerNumero();

        System.out.println("-- Nuevos datos --");
        System.out.print("Titulo:      "); String titulo = sc.nextLine();
        System.out.print("Descripcion: "); String desc   = sc.nextLine();
        System.out.print("Fecha (YYYY-MM-DD): "); String fecha = sc.nextLine();
        System.out.print("Prioridad (Alta/Media/Baja): "); String prio = sc.nextLine();
        System.out.print("Estado (Pendiente/En progreso/Completada): "); String est = sc.nextLine();

        Tarea t = new Tarea(id, titulo, desc, fecha, prio, est);
        boolean ok = dao.actualizarTarea(t);
        System.out.println(ok ? "Tarea actualizada correctamente." : "Error al actualizar.");
    }

    // ── Eliminar ─────────────────────────────────────────────
    static void eliminar() {
        listar();
        System.out.print("ID de la tarea a eliminar: ");
        int id = leerNumero();
        boolean ok = dao.eliminarTarea(id);
        System.out.println(ok ? "Tarea eliminada correctamente." : "Error al eliminar.");
    }

    // ── Helper para leer numeros sin errores ─────────────────
    static int leerNumero() {
        while (!sc.hasNextInt()) {
            System.out.print("Ingresa un numero valido: ");
            sc.next();
        }
        int n = sc.nextInt();
        sc.nextLine(); // limpia el salto de linea
        return n;
    }
}