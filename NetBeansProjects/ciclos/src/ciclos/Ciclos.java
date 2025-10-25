/*
ciclos: while

while(condicional){
instrucciones // se evalua antes de ejecutar
}

ciclo:do while

do{
   instrucciones; // se ejecuta primero antes de evaluarlo

}while()condicional;

ciclos: for

for(inicializacion ; condicion ; aumento o decremento){
instrucciones
}





*/
package ciclos;

import java.util.Scanner;


public class Ciclos {

    
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner (System.in);
        int i=0, contador;
        System.out.println("digite la cantidad de terminos que quieres");
        contador = entrada.nextInt();
        
        do{
            System.out.println(i);
            i++;
        }while(i<=contador);
        
        
        /*
        Scanner entrada = new Scanner(System.in);
        int contador ;
        
        System.out.println("digite la cantidad de terminos");
        contador = entrada.nextInt();
        
        
        for(int i=2; i<=contador; i++){
            System.out.println(i);
        
        }
        */
        
        
        
    }
    
}
