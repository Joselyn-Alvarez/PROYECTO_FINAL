/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.comiteolimpicoapp;

public class PlanillaFinanciera {
   
    private static final double PAGO_POR_ENTRENAMIENTO = 50.0;
    private static final double BONO_EXTRANJERO = 100.0;
    private static final double BONO_MEJOR_MARCA = 75.0;
    
    public static double calcularPago(Atleta atleta) {
        double total = 0;
        double mejorMarca = atleta.mejorMarca();
        
        for(Entrenamiento e : atleta.getEntrenamientos()){
            total += PAGO_POR_ENTRENAMIENTO;
            
            if(e.getTipo().toLowerCase().contains("extranjero")){
            total += BONO_EXTRANJERO;
        }
            if (e.getMarca() < mejorMarca){
                total += BONO_MEJOR_MARCA;
            }
        }
        return total;
    }
}
