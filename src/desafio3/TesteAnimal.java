package desafio3;

public class TesteAnimal {
    public static void main(String[] args) {
        Cachorro rocky = new Cachorro();
        Gato minie = new Gato();

        System.out.println("Cachorro");
        rocky.emitirSom();
        rocky.abanarRabo();

        System.out.println("\n");

        System.out.println("Gato:");
        minie.emitirSom();
        minie.arranharMoveis();
    }
}
