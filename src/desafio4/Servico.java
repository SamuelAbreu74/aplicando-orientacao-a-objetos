package desafio4;

public class Servico implements Vendavel{
    private double horasDeServico;
    private double preco;

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getHorasDeServico() {
        return horasDeServico;
    }

    public void setHorasDeServico(double horasDeServico) {
        this.horasDeServico = horasDeServico;
    }

    @Override
    public double precoFinalComDescontosPorQuantidade() {
        return getPreco() * getHorasDeServico();
    }
}
