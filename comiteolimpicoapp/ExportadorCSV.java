/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.comiteolimpicoapp;

import java.io.FileWriter;
import java.io.IOException;

public class ExportadorCSV {
   public static void exportar(Atleta atleta) throws IOException{
       try(FileWriter writer = new FileWriter(atleta.getNombre() + "_Reporte.csv")){
           writer.write("Fecha,Tipo,Marca\n");
           for (Entrenamiento e : atleta.getEntrenamientos()){
               writer.write(String.format("%s,%s,%.2f\n", e.getFecha(), e.getTipo(), e.getMarca()));
           }
       }
   }
}
