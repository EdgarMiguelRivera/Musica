public class Musica {
    String nombre;
    String artista;
    String album;
    String año;

    public Musica(){

    }

    public Musica(String nombre,String artista,String año,String album){

        this.nombre = nombre;
        this.artista = artista;
        this.año = año;
        this.album = album;

    }

    public void mostrarInfo() {
        System.out.println("El nombre es " +this.nombre );
        System.out.println("El artista es " +this.artista );
        System.out.println("El album es " +this.album );
        System.out.println("El año es " +this.año );
    }


}
