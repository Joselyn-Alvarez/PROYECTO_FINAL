/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.comiteolimpicoapp;

import java.time.LocalDate;
        
public class Entrenamiento {
    private LocalDate fecha; 
    private String tipo;
    private double marca; 
    
    public Entrenamiento(LocalDate fecha, String tipo, double marca) {
        this.fecha = fecha; 
        this.tipo = tipo;
        this.marca = marca;
    }
    
    public LocalDate getFecha() { return fecha; }
    public String getTipo() { return tipo; }
    public double getMarca() { return marca; }
}