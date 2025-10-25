/*1:Leer números hasta que se introduzca un 0. Para cada uno indicar si es par
o impar

2:Pedir números hasta que se teclee uno negativo, y mostrar cuántos números
se han introducido

*/

package numeros_pares_e_impares;

import javax.swing.JOptionPane;


public class Numeros_pares_e_impares {

    
    public static void main(String[] args) {
        /*
        int numero;
        numero = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero par o impar"));
        
       while (numero !=0){//mientras el numero sea distinto de 0
           if (numero%2 ==0){
               System.out.println("El numero "+numero+" es par");
               
           }else{
               System.out.println("El nmero "+numero+" es impar");
           
           }
       numero = Integer.parseInt(JOptionPane.showInputDialog("Digite otro numero"));    
           
       
       
       }
        */
        
        int numero = 0, acumulado = 0;
        
        numero = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero"));
        
        while(numero >=0){
            
            JOptionPane.showMessageDialog(null, "ha ingresado el numero "+numero);
            acumulado++;
            
            numero = Integer.parseInt(JOptionPane.showInputDialog("Digite otro numero"));
            
            
         
        }
        JOptionPane.showMessageDialog(null, "Numeros ingresados "+acumulado);

        
        
        
        
    }
    
}
