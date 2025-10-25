/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.composicion.composicion;

/**
 *
 * @author LENOVO
 */
public class saldoPersona {

    private double monto;
    private Persona_1 persona;

    public saldoPersona(double monto, Persona_1 persona) {

        this.monto = monto;
        this.persona = persona;

    }

    public double getMonto() {

        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public Persona_1 getPersona() {
        return persona;
    }

}
