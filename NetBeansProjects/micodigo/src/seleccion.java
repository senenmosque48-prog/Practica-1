package  segundooo;


public class seleccion {
    
    String nombreDeEquipo;
    char grupo;
    boolean clasificaacuartos;
    
    void imprimirequipo(){
    System.out.println(nombreDeEquipo);
    System.out.println(grupo);
    System.out.println(clasificaacuartos);
    
    }
    public static void main(String[] args) {
       
       seleccion argentina = new seleccion();
       
       argentina.nombreDeEquipo = "argentina";
       argentina.grupo = 'c';
       argentina.clasificaacuartos  = true;
       
       argentina.imprimirequipo();
       
       //ahora el if, osea un condicional
       
       if (argentina.clasificaacuartos == true){
           System.out.println("clasifica");
       }
    }
}
