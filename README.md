Questão 01 - Sitema de Transportes

como o sistema de transporte que precisa criar diferentes tipos de veículos conforme o tipo de entrega: terrestre, aérea ou marítima. Cada tipo de transporte possui suas próprias características e custos operacionais, mas todos seguem um comportamento comum.
Para atender a esse requisito e facilitar futuras expansões do sistema, eu escolhi aplicar o padrão de projeto Factory Method.

Justificativa

Eu escolhi o Factory Method porque ele permite criar objetos de forma flexível, sem que o código principal precise conhecer as classes concretas que estão sendo instanciadas.
Ou seja, a lógica de criação de objetos fica encapsulada nas subclasses, o que torna o sistema mais modular, extensível e de fácil manutenção.

No meu sistema, isso significa que o código responsável por iniciar a entrega não precisa saber se o transporte é feito por caminhão, avião ou navio.
Cada tipo de transporte possui sua própria fábrica, responsável por decidir qual veículo será criado.
Com isso, o código principal (Main) trabalha apenas com abstrações, mantendo o baixo acoplamento entre as classes.

Além disso, essa abordagem facilita futuras alterações. Se no futuro a empresa decidir adicionar um novo tipo de transporte, como o ferroviário, basta criar uma nova classe que implemente Veiculo e uma nova fábrica para ela, sem alterar nada do código já existente.
Esse comportamento também atende o princípio aberto/fechado (Open/Closed Principle), que é um dos pilares do SOLID.

exemplo de implementação:

public interface Veiculo {
    void entregar();
    double calcularCustoOperacional();
}

public class Caminhao implements Veiculo {
    public void entregar() { System.out.println("Entrega terrestre por caminhão."); }
    public double calcularCustoOperacional() { return 500.0; }
}

public abstract class Transporte {
    public abstract Veiculo criarVeiculo();

    public void iniciarEntrega() {
        Veiculo v = criarVeiculo();
        v.entregar();
        System.out.println("Custo operacional: R$ " + v.calcularCustoOperacional());
    }
}

public class TransporteTerrestre extends Transporte {
    public Veiculo criarVeiculo() { return new Caminhao(); }
}

public class Main {
    public static void main(String[] args) {
        Transporte transporte = new TransporteTerrestre();
        transporte.iniciarEntrega();
    }
}
