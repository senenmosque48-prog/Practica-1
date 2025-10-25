/*Leer por teclado una serie de 10 números enteros. La aplicación
debe indicarnos si los números están ordenados de forma creciente,
decreciente, o si están desordenados.
 */
package arreglos_5;

import java.util.Scanner;

public class Arreglos_5 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int arreglo[] = new int[10];//creamos el arreglo de 10 elementos enteros
        boolean creciente = false, decreciente = false;

        System.out.println("Llenar el arreglo\n");
        for (int i = 0; i < 10; i++) {
            System.out.print((i + 1) + ". Digite un numero: ");
            arreglo[i] = entrada.nextInt();
        }

        for (int i = 0; i < 9; i++) {

            if (arreglo[i] < arreglo[i + 1]) {//si están en forma creciente 1-2-3-4-5 etc
                creciente = true;
            }

            if (arreglo[i] > arreglo[i + 1]) {//si están en forma decreciente 5-4-3-2-1
                decreciente = true;
            }

        }

        if (creciente == true && decreciente == false) {
            System.out.println("\nEl arreglo es creciente");
        } else if (creciente == false && decreciente == true) {
            System.out.println("\nEl arreglo es decreciente");
        } else if (creciente == true && decreciente == true) {
            System.out.println("\nEl arreglo esta desordenado");
        } else if (creciente == false && decreciente == false) {
            System.out.println("\nLos numeros son iguales");

        }

    }

}
