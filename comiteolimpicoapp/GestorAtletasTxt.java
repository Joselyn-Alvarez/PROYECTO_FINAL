/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.comiteolimpicoapp;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class GestorAtletasTxt {
    private List<Atleta> atletas = new ArrayList<>();
    private final String archivo = "atletas.txt";

    public void registrarAtleta(Atleta a) {
        atletas.add(a);
    }

    public Atleta buscarAtleta(String nombre) {
        return atletas.stream()
            .filter(a -> a.getNombre().equalsIgnoreCase(nombre))
            .findFirst().orElse(null);
    }

    public void guardar() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
            for (Atleta a : atletas) {
                StringBuilder linea = new StringBuilder();
                linea.append(a.getNombre()).append("|")
                     .append(a.getEdad()).append("|")
                     .append(a.getDisciplina()).append("|")
                     .append(a.getDepartamento()).append("|");

                for (Entrenamiento e : a.getEntrenamientos()) {
                    linea.append(e.getFecha()).append(",")
                         .append(e.getTipo()).append(",")
                         .append(e.getMarca()).append(";");
                }

                writer.write(linea.toString());
                writer.newLine();
            }
        }
    }

    public void cargar() throws IOException {
        File file = new File(archivo);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] partes = linea.split("\\|");
                if (partes.length < 4) continue;

                Atleta atleta = new Atleta(partes[0],
                                           Integer.parseInt(partes[1]),
                                           partes[2],
                                           partes[3]);

                if (partes.length > 4 && !partes[4].isEmpty()) {
                    String[] entrenamientos = partes[4].split(";");
                    for (String e : entrenamientos) {
                        String[] datos = e.split(",");
                        if (datos.length == 3) {
                            try {
                                LocalDate fecha = LocalDate.parse(datos[0]);
                                String tipo = datos[1];
                                double marca = Double.parseDouble(datos[2]);
                                atleta.agregarEntrenamiento(new Entrenamiento(fecha, tipo, marca));
                            } catch (Exception ex) {
                                System.out.println("Entrenamiento inválido: " + e);
                            }
                        }
                    }
                }

                atletas.add(atleta);
            }
        }
    }
    public List<Atleta> getAtletas() {
        return atletas;
    }
}