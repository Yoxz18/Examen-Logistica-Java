package modelo;

public class EnvioMaritimo extends Envio {
    public EnvioMaritimo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        // Tarifa base: $800/Km + Recargo: $1000/Kg 
        return (getDistancia() * 800) + (getPeso() * 1000);
    }
}