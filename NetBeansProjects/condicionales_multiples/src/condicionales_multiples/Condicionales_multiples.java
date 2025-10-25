
/*swith(dato){

case:1 instruccional1;
      break;
case2:instrucional2;
     break;

case n: instruccionaln;
     break;
default: CasoContrario;
     break;
}


*/
package condicionales_multiples;

import javax.swing.JOptionPane;

public class Condicionales_multiples {

    public static void main(String[] args) {
        int dato;
        
        dato = Integer.parseInt(JOptionPane.showInputDialog("digite un numero entre 1-5:"));
        
        switch(dato){
            case 1: JOptionPane.showMessageDialog(null, "es el numero 1");
            break;
            
            case 2: JOptionPane.showMessageDialog(null, "es el numero 2");
            break;
            
            case 3: JOptionPane.showMessageDialog(null, "es el numero 3");
            break;
            
            case 4: JOptionPane.showMessageDialog(null, "es el numero 4");
            break;
            
            case 5: JOptionPane.showMessageDialog(null, "es el numero 5");
            break;
            
            default: JOptionPane.showMessageDialog(null, "el numero no esta en el rango entre el 1 y 5");
            
            
        }
        
      

    }
    
}
