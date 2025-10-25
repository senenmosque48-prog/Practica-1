/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.composicion.composicion;

/**
 *
 * @author LENOVO
 */
public class Persona_1 {

    private String nombre;
    private String IDPersona;
    private int edad;

    public Persona_1(String nombre) {

        this.IDPersona = "13134233";
        this.edad = 28;
        this.nombre = nombre;
    }

    public String setmostrarinfo() {
        {

            return "nombre\n :" + nombre + " ID:\n " + IDPersona + "edad de :" + nombre + " \n" + edad;

        }

    }

    public String getnombre() {
        return nombre;
    }

}
