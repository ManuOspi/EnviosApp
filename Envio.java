public abstract class Envio {
    private String cliente;
    private String codigo;
    private double peso;
    private double distancia;

    public Envio(String cliente, String codigo, double peso, double distancia) {
        this.cliente = cliente;
        this.codigo = codigo;
        this.peso = peso;
        this.distancia = distancia;
    }

    public String getCliente() { return cliente; }
    public String getCodigo() { return codigo; }
    public double getPeso() { return peso; }
    public double getDistancia() { return distancia; }

    public abstract double calcularTarifa();

    @Override
    public String toString() {
        return "Cliente: " + cliente +
               ", Código: " + codigo +
               ", Peso: " + peso +
               ", Distancia: " + distancia +
               ", Tarifa: " + calcularTarifa();
    }
}
