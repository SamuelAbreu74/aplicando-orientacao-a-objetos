package desafio4;

public class TesteCalculavel {
    public static void main(String[] args) {
        Livro livro1 = new Livro();

        livro1.setPreco(85);
        System.out.println("O preço final do seu livro com 30% de desconto é: " + String.format("%.2f", livro1.calcularPrecoFinal()));

        ProdutoFisico produto1 = new ProdutoFisico();
        produto1.setPreco(85);
        System.out.println("O preço final do seu produto físico com as taxas é: " + String.format("%.2f", produto1.calcularPrecoFinal()));
    }
}
