public class Maritimo extends Envio {

    public Maritimo(String cliente, String codigo, double peso, double distancia) {
        super(cliente, codigo, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return (getDistancia() * 800) + (getPeso() * 1000);
    }
}
