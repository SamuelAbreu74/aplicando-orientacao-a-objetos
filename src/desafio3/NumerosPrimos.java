package desafio3;

public class NumerosPrimos {


    public boolean verificarPrimalidade(int numero) {
        if(numero <= 1) {return false;}

        for(int i = 2; i < numero; i++) {
            if(numero % i == 0) {
                return false;
            }
        }

        return true;
    }



    public void listarPrimos(int limiteSuperior) {
        for(int i = 0; i < limiteSuperior; i++) {
            if(verificarPrimalidade(i)) {
                System.out.println(i);
            }
        }
    }
}
