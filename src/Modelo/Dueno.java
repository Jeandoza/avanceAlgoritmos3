/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Dueno {
    private String dni; // Debe ser String obligatoriamente
    private String nombre;

    public Dueno(String dni, String nombre) {
        this.dni = dni;
        this.nombre = nombre;
    }

    public String getDni() {
        return this.dni; // Retorna la cadena limpia
    }

    public String getNombre() {
        return this.nombre;
    }
}


