package desafio4;

public class TabuadaMultiplicacao implements Tabuada {

    @Override
    public void mostrarTabuada(int numero) {
        System.out.println("=========== TABUADA DO " + numero + " ===========");
        for(int i = 1; i < 11; i++) {
            System.out.println(String.format("%d x %d = %d", numero, i, numero * i));
        }
    }
}
