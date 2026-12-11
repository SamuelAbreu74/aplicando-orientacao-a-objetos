package desafio1;

public class Musica {
    String titulo;
    String artista;
    int anoLancamento;
    double somaDasAvaliacoes;
    int numAvaliacoes;

    // Exibir ficha técnica
    void exibeFichaTecnica(){
        System.out.println("**********************");
        System.out.println("Título: " + titulo);
        System.out.println("Artista:" + artista);
        System.out.println("Ano de Lançamento: " + anoLancamento);
        System.out.println("Quantidade de avaliações: " + numAvaliacoes);
        System.out.println("**********************");
    }

    // Avaliar a música
    void avaliaMusica(double nota){
        somaDasAvaliacoes += nota;
        numAvaliacoes++;
    }

    // Calcular a média das avaliações
    double calculaMediaAvaliacoes() {
        return somaDasAvaliacoes / numAvaliacoes;
    }

}
