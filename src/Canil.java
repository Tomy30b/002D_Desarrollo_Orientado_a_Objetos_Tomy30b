public class Canil {

    public static void main(String[] args) {
       System.out.println("***Bienvenidos a canil***");
       System.out.println("Gracias por su visita");

       Perro perro_de_tomy = new Perro();

       perro_de_tomy.nombre = "Porky";
       perro_de_tomy.edad = 5;
       perro_de_tomy.peso = 10.3;
       perro_de_tomy.Tiene_vacuna = true;

       if (perro_de_tomy.edad > 2 ){
        System.out.println("Porky tiene mas de 2 años");





       }else {
        System.out.println("Porky tiene menos de 2 años");
       }
       if (perro_de_tomy.peso > 20) {

        System.out.println("Porky tiene mas de 20 kilogramos de peso" + perro_de_tomy.peso);

       }else {
        System.out.println("Porky tiene menos que 20 kilogramos de peso" + perro_de_tomy.peso);
       }
       if (perro_de_tomy.Tiene_vacuna == true){

        System.out.println("Puede entrar al Canil");

      }else{

        System.out.println("No puede entrar Al Canil");
    }
    } 
}


 