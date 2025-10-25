/*Leer por teclado dos tablas de 10 números enteros y
mezclarlas en una tercera de la forma: 1° de A, el 1° de B, el 2° de A,
el 2° de B, etc
*/
package arreglos_4;

import java.util.Scanner;

public class Arreglos_4 {

    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int a[], b[], c[];
        
        a= new int [10];//arreglo A con 10 elementos
        b= new int [10];//arreglo B con 10 elementos
        c=new int [20];//20 elementos para almacenar el arreglo A y B
        
        
        
        
        //pedimos el arreglo A
        
        System.out.println("Digite el primer arreglo: ");
      
        for(int i=0; i<10; i++){
            System.out.print((i+1)+" Digite un numero:");
            a[i]=entrada.nextInt();
        
        }
        
        //pedimos el arreglo B
        System.out.println("\nDigite el segundo arreglo: ");
        for(int i=0 ;i<10; i++){
            System.out.print((i+1)+" Digite un numero: ");
            b[i]=entrada.nextInt();
            
        }
        //ahora, se mezcla los dos arreglos A y B
        //utilizamos el iterador i para a y b
        //y el iterador para el arreglo c
        int j=0;
        for(int i=0; i<10; i++){
            
            c[j] = a[i];//primer elemento de a 1°A despues 2°A
            j++;  
            c[j]=b[i];//primer elemento de b 1°B despues 2°B
            j++;
        
    }
        System.out.print("\nEl arreglo es: ");
        for(int i=0; i<20; i++){
            System.out.print(c[i]+" ");
    }
        System.out.println();
        
        
        
        
    }
    
}
