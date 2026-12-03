package proyecto.pkgfinal.grupo.pkg3;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.Scanner;

public class PROYECTOFINALGRUPO3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PriorityQueue<Tarea> colaPrioridad = new PriorityQueue<>(
            (t1, t2) -> {
                if (t1.prioridad != t2.prioridad) {
                    return t1.prioridad - t2.prioridad;
                }
                return t1.codigo - t2.codigo;
            }
        );

        ListaEnlazadaTareas listaPendientes = new ListaEnlazadaTareas();
        Deque<Tarea> pilaCompletadas = new ArrayDeque<>();

        int contadorCodigo = 1;
        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE GESTION DE TAREAS PERSONALES ===");
            System.out.println("1. Registrar tarea");
            System.out.println("2. Consultar que tarea realizar primero");
            System.out.println("3. Marcar tarea como completada");
            System.out.println("4. Eliminar tarea");
            System.out.println("5. Mostrar tareas pendientes");
            System.out.println("6. Mostrar tareas completadas");
            System.out.println("7. Ordenar tareas por prioridad");
            System.out.println("8. Ordenar tareas por fecha");
            System.out.println("0. Salir");

            opcion = leerEntero(sc, "Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    System.out.print("Descripcion de la tarea: ");
                    String descripcion = sc.nextLine();

                    int prioridad;
                    do {
                        prioridad = leerEntero(sc, "Asignar prioridad (1 = Alta, 2 = Media, 3 = Baja): ");
                        if (prioridad < 1 || prioridad > 3) {
                            System.out.println("Prioridad invalida. Ingrese 1, 2 o 3.");
                        }
                    } while (prioridad < 1 || prioridad > 3);

                    String fecha = leerFecha(sc, "Fecha (DD/MM/AAAA): ");

                    Tarea nueva = new Tarea(contadorCodigo, descripcion, prioridad, fecha);
                    contadorCodigo++;

                    listaPendientes.insertarFinal(nueva);
                    colaPrioridad.offer(nueva);
                    System.out.println("Tarea registrada con codigo: " + nueva.codigo);
                    break;

                case 2:
                    if (!colaPrioridad.isEmpty()) {
                        System.out.println("\nTarea que debe realizar primero:");
                        colaPrioridad.peek().mostrar();
                    } else {
                        System.out.println("No hay tareas pendientes.");
                    }
                    break;

                case 3:
                    if (listaPendientes.estaVacia()) {
                        System.out.println("No hay tareas pendientes para completar.");
                        break;
                    }
                    int codCompletar = leerEntero(sc, "Ingrese el codigo de la tarea a marcar como completada: ");
                    Tarea tareaCompletada = listaPendientes.buscar(codCompletar);
                    if (tareaCompletada != null) {
                        listaPendientes.eliminar(codCompletar);
                        listaPendientes.sincronizarColaPrioridad(colaPrioridad);
                        tareaCompletada.estado = "Completada";
                        pilaCompletadas.push(tareaCompletada);
                        System.out.println("Tarea marcada como completada.");
                    } else {
                        System.out.println("Tarea no encontrada.");
                    }
                    break;

                case 4:
                    if (listaPendientes.estaVacia()) {
                        System.out.println("No hay tareas pendientes para eliminar.");
                        break;
                    }
                    int codEliminar = leerEntero(sc, "Ingrese el codigo de la tarea a eliminar: ");
                    if (listaPendientes.eliminar(codEliminar)) {
                        listaPendientes.sincronizarColaPrioridad(colaPrioridad);
                        System.out.println("Tarea eliminada.");
                    } else {
                        System.out.println("Tarea no encontrada.");
                    }
                    break;

                case 5:
                    System.out.println("\n--- TAREAS PENDIENTES ---");
                    listaPendientes.mostrar();
                    break;

                case 6:
                    System.out.println("\n--- TAREAS COMPLETADAS ---");
                    if (pilaCompletadas.isEmpty()) {
                        System.out.println("No hay tareas completadas.");
                    } else {
                        for (Tarea t : pilaCompletadas) {
                            t.mostrar();
                        }
                    }
                    break;

                case 7:
                    if (listaPendientes.estaVacia()) {
                        System.out.println("No hay tareas pendientes para ordenar.");
                    } else {
                        listaPendientes.ordenarPorPrioridad();
                        System.out.println("\n--- TAREAS ORDENADAS POR PRIORIDAD ---");
                        listaPendientes.mostrar();
                    }
                    break;

                case 8:
                    if (listaPendientes.estaVacia()) {
                        System.out.println("No hay tareas pendientes para ordenar.");
                    } else {
                        listaPendientes.ordenarPorFecha();
                        System.out.println("\n--- TAREAS ORDENADAS POR FECHA ---");
                        listaPendientes.mostrar();
                    }
                    break;

                case 0:
                    System.out.println("Sistema finalizado.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }
        } while (opcion != 0);

        sc.close();
    }

    private static int leerEntero(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.print("Ingrese un numero valido: ");
            sc.nextLine();
        }
        int numero = sc.nextInt();
        sc.nextLine();
        return numero;
    }

    private static String leerFecha(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String fecha = sc.nextLine();
            String[] partes = fecha.replace("-", "/").split("/");
            if (partes.length == 3 &&
                partes[0].matches("\\d+") &&
                partes[1].matches("\\d+") &&
                partes[2].matches("\\d+")) {
                int dia = Integer.parseInt(partes[0]);
                int mes = Integer.parseInt(partes[1]);
                int anio = Integer.parseInt(partes[2]);
                if (dia >= 1 && dia <= 31 && mes >= 1 && mes <= 12 && anio >= 1000) {
                    return fecha;
                }
            }
            System.out.println("Fecha invalida. Ingrese dia/mes/anio (ej. 12/09/2026).");
        }
    }
}
