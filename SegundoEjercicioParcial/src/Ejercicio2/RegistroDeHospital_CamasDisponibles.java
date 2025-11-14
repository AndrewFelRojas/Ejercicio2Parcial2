package Ejercicio2;

import java.util.Scanner;


/**
 * programa que gestiona el registro de camas disponibles en un hospital con 3 pisos y 6 habitaciones por piso.
 * Permite ingresar el estado de las camas (0=disponible, 1=ocupada), mostrar un mapa visual de las camas,
 * calcular estadísticas de disponibilidad, buscar el estado de una cama específica y actualizar el estado de una cama.
 * El programa utiliza una matriz para representar el estado de las camas.
 * para el segundo ejercicio del parcial 2 de programación 1
 * @author andres
 * @version 1.0
 * @since 2025
 * 
 */
public class RegistroDeHospital_CamasDisponibles {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[][] hospital = new int[3][6];// 3 pisos, 6 habitaciones cada uno
		do {
			System.out.println("\n=== SISTEMA DE GESTIÓN DE CAMAS DEL HOSPITAL ===");
			System.out.println("1. Ingresar estado de camas");
			System.out.println("2. Mostrar mapa de camas");
			System.out.println("3. Calcular estadísticas de camas");
			System.out.println("4. Buscar estado de una cama");
			System.out.println("5. Actualizar estado de una cama");
			System.out.println("6. Salir");
			int opcion = sc.nextInt();
			switch (opcion) {
			case 1:
				// Ingresar estado de camas
				System.out.println("=== INGRESO DE INFORMACIÓN DE CAMAS ===");
				for (int i = 0; i < hospital.length; i++) {
					System.out.printf("--- Piso %d ---\n", i + 1);
					for (int j = 0; j < hospital[i].length; j++) {
						System.out.printf("Habitación %d: ", j + 1);
						hospital[i][j] = sc.nextInt();
					}
				}
				break;
			case 2:
				// Mostrar mapa de camas(llenar la matriz con 0 y 1 primero para definir un estado inicial de las camas)
				System.out.println("=== MAPA DE CAMAS ===");
				System.out.println("✔ = Disponible ✖ = Ocupada");
				for (int i = 0; i < hospital.length; i++) {
					System.out.printf("Piso %d: ", i + 1);
					for (int j = 0; j < hospital[i].length; j++) {
						if (hospital[i][j] == 0) {
							System.out.print("✔ ");
						} else {
							System.out.print("✖ ");
						}
					}
					System.out.println();
				}
				break;
			case 3:
				// Calcular estadísticas de camas(total disponibles, ocupadas por piso, piso con mayor disponibilidad)
				int totalDisponibles = 0;
				int pisoMayorDisponibilidad = 0;
				int maxDisponibles = -1;
				for (int i = 0; i < hospital.length; i++) {
					int disponiblesPiso = 0;
					for (int j = 0; j < hospital[i].length; j++) {
						if (hospital[i][j] == 0) {
							totalDisponibles++;
							disponiblesPiso++;
						}
					}
					System.out.printf("Piso %d tiene %d camas ocupadas.\n", i + 1,
							hospital[i].length - disponiblesPiso);
					if (disponiblesPiso > maxDisponibles) {
						maxDisponibles = disponiblesPiso;
						pisoMayorDisponibilidad = i + 1;
					}
				}
				System.out.printf("Total de camas disponibles en el hospital: %d\n", totalDisponibles);
				System.out.printf("Piso con mayor disponibilidad: Piso %d\n", pisoMayorDisponibilidad);
				break;
			case 4:
				// Buscar estado de una cama(ingresar piso y habitación)
				System.out.println("=== BÚSQUEDA DE CAMA ===");
				System.out.print("Ingrese el piso (1-3): ");
				int pisoBuscar = sc.nextInt() - 1;
				System.out.print("Ingrese la habitación (1-6): ");
				int habitacionBuscar = sc.nextInt() - 1;
				if (hospital[pisoBuscar][habitacionBuscar] == 0) {
					System.out.println("Resultado: La cama está ✔ DISPONIBLE");
				} else {
					System.out.println("Resultado: La cama está ✖ OCUPADA");
				}
				break;
			case 5:
				// Actualizar estado de una cama(ingresar piso, habitación y nuevo estado)
				System.out.println("=== ACTUALIZAR CAMA ===");
				System.out.print("Ingrese el piso (1-3): ");
				int pisoActualizar = sc.nextInt() - 1;
				System.out.print("Ingrese la habitación (1-6): ");
				int habitacionActualizar = sc.nextInt() - 1;
				System.out.print("Ingrese nueva ocupación (0=Disponible, 1=Ocupada): ");
				int nuevoEstado = sc.nextInt();
				hospital[pisoActualizar][habitacionActualizar] = nuevoEstado;
				System.out.println("Actualizado correctamente.");
				System.out.printf("Nuevo estado: Piso %d → ", pisoActualizar + 1);
				for (int j = 0; j < hospital[pisoActualizar].length; j++) {
					if (hospital[pisoActualizar][j] == 0) {
						System.out.print("✔ ");
					} else {
						System.out.print("✖ ");
					}
				}
				System.out.println();
				break;
			case 6:
				// Salir del sistema
				System.out.println("Saliendo del sistemai...");
				break;
				default:
					System.out.println("Opción no válida. Intente de nuevo.");
					break;
			}
		} while (true);
	}
}
