package Model;

public class AutoBasico extends AutoEscala {

    private String serie;
    private String acabado;

    public AutoBasico(String codigo, String marca, String modelo, int anio, String escala, double precioBase) {
        super(codigo, marca, modelo, anio, escala, precioBase);
    }

    public AutoBasico(String codigo, String marca, String modelo, int anio, String escala, double precioBase, String serie, String acabado) {
        super(codigo, marca, modelo, anio, escala, precioBase);
        this.serie = serie;
        this.acabado = acabado;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public String getAcabado() {
        return acabado;
    }

    public void setAcabado(String acabado) {
        this.acabado = acabado;44
    }

    @Override
    public String toString() {
        return "AutoBasico{" +
                "serie='" + serie + '\'' +
                ", acabado='" + acabado + '\'' +
                '}';
    }

    @Override
    public double calcularValorFinal() {
        return getPrecioBase();
    }
}
