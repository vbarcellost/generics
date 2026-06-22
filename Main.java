public class Main {
    public static void main(String[] args) {
        // Carro permite armazenar, na mesma colecao, objetos de subclasses diferentes.
        Garagem<Carro> garagem = new Garagem<>();

        garagem.adicionar(new Honda("Civic"));
        garagem.adicionar(new Volkswagen("Golf"));
        garagem.adicionar(new Toyota("Corolla"));

        System.out.println("Carros cadastrados:");
        garagem.exibirCarros();
    }
}
