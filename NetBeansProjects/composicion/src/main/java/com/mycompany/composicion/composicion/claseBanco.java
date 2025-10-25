/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.composicion.composicion;

import java.util.Scanner;

public class claseBanco {

    private Persona_1 persona;
    private String cuentaID;
    private saldoPersona saldo;

    public claseBanco(String cuentaID, saldoPersona saldo, Persona_1 persona) {

        this.cuentaID = cuentaID;
        this.persona = persona;
        this.saldo = saldo;
        

    }

    private Persona_1 getpersona() {
        return persona;

    }

    saldoPersona getSaldo() {
        return saldo;
    }

    public String getcuentaID() {
        return cuentaID;
    }

  }
