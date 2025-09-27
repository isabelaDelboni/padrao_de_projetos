package Solid;
public class Estoque {
    private Produto[] produtos;
    private int capacidade;
    private int tamanho;

    public Estoque(int capacidade) {
        this.capacidade = capacidade;
        this.produtos = new Produto[capacidade];
        this.tamanho = 0;
    }

    public boolean adicionarProduto(Produto produto) {
        if (tamanho < capacidade) {
            produtos[tamanho] = produto;
            tamanho++;
            return true;
        }
        return false;
    }

    public boolean removerProduto(int codigo) {
        for (int i = 0; i < tamanho; i++) {
            if (produtos[i].getCodigo() == codigo) {
                produtos[i] = produtos[tamanho - 1];
                produtos[tamanho - 1] = null;
                tamanho--;
                return true;
            }
        }
        return false;
    }

    public Produto buscarProduto(int codigo) {
        for (int i = 0; i < tamanho; i++) {
            if (produtos[i].getCodigo() == codigo) {
                return produtos[i];
            }
        }
        return null;
    }

    public void listarProdutos() {
        for (int i = 0; i < tamanho; i++) {
            System.out.println(produtos[i]);
        }
    }

    public double calcularValorTotalEstoque() {
        double total = 0;
        for (int i = 0; i < tamanho; i++) {
            total += produtos[i].calcularValorTotal();
        }
        return total;
    }
}
