package modelo;

public class EnvioTerrestre extends Envio {

    // Constructor
    public EnvioTerrestre(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        // Tarifa base: $1500/Km + Recargo: $2000/Kg 
        return (getDistancia() * 1500) + (getPeso() * 2000);
    }
}