
package Ejercicio_1;

import java.util.Scanner;

    public class Ejercicio_1 {


    public static void main(String[] args) {        
        Scanner entrada = new Scanner(System.in);
        
        float num1, num2, num3, suma;
        
        System.out.println("digite 3 numeros");
        num1 = entrada.nextFloat();
        num2 = entrada.nextFloat();
        num3 = entrada.nextFloat();
        
        // guardar los numeros en una variable
        suma = num1 + num2 + num3; // aqui se guarda y se resuelve las 3 variable
        
        
        System.out.println("\nla suma es "+suma);
        
        
    }
    
}
