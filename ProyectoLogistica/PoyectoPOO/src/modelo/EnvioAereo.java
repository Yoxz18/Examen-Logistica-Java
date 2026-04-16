package modelo;

public class EnvioAereo extends Envio {
    public EnvioAereo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        // Tarifa base: $5000/Km + Recargo: $4000/Kg 
        return (getDistancia() * 5000) + (getPeso() * 4000);
    }
}