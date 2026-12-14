package Model;

public class AutoColeccionable extends AutoEscala {
    private String edicion;
    private int numeroSerie;

    public AutoColeccionable(String codigo, String marca, String modelo, int anio, String escala, double precioBase, String edicion, int numeroSerie) {
        super(codigo, marca, modelo, anio, escala, precioBase);
        this.edicion = edicion;
        this.numeroSerie = numeroSerie;
    }

    public String getEdicion() {
        return edicion;
    }

    public void setEdicion(String edicion) {
        this.edicion = edicion;
    }

    public int getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(int numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    @Override
    public double calcularValorFinal() {
        return getPrecioBase();
    }
}
