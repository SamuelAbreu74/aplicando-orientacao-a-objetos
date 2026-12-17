package desafio4;

public class ConversorMoeda implements ConversaoFinanceira {

    @Override
    public double converterDolarparaReal(double valorEmDolar) {
        return valorEmDolar * 5.69;
    }
}
