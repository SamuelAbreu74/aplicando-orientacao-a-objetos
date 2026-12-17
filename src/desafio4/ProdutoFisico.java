package desafio4;

public class ProdutoFisico implements Calculavel{
    private double preco;

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public double calcularPrecoFinal() {
        // Aplicando taxas adicionais para produtos físicos.
        return getPreco() * 1.05;
    }
}
