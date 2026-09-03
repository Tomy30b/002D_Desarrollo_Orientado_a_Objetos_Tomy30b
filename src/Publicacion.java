public class Publicacion {
    private String id;
    private String autor;
    private String FechaCreacion;
    private int likes;
    protected boolean EstaActiva;

    
    Publicacion(String id, String autor){
        this.id = id;
        this.autor = autor;


    }
    
    
    
    
    
    
    public void ValidarAutor(String autor){
        
        if (autor.length() > 20 ){
            System.err.println("El nombre del autor no puede acceder los 20 caracteres");
        }else if (autor.length() < 3) {
            System.err.println("el autor debe contener almenos 3 caracteres");
        }else{
            this.autor = autor;

        }
        
}  

    public String getAutor(){
        return this.autor;
    }
    public void darLike(){
        this.likes += 1;

    }
    public int PublicarLike(){
        return this.likes;
    }
}
