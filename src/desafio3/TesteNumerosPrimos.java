package desafio3;

public class TesteNumerosPrimos {
    public static void main(String[] args) {
        NumerosPrimos numerosPrimos =  new NumerosPrimos();
        VerificarPrimo vericador = new VerificarPrimo();

        System.out.println(numerosPrimos.verificarPrimalidade(11));

        numerosPrimos.listarPrimos(20);

        vericador.verificarSeEhPrimo(23);
    }
}
