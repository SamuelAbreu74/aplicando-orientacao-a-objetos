import desafio2.Aluno;
import desafio2.IdadePessoa;
import desafio2.Livro;
import desafio2.Produto;

public class Main {
    public static void main(String[] args) {
//      Utilizando Classe IdadePessoa ==================
        IdadePessoa pessoa1 = new IdadePessoa();

        pessoa1.setNome("Samuel");
        pessoa1.setIdade(20);

        System.out.println("Nome: " + pessoa1.getNome());
        System.out.println("Idade: " + pessoa1.getIdade());
        pessoa1.verificarIdade(pessoa1.getIdade());

//      Utilizando Classe Produto ==================
        Produto produto1 = new Produto("Playstation 5", 4000.0);

        System.out.println("Produto: " + produto1.getNome());
        System.out.println("Preço: " + produto1.getPreco());

        produto1.aplicarDesconto(15);
        System.out.println("Preço com desconto: " + produto1.getPreco() );


//      Utilizando Classe Aluno
        Aluno aluno1 = new Aluno("Samuel", 10, 7, 8);

        System.out.println("Aluno1: ");
        System.out.println("Nome: " + aluno1.getNome());
        System.out.println("Nota1: " + aluno1.getNota1());
        System.out.println("Nota2: " + aluno1.getNota2());
        System.out.println("Nota3: " + aluno1.getNota3());
        System.out.println("Média das notas: " + String.format("%.1f", aluno1.calcularMedia()));

        Aluno aluno2 = new Aluno("Helena", 7, 10, 7);

        System.out.println("Aluno2: ");
        System.out.println("Nome: " + aluno2.getNome());
        System.out.println("Nota1: " + aluno2.getNota1());
        System.out.println("Nota2: " + aluno2.getNota2());
        System.out.println("Nota3: " + aluno2.getNota3());
        System.out.println("Média das notas: " + String.format("%.1f", aluno2.calcularMedia()));


//      Utilizando classe Livro
        Livro livro1 = new Livro();
        Livro livro2 = new Livro();

        livro1.setTitulo("Como ser um programador melhor");
        livro1.setAutor("Samuel de Abreu Moisés");

        livro2.setTitulo("Sociedade do cansaço");
        livro2.setAutor("Maria Helena");

        livro1.exibirDetalhes();
        livro2.exibirDetalhes();

    }
}