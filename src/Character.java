public class Character{

    private String name;
    private int hit_points;
    int magic_points;
    boolean is_ally;
    private int age;



   public void validarNombre(String name){

    switch (name) {
        case value:
            
            break;
    
        default:
            break;
    }  
   
   }
       
    public String mostrar_nombre(){

        return this.name;
    
   }
   public void validaredad(int age){
    if (age < 0){
        System.out.println("debido a que ingresaste un numero menor a 0 se asigno automaticamente 0")
        this.age = 0;
    }else{
        this.age = age;
    }
    
   }

     

    

}