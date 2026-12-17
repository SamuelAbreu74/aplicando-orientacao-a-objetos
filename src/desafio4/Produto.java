package desafio4;

public class Produto implements Vendavel {
    private double preco;
    private int quantidade;

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public double precoFinalComDescontosPorQuantidade() {
        return preco = getPreco() * (getQuantidade() * 0.1);
    }
}
