
public class Main {
    public static void main(String[] args) {

        System.out.println("=== Sistema de Entregas ===");

        Transporte terrestre = new TransporteTerrestre();
        Object aereo = new TransporteAereo();
        Transporte maritimo = new TransporteMaritimo();

        terrestre.iniciarEntrega();
        ((Transporte) aereo).iniciarEntrega();
        maritimo.iniciarEntrega();
    }
}
