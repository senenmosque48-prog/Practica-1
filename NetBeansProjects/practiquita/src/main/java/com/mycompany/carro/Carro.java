
package com.mycompany.Carro;


   public class Carro {
       String marca;
       String auto;
       private String modelo;
       private String potencia;
       
       
            public Carro (String marca, String auto) {
            this.marca = "v1350";
            this.auto = "chevoletttt";
            
        }
           
      
        
        public void setMotor(String modelo, String potencia){
            this.modelo = modelo;
            this.potencia = potencia;
        
        
        }
        
        
        
        
        
        
        
        
        
        
        
        public class Motor {
    private String modelo;
    private String potencia;
       
    public  Motor(String modelo,String potencia){
        this.modelo = modelo;
        this.potencia = potencia;
    }
    public  String getmodelo(){
    return modelo;
    }
    
    public String getpotencia(){
        return potencia;
    }
    


 
    
        public void setmostrar(){ 
        System.out.println("marca" + marca);
        System.out.println("auto "+auto);
        System.out.println("motor" +modelo );
        System.out.println("potencia "+potencia);
          
        }
        
        
        }    
        
        
        
        
   }
   
