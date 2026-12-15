package desafio3;

public class ModeloCarro extends Carro{
    private String tipoCambio;

    public void definirCambio(String cambio) {
        this.tipoCambio = cambio;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Tipo de cambio: " + tipoCambio);
    }
}
