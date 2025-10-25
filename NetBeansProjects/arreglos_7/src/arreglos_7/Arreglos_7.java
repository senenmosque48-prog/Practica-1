/*Crear un programa que lea por teclado una tabla de 10 números enteros y desplace
N posiciones en el arreglo (N es digitado por el usuario)
*/
package arreglos_7;

import java.util.Scanner;

public class Arreglos_7 {

    public static void main(String[] args) {
        Scanner ea = new Scanner(System.in);
        
        int numeros[] = new int[5];
        
        int n, desplazo;
        
        System.out.println("Llenar el arrglo");
        for (int i=0; i<5; i++){
            System.out.print("Digite el "+(i+1)+" arreglo: ");
            numeros[i] = ea.nextInt();
             
            
        }
        
        n = numeros[4];//se guarda los numeros del arreglo
        
        System.out.print("Digite las veces que desea desplazar: ");
        desplazo = ea.nextInt();
         for (int i =desplazo; i>0; i--) {
             
             for (int j =3; j>=0; j--){
                 numeros [j+1] = numeros[j];
             }
             
         numeros[0] = n;
         n = numeros[4];
        
        }
         
        System.out.println("fila desplazada");
        for (int i:numeros){
            System.out.println(i+" ");
        }
        
            
    }
    
}
