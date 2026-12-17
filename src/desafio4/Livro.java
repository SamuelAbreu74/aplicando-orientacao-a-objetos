package desafio4;

public class Livro implements Calculavel{
    private double preco;

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public double calcularPrecoFinal() {
        // Aplicando desconto de 30% em livros
        return getPreco() * 0.7;
    }
}
