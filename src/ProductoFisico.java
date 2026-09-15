public class ProductoFisico extends Producto {
     private int costoEnvio;
     
     
     ProductoFisico(String nombre,int precio_base,int stock,int costoEnvio){

        super(nombre, precio_base, stock);
        this.costoEnvio = costoEnvio;

     }
     @Override
     public int calcularPrecioFinal() {
    
         return this.getPrecioBase()+ this.costoEnvio;

     } 
     public int GetCostoEnvio(){
        return this.costoEnvio;

     }
     @Override
     public String mostrarInfo() {
         // TODO Auto-generated method stub
         return super.mostrarInfo() + "El costo de envio es: "+ this.costoEnvio;

         
     }
}
