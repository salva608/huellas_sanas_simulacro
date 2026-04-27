package org.huellas.view;

import org.huellas.controller.CitaController;
import org.huellas.model.Cita;
import org.huellas.model.Mascota;


import java.time.LocalDateTime;
import java.util.Scanner;

public class VistaConsola {

    private CitaController citaController = new CitaController();
    private Scanner scanner = new Scanner(System.in);

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n=== CLÍNICA HUELLAS SANAS ===");
            System.out.println("1. Registrar mascota y cita");
            System.out.println("2. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> registrarMascotaYCita();
                case 2 -> System.out.println("Hasta luego!");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 2);
    }

    private void registrarMascotaYCita() {
        System.out.println("\n-- Datos de la Mascota --");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Especie: ");
        String especie = scanner.nextLine();
        System.out.print("Raza: ");
        String raza = scanner.nextLine();

        Mascota mascota = new Mascota(0, nombre, especie, raza, 1);

        System.out.println("\n-- Datos de la Cita --");
        System.out.print("Motivo: ");
        String motivo = scanner.nextLine();
        System.out.print("ID del veterinario: ");
        int vetId = scanner.nextInt();
        scanner.nextLine();

        Cita cita = new Cita(vetId, 0, "PENDIENTE", motivo, LocalDateTime.now(), 0);

        citaController.registrarMascotaYCita(mascota, cita);
    }
}