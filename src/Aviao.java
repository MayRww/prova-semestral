
public class Aviao implements Veiculo {
    @Override
    public void entregar() {
        System.out.println("Entrega aérea realizada por avião.");
    }

    @Override
    public double calcularCustoOperacional() {
        return 2000.0;
    }
}
