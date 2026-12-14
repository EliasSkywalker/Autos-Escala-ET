package Model;

public class Coleccionista {
    private int id;
    private String nombre;
    private String correo;
    private int telefono;


    public Coleccionista(int id, String nombre, String correo, int telefono) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Coleccionista{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", correo='" + correo + '\'' +
                ", telefono=" + telefono +
                '}';
    }
}
