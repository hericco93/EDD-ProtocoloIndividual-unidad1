package org.example;

import java.util.Scanner;

public class ControlTurnosPeluqueria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Arreglo de horarios disponibles durante la jornada
        String[] horarios = {
                "08:00 AM", "09:00 AM", "10:00 AM", "11:00 AM",
                "02:00 PM", "03:00 PM", "04:00 PM", "05:00 PM"
        };

        // Arreglo paralelo para guardar el nombre del cliente (null = horario libre)
        String[] citas = new String[horarios.length];

        int opcion;
        do {
            System.out.println("\n=== CONTROL DE TURNOS - PELUQUERÍA ===");
            System.out.println("1. Ver horarios libres");
            System.out.println("2. Ver horarios ocupados");
            System.out.println("3. Ver todos los horarios (estado general)");
            System.out.println("4. Registrar una cita");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el salto de línea

            switch (opcion) {
                case 1:
                    mostrarHorariosLibres(horarios, citas);
                    break;
                case 2:
                    mostrarHorariosOcupados(horarios, citas);
                    break;
                case 3:
                    mostrarTodosLosHorarios(horarios, citas);
                    break;
                case 4:
                    registrarCita(horarios, citas, scanner);
                    break;
                case 5:
                    System.out.println("Saliendo del sistema de turnos...");
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        } while (opcion != 5);

        scanner.close();
    }

    public static void mostrarHorariosLibres(String[] horarios, String[] citas) {
        System.out.println("\n--- Horarios Libres ---");
        boolean hayLibres = false;
        for (int i = 0; i < horarios.length; i++) {
            if (citas[i] == null) {
                System.out.println("[" + (i + 1) + "] " + horarios[i] + " - LIBRE");
                hayLibres = true;
            }
        }
        if (!hayLibres) {
            System.out.println("No hay horarios disponibles en este momento.");
        }
    }

    public static void mostrarHorariosOcupados(String[] horarios, String[] citas) {
        System.out.println("\n--- Horarios Ocupados ---");
        boolean hayOcupados = false;
        for (int i = 0; i < horarios.length; i++) {
            if (citas[i] != null) {
                System.out.println("[" + (i + 1) + "] " + horarios[i] + " - OCUPADO (Cliente: " + citas[i] + ")");
                hayOcupados = true;
            }
        }
        if (!hayOcupados) {
            System.out.println("Aún no hay citas registradas.");
        }
    }

    public static void mostrarTodosLosHorarios(String[] horarios, String[] citas) {
        System.out.println("\n--- Estado General de Turnos ---");
        for (int i = 0; i < horarios.length; i++) {
            String estado = (citas[i] == null) ? "LIBRE" : "OCUPADO (Cliente: " + citas[i] + ")";
            System.out.println("[" + (i + 1) + "] " + horarios[i] + " -> " + estado);
        }
    }

    public static void registrarCita(String[] horarios, String[] citas, Scanner scanner) {
        mostrarHorariosLibres(horarios, citas);
        System.out.print("\nIngresa el número del horario que deseas reservar (1-" + horarios.length + "): ");
        int seleccion = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        if (seleccion < 1 || seleccion > horarios.length) {
            System.out.println("Número de horario inválido.");
            return;
        }

        int indice = seleccion - 1;
        if (citas[indice] != null) {
            System.out.println("Ese horario ya está ocupado por " + citas[indice] + ". Elige otro.");
            return;
        }

        System.out.print("Ingresa el nombre del cliente: ");
        String nombreCliente = scanner.nextLine().trim();

        if (nombreCliente.isEmpty()) {
            System.out.println("El nombre del cliente no puede estar vacío.");
            return;
        }

        citas[indice] = nombreCliente;
        System.out.println("Cita registrada con éxito para " + nombreCliente + " a las " + horarios[indice] + ".");
    }
}