import desafio2.IdadePessoa;
import desafio2.Produto;

public class Main {
    public static void main(String[] args) {
//      Utilizando IdadePessoa ==================
        IdadePessoa pessoa1 = new IdadePessoa();

        pessoa1.setNome("Samuel");
        pessoa1.setIdade(20);

        System.out.println("Nome: " + pessoa1.getNome());
        System.out.println("Idade: " + pessoa1.getIdade());
        pessoa1.verificarIdade(pessoa1.getIdade());

//      Utilizando Produto ==================
        Produto produto1 = new Produto("Playstation 5", 4000.0);

        System.out.println("Produto: " + produto1.getNome());
        System.out.println("Preço: " + produto1.getPreco());

        produto1.aplicarDesconto(15);
        System.out.println("Preço com desconto: " + produto1.getPreco() );

    }
}