/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Carro;

/**
 *
 * @author LENOVO
 */
public class Carro {
    public String marca;
    public String auto;
    private Motor motor;
    
    public Carro(String marca, String auto, Motor motor) {
        this.marca = marca; 
        this.auto = marca;        
        this.motor = motor;
       
    }
    
   

    public String getMarca() {
        return marca;
    }
    public String getAuto() {
        return auto;
    }

    public void setmostrar() {
        
       
        System.out.println("marca" +marca);
        System.out.println("auto "+auto);
        System.out.println("motor"+motor );
        System.out.println("potencia");
        
    }
    
    public static void main(String [] args){
        
        
       
        
    }
    
    
    
}

    
    
    
    
    
    
    
    
    
    
    
    
    
    

