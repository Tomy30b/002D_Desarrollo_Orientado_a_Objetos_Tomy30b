public class Character{

    private String name;
    private int hit_points;
    int magic_points;
    boolean is_ally;
    private int age;
    public String atacar;



   public void validarNombre(String name){

    switch (name) {
        case "caca":
            System.out.println("Nombre inapropiado");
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

public void validadHP(int hit_points){

    if (hit_points < 0){
        System.out.println("Ingrese una vida mayor o igual a 0");
    }else{
        this.hit_points = hit_points;
    }
}

public int mostrarHP(){

    return this.hit_points;
}
    

}