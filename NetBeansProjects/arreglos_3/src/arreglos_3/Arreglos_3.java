/*Leer 5 números por teclado, almacenamiento en un arreglo y a
continuación realizar la media de los números positivos, la media
de los los negativos y contar el número de ceros.
*/
package arreglos_3;

import java.util.Scanner;

public class Arreglos_3 {

    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        float numeros[] = new float[5];
        int  ceros=0, conteo_positivo=0, conteo_negativo=0;
        float suma_positivos=0, suma_negativo=0, media_positivo=0, media_negativo=0;
        
        
        System.out.println("Digite 5 números");
        for(int i=0; i<numeros.length; i++){
            System.out.print((i+1)+". Digite un número: ");
            numeros[i] = entrada.nextFloat();
            if(numeros[i]==0){
                ceros++;   
            
            }else if(numeros[i]>0){
                suma_positivos+=numeros[i];
                conteo_positivo++;
            }else{
                suma_negativo+=numeros[i];
                conteo_negativo++; 
            }
            
             
                
                
                
            }
             
             
            
      
            //media de los numeros positivos
            if(conteo_positivo==0){
                System.out.println("No se puede sacar la media de los numeros positivos");
           
            }else{
                
                media_positivo = suma_positivos / conteo_positivo;
                System.out.println("Media de los numeros positivos: "+media_positivo);
                
            }
            
            
          //media de los numeros negativos
          if(conteo_negativo==0){
              System.out.println("No se puede sacar la media de los numeros negativos");
          }else{
              
              media_negativo=suma_negativo/conteo_negativo;
              System.out.println("La media de los numeros negativos: "+media_negativo);
          
          }
          
          System.out.println("La cantidad de ceros: "+ceros);
         
            
            
    
    
        
        
    }
    
}
