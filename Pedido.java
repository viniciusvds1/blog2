import java.util.ArrayList;
import java.util.List;

public class Pedido {

    public boolean processado;
    List<Produto> produtos = new ArrayList<>();

    public void adicionarProduto(Produto p) {
        produtos.add(p);
    }

    public void exibirResumo() {
        for (Produto p : produtos) {
            p.exibirInfo();
            System.out.println("----------------------");
        }
    }

    public double calcularValorTotal() throws ListaVaziaException {
        if (produtos.isEmpty()) {
            throw new ListaVaziaException("A lista de produtos está vazia.");
        }
        double total = 0;
        for (Produto p : produtos) {
            total += p.getPreco();
        }
        return total;
    }
}
