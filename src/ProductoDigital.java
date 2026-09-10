public class ProductoDigital extends Producto{
    private int descuento;
    private String plataforma;

    ProductoDigital(String nombre,int precio_base,int stock,int descuento , String plataforma){

        super(nombre, precio_base, stock);
        this.descuento = descuento;
        this.plataforma = plataforma;


    }
    @Override
    public int calcularPrecioFinal() {
        
        return this.getPrecioBase() - (this.getPrecioBase() + this.descuento)/ 100;


    }
    public int GetDescuento(){
        return this.descuento;


    }
    public String getPlataforma(){

        return this.plataforma;

    }

    @Override
    public String mostrarInfo() {
        
        return super.mostrarInfo() + "Descuento de" + this.descuento + "la plataforma es: "+ this.plataforma;
        
    }
}
