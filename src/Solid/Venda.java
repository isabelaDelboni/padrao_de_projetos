package Solid;
public class Venda {

    public void calcularValorTotalVenda(Produto[] produtosVendidos) {
        double total = 0;
        for (Produto produto : produtosVendidos) {
            if (produto != null) {
                total += produto.calcularValorTotal();
            }
        }
        System.out.println("Valor total da venda: " + total);
    }

    public void adicionarProdutoVendido(Produto[] produtosVendidos, Produto produto) {
        for (int i = 0; i < produtosVendidos.length; i++) {
            if (produtosVendidos[i] == null) {
                produtosVendidos[i] = produto;
                System.out.println("Produto adicionado à venda: " + produto.getNome());
                return;
            }
        }
        System.out.println("Não há espaço para adicionar mais produtos à venda.");
    }

    public void imprimirDetalhesVenda(Produto[] produtosVendidos) {
        System.out.println("Detalhes da Venda:");
        for (Produto produto : produtosVendidos) {
            if (produto != null) {
                System.out.println(produto);
            }
        }
    }
}