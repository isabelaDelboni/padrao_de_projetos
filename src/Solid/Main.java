package Solid;
public class Main {
    public static void main(String[] args) {
        // Exemplo de uso das classes
        Estoque estoque = new Estoque(10);
        GerenciadorVendas gerenciadorVendas = new GerenciadorVendas(5);
        Relatorio relatorio = new Relatorio();

        Produto p1 = new Produto(1, "Produto A", 10.0, 5);
        Produto p2 = new Produto(2, "Produto B", 20.0, 3);

        estoque.adicionarProduto(p1);
        estoque.adicionarProduto(p2);

        System.out.println("Produtos no estoque:");
        estoque.listarProdutos();
        System.out.println("Valor total do estoque: " + estoque.calcularValorTotalEstoque());

        Venda venda = new Venda();
        Produto[] produtosVendidos = new Produto[10];
        venda.adicionarProdutoVendido(produtosVendidos, p1);
        venda.adicionarProdutoVendido(produtosVendidos, p2);
        venda.imprimirDetalhesVenda(produtosVendidos);
        venda.calcularValorTotalVenda(produtosVendidos);

        gerenciadorVendas.registrarVenda(venda);

        relatorio.salvarProduto(p1);
        relatorio.salvarProduto(p2);

        System.out.println("Produtos carregados do arquivo:");
        for (Produto p : relatorio.carregarProdutos()) {
            System.out.println(p);
        }
    }
}
