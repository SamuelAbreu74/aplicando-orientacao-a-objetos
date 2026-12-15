package desafio3;

public class TesteBanco {
    public static void main(String[] args) {
        ContaCorrente conta1 = new ContaCorrente();

        conta1.depositar(1200);
        conta1.sacar(200);
        conta1.consultarSaldo();

        conta1.cobrarTarifaMensal();
        conta1.consultarSaldo();
    }
}
