/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

/**
 *
 * @author pavex
 */
public class Alimento {
    private int id;
    String nombre;
    int cantidad;
    
    public Alimento(Alimento alimento) {
        this.id = alimento.id;
        this.nombre = alimento.nombre;
    }
    
    public Alimento(Alimento alimento, int cantidad) {
        this.id = alimento.id;
        this.nombre = alimento.nombre;
        this.cantidad = cantidad;
    }

    public Alimento(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }
    
    public Alimento(int id, int cantidad) {
        this.id = id;
        this.cantidad = cantidad;
    }
    
    @Override
    public String toString() {
        if (cantidad == 0) return nombre;
        else return nombre + " - " + cantidad;
    }

    public int getId() {
        return id;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getNombre() {
        return nombre;
    }
    
    public String getIdString() {
        return String.valueOf(this.id);
    }
    
    
    
    
    
}
