package desafio3;

public class ContaCorrente extends ContaBancaria{

    public void cobrarTarifaMensal() {
        double tarifaMensal = 20.0;
        double saldo = getSaldo();

        setSaldo(saldo -= tarifaMensal);

        System.out.println("Tarifa aplicada!");
        System.out.println("Saldo atualizado: " + getSaldo());
    }
}
