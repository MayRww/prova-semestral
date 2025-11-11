
public class Caminhao implements Veiculo {
    @Override
    public void entregar() {
        System.out.println("Entrega terrestre realizada por caminhão.");
    }

    @Override
    public double calcularCustoOperacional() {
        return 500.0;
    }
}
