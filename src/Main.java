import desafio2.IdadePessoa;

public class Main {
    public static void main(String[] args) {
        IdadePessoa pessoa1 = new IdadePessoa();

        pessoa1.setNome("Samuel");
        pessoa1.setIdade(20);

        System.out.println("Nome: " + pessoa1.getNome());
        System.out.println("Idade: " + pessoa1.getIdade());
        pessoa1.verificarIdade(pessoa1.getIdade());

    }
}