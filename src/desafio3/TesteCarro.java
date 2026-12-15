package desafio3;

public class TesteCarro {
    public static void main(String[] args) {
        ModeloCarro carro1 = new ModeloCarro();
        ModeloCarro carro2 = new ModeloCarro();

        carro1.definirModelo("Civic");
        carro1.definirCambio("Automático");
        carro1.definirPrecos(90000, 95000, 100000);

        System.out.println("Carro1:");
        carro1.exibirInformacoes();
        carro1.calculaMaiorPreco();
        carro1.calculaMenorPreco();

        carro2.definirModelo("Gol");
        carro2.definirCambio("Manual");
        carro2.definirPrecos(35000, 38000, 40000);

        System.out.println("Carro2:");
        carro2.exibirInformacoes();
        carro2.calculaMaiorPreco();
        carro2.calculaMenorPreco();
    }
}
