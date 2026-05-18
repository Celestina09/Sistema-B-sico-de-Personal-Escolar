/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.persona;

/**
 *
 * @author celestina
 */

public class Main {

  public static void main(String[] args) {

      
  Estudiante est1 = new Estudiante("Celestina Silva",20,"SIAC2005138","TICS",2);

  Docente doc1 = new Docente("Carlos Perez",40," CAPE850101 ","Programación",1500);

  Administrativo admin1 = new Administrativo("Laura Gomez",35,"LAGO890212 ","Recursos Humanos",
                "Coordinadora");

      
        System.out.println("=== DATOS DEL ESTUDIANTE ===");
        est1.mostrarDatosEstudiante();

        System.out.println();

        
        System.out.println("=== DATOS DEL DOCENTE ===");
        doc1.mostrarDatosDocente();

        System.out.println();

        
       System.out.println("=== DATOS DEL ADMINISTRATIVO ===");
        admin1.mostrarDatosAdministrativo();
    }
}