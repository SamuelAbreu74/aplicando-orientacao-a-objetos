package desafio3;

public class TesteNumerosPrimos {
    public static void main(String[] args) {

        NumerosPrimos numerosPrimos =  new NumerosPrimos();
        System.out.println(numerosPrimos.verificarPrimalidade(11));
        numerosPrimos.listarPrimos(20);


        VerificarPrimo vericador = new VerificarPrimo();
        vericador.verificarSeEhPrimo(23);

        GeradorPrimo gerador = new GeradorPrimo();
        gerador.gerarProximoPrimo(19);
    }
}
