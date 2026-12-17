package desafio4;

public class TesteVendavel {
    public static void main(String[] args) {
        Produto produto1 = new Produto();

        produto1.setPreco(15);
        produto1.setQuantidade(8);

        System.out.println("O preço final da sua compra com descontos por quantidade é: R$" + String.format("%.2f", produto1.precoFinalComDescontosPorQuantidade()));

        Servico servico1 = new Servico();
        servico1.setPreco(75);
        servico1.setHorasDeServico(4);

        System.out.println("O preço final do serviço com base nas horas contratadas: R$" + String.format("%.2f", servico1.precoFinalComDescontosPorQuantidade()));
    }
}
