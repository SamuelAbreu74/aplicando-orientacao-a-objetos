package desafio4;

public class ConversorTemperaturaPadrao implements ConversorTemperatura{

    @Override
    public double celsiusParaFahrenheit(double temperaturaCelsius) {
        return (temperaturaCelsius * 1.8) + 32;
    }

    @Override
    public double fahrenheitParaCelsius(double temperaturaFahrenheit) {
        return (temperaturaFahrenheit - 32) / 1.8;
    }

    @Override
    public double celsiusParaKelvin(double temperaturaCelsius) {
        return temperaturaCelsius + 273.15;
    }

    @Override
    public double kelvinParaCelsius(double temperaturaKelvin) {
        return temperaturaKelvin - 273.15;
    }
}
