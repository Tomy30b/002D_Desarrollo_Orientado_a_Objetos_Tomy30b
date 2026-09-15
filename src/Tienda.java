
import java.util.ArrayList;
import java.util.Scanner;

public class Tienda {
    static ArrayList<ProductoFisico> coleccion_juegos_fisicos = new ArrayList<>();
    static ArrayList<ProductoDigital> coleccion_juegos_digital = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        mostrarMenu();
        
    }

    static void mostrarMenu() {
        boolean mostrar_menu = true;

        while (mostrar_menu) {
            System.out.println("1. Registrar Producto");
            System.out.println("2. Listar Inventario");
            System.out.println("3. Buscar producto por nombre");
            System.out.println("4. Vender producto");
            System.out.println("5. Resumen del inventario");
            System.out.println("6. Salir");

            String opcionUsuario = sc.nextLine();

            switch (opcionUsuario) {
                case "1":
                    registrarProducto();
                    

                    break;
                case "2":
                    listarInventario();
                    
                    break;
                case "3":
                    BuscarProductosPorNombre();
                    break;
                case "4":
                    break;
                case "5":
                    break;
                case "6":
                    break;
                default:
                    break;
            }
        }
    }

    public static void registrarProducto() {

        boolean mostrar_menu = true;

        while (mostrar_menu) {

            System.out.println("1. Producto fisico");
            System.out.println("2. Producto digital");
            System.out.println("3. Volver al menu");

            System.out.println("Escoja un opcion:");

            String opcionmenu2 = sc.nextLine();

            switch (opcionmenu2) {
                case "1":
                    registrarProductoFisico();

                    break;
                case "2":
                    registrarProductoDigital();
                    break;
                case "3":

                    break;
                case "4" :
                   AgregarDatosDePrueba();
                   break;

                default:
                    break;
            }

        }
    }
    static public void registrarProductoFisico(){

        System.out.println("Ingrese el nombre del juego");
        String nombre = sc.nextLine();


        System.out.println("Ingrese el precio base del juego");
        int precioBase = Integer.parseInt(sc.nextLine());

        System.out.println("Ingrese el stock del juego");
        int stock = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el costo del envio");
        int costoEnvio = Integer.parseInt(sc.nextLine());

        ProductoFisico juego = new ProductoFisico(nombre, precioBase, stock, costoEnvio);

        coleccion_juegos_fisicos.add(juego);



        
        
    }
    static public void registrarProductoDigital(){

        System.out.println("Ingrese el nombre del juego");
        String nombre = sc.nextLine();


        System.out.println("Ingrese el precio base del juego");
        int precioBase = Integer.parseInt(sc.nextLine());

        System.out.println("Ingrese el stock del juego");
        int stock = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el costo del descuento");
        int descuento = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese la plataforma");
         String plataforma = sc.nextLine();

        ProductoDigital juego = new ProductoDigital(nombre, precioBase, stock, descuento,plataforma);

        coleccion_juegos_digital.add(juego);



        
        
    }
    static void listarInventario(){

        for (ProductoFisico ProductoFisico : coleccion_juegos_fisicos) {

            System.out.println(ProductoFisico.mostrarInfo());
            
        }

        for (ProductoDigital ProductoDigital : coleccion_juegos_digital) {

            System.out.println(ProductoDigital.mostrarInfo());
            
        }
    }
    static void AgregarDatosDePrueba(){

        coleccion_juegos_fisicos.add(new ProductoFisico("GTA V", 30000, 100, 2000));

        coleccion_juegos_fisicos.add(new ProductoFisico("Dragon ball z budokai tenkaichi 3", 4000, 1000, 1500));

        coleccion_juegos_digital.add(new ProductoDigital("Half-Life", 4990, 100, 90, "PC"));

    }
    static void BuscarProductosPorNombre(){

     String BuscarNombre = sc.nextLine();

     for (ProductoFisico juego_fisico : coleccion_juegos_fisicos) {

        if(juego_fisico.getNombre().contains(BuscarNombre)){
            System.out.println(juego_fisico.mostrarInfo());
        }
        
     }
     for (ProductoDigital juego_digital : coleccion_juegos_digital){
        
        if(juego_digital.getNombre().contains(BuscarNombre)){

            System.out.println(juego_digital.mostrarInfo());

        }
        
     }

     
    }
    static void VenderProducto(){
         System.out.println("Ingrese el producto a vender: ");
        String opcion_vender = sc.nextLine();

        for (ProductoFisico juego_fisico : coleccion_juegos_fisicos) {

            if(juego_fisico.getNombre().contains(opcion_vender)){
                System.out.println(juego_fisico.mostrarInfo());
                if(juego_fisico.getStock() > 0 ){

                    
                    System.out.println("Producto vendido exitosamente");



                }else{

                    System.out.println("Producto agotado");
                }



                




            
            }
            
        }


    }
}   
