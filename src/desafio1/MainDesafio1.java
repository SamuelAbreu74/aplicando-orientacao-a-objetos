package desafio1;

public class MainDesafio1 {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa();
        Calculadora calculadora1 = new Calculadora();

        // Printa o olá mundo!
        pessoa1.olaMundo();

        // Retorna o dobro do valor
        int dobro = calculadora1.retornaDobro(2);
        System.out.println(dobro);;
    }
}
