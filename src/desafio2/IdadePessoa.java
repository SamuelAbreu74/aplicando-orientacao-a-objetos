package desafio2;

public class IdadePessoa {
    private String nome;
    private int idade;


    // Getters

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }


    // Setters

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    // Métodos

    public void verificarIdade(int idade) {

        if(idade < 18) {
            System.out.println("Essa pessoa é MENOR de idade!");
        } else {
            System.out.println("Essa pessoa é MAIOR  de idade!");
        }

    }

}
