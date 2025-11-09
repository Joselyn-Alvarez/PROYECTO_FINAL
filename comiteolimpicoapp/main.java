/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.comiteolimpicoapp;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorAtletasTxt gestor = new GestorAtletasTxt();
        Scanner sc = new Scanner(System.in);

        try { gestor.cargar(); } catch (Exception e) { System.out.println("No se pudo cargar archivo."); }

        while (true) {
            System.out.println("\n--- Comité Olímpico Guatemalteco ---");
            System.out.println("1. Registrar nuevo atleta");
            System.out.println("2. Registrar entrenamiento");
            System.out.println("3. Ver historial de atleta");
            System.out.println("4. Calcular pago mensual");
            System.out.println("6. Exportar reporte CSV");
            System.out.println("7. Guardar y salir");
            System.out.print("Opción: ");
            int op = sc.nextInt(); sc.nextLine();

            switch (op) {
                case 1 -> {
                    System.out.print("Nombre: "); String nombre = sc.nextLine();
                    System.out.print("Edad: "); int edad = sc.nextInt(); sc.nextLine();
                    System.out.print("Disciplina: "); String disciplina = sc.nextLine();
                    System.out.print("Departamento: "); String depto = sc.nextLine();
                    gestor.registrarAtleta(new Atleta(nombre, edad, disciplina, depto));
                }
                case 2 -> {
                    System.out.print("Nombre del atleta: "); String nombre = sc.nextLine();
                    Atleta atleta = gestor.buscarAtleta(nombre);
                    if (atleta == null) { System.out.println("No encontrado."); break; }

                    System.out.print("Fecha (YYYY-MM-DD): "); LocalDate fecha = LocalDate.parse(sc.nextLine());
                    System.out.print("Tipo de entrenamiento: "); String tipo = sc.nextLine();
                    System.out.print("Marca-Progreso: ");
                    while (!sc.hasNextDouble()) {
                        System.out.println("Por favor ingresa un número válido.");
                        sc.next(); // descarta entrada inválida
                    }
                    double marca = sc.nextDouble(); sc.nextLine();

                    atleta.agregarEntrenamiento(new Entrenamiento(fecha, tipo, marca));
                }
                case 3 -> {
                    System.out.print("Nombre del atleta: "); String nombre = sc.nextLine();
                    Atleta atleta = gestor.buscarAtleta(nombre);
                    if (atleta == null) { System.out.println("No encontrado."); break; }

                    System.out.println("Entrenamientos:");
                    for (Entrenamiento e : atleta.evolucionTempotal()) {
                        System.out.printf("Fecha: %s | Tipo: %s | Marca: %.2f\n", e.getFecha(), e.getTipo(), e.getMarca());
                    }
                    System.out.printf("Promedio: %.2f | Mejor marca: %.2f\n",
                        atleta.promedioMarca(), atleta.mejorMarca());
                }
               
                case 4 -> {
                    System.out.println("Nombre del atleta: "); String nombre = sc.nextLine();
                    Atleta atleta = gestor.buscarAtleta(nombre);
                    if (atleta == null) { System.out.println("No se encuentra"); break; }
                    
                    double pago = PlanillaFinanciera.calcularPago(atleta);
                    System.out.printf("Pago mensual estimado Q%.2f\n", pago);
                    
                }
                case 5 -> {
                    try {
                        GestorAtletasJson.respaldar(gestor.getAtletas());
                        System.out.println("Respaldo JSON creado exitosamente.");
                    } catch (IOException e) {
                        System.out.println("Error al crear respaldo.");
                    }
                }
                case 6 -> {
                    System.out.print("Nombre del atleta: "); String nombre = sc.nextLine();
                    Atleta atleta = gestor.buscarAtleta(nombre);
                    if (atleta == null) { System.out.println("No encontrado."); break; }

                    try {
                        ExportadorCSV.exportar(atleta);
                        System.out.println("Reporte exportado exitosamente.");
                    } catch (IOException e) {
                        System.out.println("Error al exportar.");
                    }
                }
                case 7 -> {
                    try { gestor.guardar(); } catch (Exception e) { System.out.println("Error al guardar."); }
                    System.out.println("Datos guardados. ¡Hasta pronto!");
                    return;
                }
                default -> System.out.println("Opción inválida.");
            }
        }
    }
}