package desafio3;

public class Carro {
    private String modelo;
    private double precoAno1;
    private double precoAno2;
    private double precoAno3;




    //  Métodos
    public void definirModelo(String modelo) {
        this.modelo = modelo;
    }

    public void definirPrecos(double precoAno1, double precoAno2, double precoAno3) {
        this.precoAno1 = precoAno1;
        this.precoAno2 = precoAno2;
        this.precoAno3 = precoAno3;
    }


    public void calculaMaiorPreco() {
        double maiorPreco = precoAno1;
        if(maiorPreco < precoAno2) {
            maiorPreco = precoAno2;
        }

        if(maiorPreco < precoAno3) {
            maiorPreco = precoAno3;
        }

        System.out.println(String.format("O maior preco médio desse carro é: R$ %.2f", maiorPreco));
    }


    public void calculaMenorPreco() {
        double menorPreco = precoAno1;
        if(menorPreco > precoAno2) {
            menorPreco = precoAno2;
        }

        if(menorPreco > precoAno3) {
            menorPreco = precoAno3;
        }

        System.out.println(String.format("O menor preco médio desse carro é: R$ %.2f", menorPreco));
    }

    public void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Preço médio ano 1: " + String.format("R$ %.2f", precoAno1));
        System.out.println("Preço médio ano 2: " + String.format("R$ %.2f", precoAno2));
        System.out.println("Preço médio ano 3: " + String.format("R$ %.2f", precoAno3));
    }
}
