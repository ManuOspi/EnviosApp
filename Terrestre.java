public class Terrestre extends Envio {

    public Terrestre(String cliente, String codigo, double peso, double distancia) {
        super(cliente, codigo, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return (getDistancia() * 1500) + (getPeso() * 2000);
    }
}
