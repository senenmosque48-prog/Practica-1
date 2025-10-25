
package taller.de.practica;


public class tallerDePracticas{

//asociacion en codigo
public class audifonos {
    public String color;
    public String marca;
    public  String modelo;

        public audifonos(String color, String marca, String modelo) {
            this.color = color;
            this.marca = marca;
            this.modelo = modelo;
        }

    public void computador() {
       String color = "azul";
       String marca = "windows11";
       String modelo = "R4T";
                    
    }
    private void  persona(){
        String nombre = "adrian";
        int edad= 19;
        int id = 134050;  
    }
    
    public  void producirSonido(){
        
    }
    }
      
    //agregacion en codigo
    public class sala{
        
        
        public String baño = "ducha";
        public String sala = "muebles";
        public String cocina = "nevera";
        public String dormitorios = "cama";
       
    }      
    public class casa{
        
         public void cuartos() {
        String direcion = "cali";
        String color = "cualquier color ombe";
        float area = 16;
            
            list <sala> salas = null ;
           
            
           System.out.print(salas);
          
           
    }
   
    }
    
    //herencia en codigo
    public class vehiculos{
        public String marca;
        public int matriculo;
        public String modelo;
        public String color; 
        
    }
        public class moto{  
            int capacidadDeper;
            public void piezas(){
                String marca = "Honda";
                String matricula = "RF234";
                String modelo = "Deportivo";
                String color = "morado";
            }
            class SetcapacidadDeper{}
            class getCapacidadDepe{}
            
            }
        
        public class carro{
            int numAsientos;
            boolean bocina;
            public void piezas(){
                String marca = "llamaha";
                String matricula = "DOWN700";
                String modelo = "Deportivo";
                String color = "celeste";
            }
        }
            public class setNumAsientos{}
            public class setBocina{}
            public class getNumasientos{}
            public class getBocina{}
            
            
        
        
        
        
        
    
    
//codigo en composicion
    public class casa{
        public String baño;
        public String dormitorio;
        public String sala;
        public String cocina;
    
        
        public class casa(String baño, String dormitorio){
            this.baño = baño
            this.dormitorio = dormitorio
            
        } 
        public class areaDesignada{
            String baño = "lavado, tina, vater";
            String dormitorio = "cama, puerta, etc";    
    }
        
        public void mostrar (String baño, String dormitorio){ 
        }
    
    }
    
    
    
    

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
        
   
    

