package desafio1;

public class MainDesafio1 {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa();
        Calculadora calculadora1 = new Calculadora();
        Musica musica1 = new Musica();
        Carro carro1 = new Carro();
        Aluno aluno1 = new Aluno();

        // Printa o olá mundo!
        pessoa1.olaMundo();

        // Retorna o dobro do valor
        int dobro = calculadora1.retornaDobro(2);
        System.out.println(dobro);;


        // atribui valor aos atributos da musica
        musica1.titulo = "Do Sétimo Andar";
        musica1.artista = "Los Hermanos e Ventura";
        musica1.anoLancamento = 2003;

        // Avalia a musica com uma nota
        musica1.avaliaMusica(10);
        musica1.avaliaMusica(6);
        musica1.avaliaMusica(8);

        // Imprime a ficha técnica da música
        musica1.exibeFichaTecnica();


        // Retorna a média das notas de avaliação
        double media = musica1.calculaMediaAvaliacoes();
        System.out.println("Média das avaliações: " + media);


        // Inicializa os dados do carro
        carro1.modelo = "Mitsubishi Lancer";
        carro1.ano = 2013;
        carro1.cor = "branco";

        // Imprime a ficha técnica do carro
        carro1.exibeFichaTecnica();

        // retorna a idade do carro com base no ano atual
        int idadeCarro = carro1.calculaIdadeCarro(2026);
        System.out.println("Idade do carro: " + idadeCarro + " anos");



        // Inicializa dados do aluno
        aluno1.nome = "Samuel";
        aluno1.idade = 20;

        // Imprime as informações do aluno
        aluno1.exibirInformacoes();


    }
}
