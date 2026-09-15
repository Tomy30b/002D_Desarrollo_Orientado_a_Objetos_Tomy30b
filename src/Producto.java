public abstract class Producto {
    private String nombre;
    private int precio_base;
    private int stock;


    Producto(String nombre,int precio_base,int stock){
        this.nombre = nombre;
        this.precio_base = precio_base;
        this.stock = stock;




    }

   

    public String getNombre(){


        return this.nombre;

    }
    public int getPrecioBase(){

        return this.precio_base;

    }
    public int getStock(){

        return this.stock;

    }
     public void setstock(int stock){
        this.stock = stock;
        
    }
    public abstract int calcularPrecioFinal();

    public String mostrarInfo(){

       return "El juego " + this.nombre +"tiene un precio base de" + this.precio_base + "Stock: "+ this.stock;
    }


    
    
}
    

