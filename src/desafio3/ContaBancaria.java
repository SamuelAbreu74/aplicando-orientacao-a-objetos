package desafio3;

public class ContaBancaria {
    private double saldo = 2000;

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }


    //    depositar
    public void depositar(double valor) {
        saldo += valor;
        System.out.println("Saldo atualizado: " + saldo);
    }

//    sacar
    public void sacar(double valor) {
        saldo -= valor;
        System.out.println("Saldo atualizado: " + saldo);
    }
//    consultarSaldo
    public void consultarSaldo() {
        System.out.println("Saldo Atual: " + getSaldo());
    }
}
