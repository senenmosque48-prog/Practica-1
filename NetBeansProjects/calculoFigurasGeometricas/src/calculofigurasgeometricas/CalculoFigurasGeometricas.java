package calculofigurasgeometricas;
//un programa que calcule las figuras geometricas que elijas

import java.util.Scanner;

public class CalculoFigurasGeometricas {

    public static void main(String[] args) {
        Scanner ea = new Scanner(System.in);

        int opcion = 0;
        double num1, num2, area = 0;

        System.out.println("En la siguiente casilla ponga un numero que esta asignado en las figura geometrica\n"
                + "1.cuadrado\n"
                + "2.rectangulo\n"
                + "3.circulo\n"
                + "4.triangulo");
        opcion = ea.nextInt();

        /*aui se aplica una condicional que dependiendo del numero que digite sale un mensaje diferente
        y sale una opcion diferente*/
        //cual es la esposa de llanto? pues llanto jaja ke kreisi
        switch (opcion) {

            case 1:
                System.out.print("Digite el lado del cuadrado: ");
                num1 = ea.nextDouble();
                area = num1 * num1;
                System.out.println("El area del cuadrado es: " + area);
                break;

            case 2:
                System.out.print("Digite la base del rectangulo: ");
                num1 = ea.nextDouble();
                System.out.print("Digite La altura del rectangulo: ");
                num2 = ea.nextDouble();
                area = num1 * num2;
                System.out.println("El area del rectangulo es: " + area);
                break;

            case 3:
                System.out.print("Digite el radio del circulo: ");
                num1 = ea.nextDouble();
                area = Math.PI * (num1 * num1);
                System.out.println("El area del circulo es: " + area);

                break;

            case 4:
                System.out.print("Digite la base del triangulo: ");
                num1 = ea.nextDouble();
                System.out.print("Digite la altura del triangulo: ");
                num2 = ea.nextDouble();
                area = (num1 * num2) / 2;
                System.out.println("El area del triangulo es: " + area);
                break;
            /*en caso de que el usuario eliga una opcion que no esta en la condicion...  tu ya sabe mano
             */

            default:
                System.out.println("El numero puesto no esta en la lista, intentelo otra vez");

        }
        //aqui termina eta vaina, se acabo

        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        //por que miras abajo?. no hay nada 
    }

}
