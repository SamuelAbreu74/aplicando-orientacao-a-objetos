package desafio2;

public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

//    Getters

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

//    Setters

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

//    Métodos
    public void aplicarDesconto(double porcentagemDesconto) {
        double desconto = preco * (porcentagemDesconto / 100);
        System.out.println("Aplicando desconto de " + porcentagemDesconto + "% ...");
        preco -= desconto;
    }
}
