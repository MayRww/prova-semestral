
public class TransporteMaritimo extends Transporte {
    @Override
    public Veiculo criarVeiculo() {
        return new Navio();
    }
}
