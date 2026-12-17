package desafio4;

public class TesteConversorTemperatura {
    public static void main(String[] args) {
        ConversorTemperaturaPadrao conversor = new ConversorTemperaturaPadrao();

        double valorCelsius = 30.0;
        double valorFahrenheit = 85.0;
        double valorKelvin = 302.0;

        System.out.println( valorCelsius + "°C em Fahrenheit: " + String.format("%.1f", conversor.celsiusParaFahrenheit(valorCelsius)));

        System.out.println( valorFahrenheit + "°F em Celsius: " + String.format("%.1f", conversor.fahrenheitParaCelsius(valorFahrenheit)));

        System.out.println( valorCelsius + "°C em Kelvin: " + String.format("%.1f", conversor.celsiusParaKelvin(valorCelsius)));

        System.out.println( valorKelvin + "K em Celsius: " + String.format("%.1f", conversor.kelvinParaCelsius(valorKelvin)));



    }
}
