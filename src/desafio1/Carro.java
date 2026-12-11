package desafio1;

import org.w3c.dom.ls.LSOutput;

public class Carro {
    String modelo;
    int ano;
    String cor;


    // Exibir a ficha técnica
    void exibeFichaTecnica() {
        System.out.println("*****************");
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Cor: " + cor);
        System.out.println("*****************");
    }

    // Calcular idade do carro
    int calculaIdadeCarro(int anoAtual) {
         return anoAtual - ano;
    }

}
