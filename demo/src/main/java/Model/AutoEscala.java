package Model;

public abstract class AutoEscala {

     private final  String codigo;
     private String marca;
    private String modelo;
    private int anio;
    private String escala;
    private double precioBase;
    private String estado;

    public AutoEscala(String codigo, String marca, String modelo, int anio, String escala, double precioBase) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.escala = escala;
        this.precioBase = precioBase;
        this.estado = "EN_STOCK";


    }


    public String getCodigo() {
        return codigo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnio() {
        return anio;
    }

    public String getEscala() {
        return escala;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public String getEstado() {
        return estado;
    }


    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public void setEscala(String escala) {
        this.escala = escala;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }


    public boolean reservar(){
        if ("EN_STOCK".equals(this.estado)){
            this.estado = "RESERVADO";
            return true;
        }else{
            return  false;
        }

    }
    public boolean vender(){
        if ("EN_STOCK".equals(this.estado) || "RESERVADO".equals(this.estado)){
            this.estado = "VENDIDO";
            return true;
        }else{
            return false;
        }
    }


    @Override
    public String toString() {
        return "AutoEscala{" +
                "codigo='" + codigo + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", anio=" + anio +
                ", escala='" + escala + '\'' +
                ", precioBase=" + precioBase +
                ", estado='" + estado + '\'' +
                '}';
    }

    public abstract double calcularValorFinal();

}
