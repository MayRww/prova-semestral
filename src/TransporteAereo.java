
public class TransporteAereo extends Transporte {
    @Override
    public Veiculo criarVeiculo() {
        return new Aviao();
    }
}
