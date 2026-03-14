
package calculodearea;

import java.util.Scanner;


public class CalculoDeArea {

    public static void main(String[] args) {
        
        Scanner n = new Scanner(System.in);
        
        
        int a=0;
        int b=0;
        
        double area;
        
        
        System.out.println("calcular el area de un triangulo\n");


        System.out.print("digite la base del triangulo: ");

        a = n.nextInt();
        
        
        System.out.print("digite la altura del triangulo:");
        b = n.nextInt();
        
        area = a * b /2;
        
        
        System.out.println("el area de un tringulo es: "+area);
        
        
      
        
    }
    
}
