/*Crear un programa que lea por teclado una tabla de 10 números enteros y la desplace
una posición hacia abajo: el primero pasa a ser el segundo, el segundo pasa a ser el tercero
y así sucesivamente. El ultimo pasa a ser el primero.
*/
package arreglos_6;

import java.util.Scanner;

public class Arreglos_6 {

   
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        int arreglo[];
        int ultimo;
        
        arreglo= new int[10];//se crea el arreglo de los 10 elementos
        
        
        System.out.print("llenar el arreglo\n");
        for(int i=0; i<9; i++){
            System.out.println((i+1)+".Digite un numero");
            arreglo[ i ] = entrada.nextInt();
            
        }
        
        ultimo = arreglo[9];// se guarda el ultimo elemento del arreglo
        
        for(int i=8; i>=0; i--){//avanzar una posicion abajo en el arreglo
            arreglo[i+1]=arreglo[i];
        }
        
        
        arreglo[0]=ultimo;// se pone como el ultimo elemento como primero
        
        System.out.println("\nEl nuevo arreglo es :");
        for(int i=0; i<10; i++){
            
            System.out.println((i+1)+". Numero: "+arreglo[i]);
        }
        
        
        
    }
    
}
