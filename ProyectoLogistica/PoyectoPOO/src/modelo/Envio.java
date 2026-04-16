package modelo;

public abstract class Envio {
    private String codigo;
    private String cliente;
    private double peso;
    private double distancia;

    // Constructor
    public Envio(String codigo, String cliente, double peso, double distancia) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.peso = peso;
        this.distancia = distancia;
    }

    // Getters y Setters
    public abstract double calcularTarifa();

    public String getCodigo() {return codigo;}
    public String getCliente() { return cliente; }
    public double getPeso() { return peso; }
    public double getDistancia() { return distancia; }

}
