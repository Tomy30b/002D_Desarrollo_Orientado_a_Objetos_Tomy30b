public class Instagram {
   
    public static void main(String[] args) {
        System.out.println("¡¡**INICIANDO SISTEMA**!!");
        CrearPublicacion();
        
    }
    static void CrearPublicacion(){

        Publicacion publicacion_sebita = new Publicacion("5","sebita1234");
        
        
        System.out.println(publicacion_sebita.getAutor());
        System.out.println(publicacion_sebita.PublicarLike());
    }   
}