/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

/**
 *
 * @author pavex
 */
public class Platillo {
    
    private int id;
    String nombre;

    public Platillo(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }
    
    public Platillo(Platillo platillo) {
        this.id = platillo.id;
        this.nombre = platillo.nombre;
    }
    
    @Override
    public String toString() {
        return nombre;
    }

    public int getId() {
        return id;
    }
    
    
}
