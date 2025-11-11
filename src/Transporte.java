
public abstract class Transporte {
   
    public abstract Veiculo criarVeiculo();

  
    public void iniciarEntrega() {
        Veiculo v = criarVeiculo();
        v.entregar();
        System.out.println("Custo operacional: R$ " + v.calcularCustoOperacional());
        System.out.println("----------------------------------------");
    }
}
