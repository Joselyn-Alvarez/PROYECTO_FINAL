/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atleta;

import java.util.ArrayList;
import java.util.List;

public class Atleta {
    private String nombre; 
    private int edad;
    private String disciplina;
    private String departamento;
    private List<Entrenamiento> entrenamientos = new ArrayList<>();
    
    public Atleta(String nombre, int edad, String disciplina, String departamento) {
        this.nombre = nombre;
        this.edad = edad;
        this.disciplina = disciplina; 
        this.departamento = departamento;   
    }
    
    public void agregarEntrenamiento(Entrenamiento e){
        entrenamientos.add(e);
    }
    
    public List<Entrenamiento> getEntrenamientos() {
        return entrenamientos;
    }
    
    public String getNombre() {return nombre; }
    public int getEdad() { return edad; }
    public String getDisciplina() { return disciplina; }
    public String getDepartamento() { return departamento; }
    
    public double promedioMarca() {
        return entrenamientos.stream().mapToDouble(Entrenamiento::getMarca).average().orElse(0);
    }
    public double mejorMarca(){
        return entrenamientos.stream().mapToDouble(Entrenamiento::getMarca).min().orElse(0);
    }
    
    public List<Entrenamiento> evolucionTempotal() {
        return entrenamientos.stream()
                .sorted((a, b) -> a.getFecha().compareTo(b.getFecha()))
                .toList();
    }
}