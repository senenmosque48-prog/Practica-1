/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.composicion.composicion;

public class nequi {
    private claseBanco cuenta;
    
    public nequi(claseBanco cuenta) {
        this.cuenta = cuenta;
    }
    
    public void retiro(double cantidad){
        
        if (cantidad > cuenta.getSaldo().getMonto()){
        
            System.out.println("el saldo es insuficiente, intente sacar una cantidad acorde a su color de piel");
            
        }else{
            
            double nuevo_saldo = cuenta.getSaldo().getMonto()- cantidad;
            cuenta.getSaldo().setMonto(nuevo_saldo);
            
            System.out.println("has sacadon "+cantidad+" en nequi, te queda "+nuevo_saldo+" en tu saldo");
        }
    
    
    }
    
    
    
}


