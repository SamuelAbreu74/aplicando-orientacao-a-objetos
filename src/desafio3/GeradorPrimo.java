package desafio3;

public class GeradorPrimo extends NumerosPrimos{
    public void gerarProximoPrimo(int numero) {


        int proximoNumero = numero + 1;
        while (!verificarPrimalidade(proximoNumero)) {
            proximoNumero++;
        }

        if(verificarPrimalidade(proximoNumero) ){
            System.out.printf("O próximo primo após %d é : %d", numero, proximoNumero);
        }

    }
}
