
public class Navio implements Veiculo {
    @Override
    public void entregar() {
        System.out.println("Entrega marítima realizada por navio.");
    }

    @Override
    public double calcularCustoOperacional() {
        return 1500.0;
    }
}
