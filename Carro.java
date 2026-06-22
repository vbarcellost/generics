/**
 * Classe base para os diferentes tipos de carro.
 */
public abstract class Carro {
    private final String marca;
    private final String modelo;

    protected Carro(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public abstract void exibirDetalhes();
}
