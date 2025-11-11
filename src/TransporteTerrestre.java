
public class TransporteTerrestre extends Transporte {
    @Override
    public Veiculo criarVeiculo() {
        return new Caminhao();
    }
}
