import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Colecao generica que aceita Carro ou qualquer classe filha de Carro.
 */
public class Garagem<T extends Carro> {
    private final List<T> carros = new ArrayList<>();

    public void adicionar(T carro) {
        carros.add(carro);
    }

    public List<T> getCarros() {
        return Collections.unmodifiableList(carros);
    }

    public void exibirCarros() {
        for (T carro : carros) {
            carro.exibirDetalhes();
        }
    }
}
