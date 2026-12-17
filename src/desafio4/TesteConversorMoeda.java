package desafio4;

public class TesteConversorMoeda {
    public static void main(String[] args) {
        ConversorMoeda conversor = new ConversorMoeda();

        double valorEmDolar = 5;
        System.out.printf("%.2f dolares é equivalente a R$%.2f", valorEmDolar, conversor.converterDolarparaReal(valorEmDolar));
    }
}
