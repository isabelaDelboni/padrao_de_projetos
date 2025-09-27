package Solid;
public class GerenciadorVendas {
    private Venda[] vendas;

    public GerenciadorVendas(int capacidade) {
        this.vendas = new Venda[capacidade];
    }

    public void registrarVenda(Venda venda) {
        for (int i = 0; i < vendas.length; i++) {
            if (vendas[i] == null) {
                vendas[i] = venda;
                System.out.println("Venda registrada com sucesso.");
                return;
            }
        }
        System.out.println("Não há espaço para registrar mais vendas.");
    }
}
