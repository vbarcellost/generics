public class Volkswagen extends Carro {
    public Volkswagen(String modelo) {
        super("Volkswagen", modelo);
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Volkswagen - modelo: " + getModelo());
    }
}
