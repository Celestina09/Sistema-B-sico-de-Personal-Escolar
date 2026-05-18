/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.persona;

/**
 *
 * @author celestina
 */
public class Persona {
    private String nombre;
    private int edad;
    private String curp;

   
    public Persona(String nombre, int edad, String curp) {
        this.nombre = nombre;
        this.edad = edad;
        this.curp = curp;
    }

    
    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("CURP: " + curp);
    }
}
