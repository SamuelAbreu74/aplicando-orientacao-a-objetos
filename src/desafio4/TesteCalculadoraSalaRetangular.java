package desafio4;

public class TesteCalculadoraSalaRetangular {
    public static void main(String[] args) {
        CalculadoraSalaRetangular calculadora = new CalculadoraSalaRetangular();

        double altura = 2;
        double largura = 3;
        calculadora.calcularArea(altura, largura);
        System.out.println("A área do retângulo é: " + calculadora.calcularArea(altura, largura));
        System.out.println("O perímetro do retângulo é: " + calculadora.calcularPerimetro(altura, largura));
    }
}
