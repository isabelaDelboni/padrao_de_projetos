package Solid;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Relatorio {
    private static final String ARQUIVO = "produtos.txt";

    public void salvarProduto(Produto p) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO, true))) {
            writer.write(p.getCodigo() + ";" + p.getNome() + ";" + p.getPreco() + ";" + p.getQuantidade());
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Produto> carregarProdutos() {
        List<Produto> produtos = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] dados = linha.split(";");
                int codigo = Integer.parseInt(dados[0]);
                String nome = dados[1];
                double preco = Double.parseDouble(dados[2]);
                int quantidade = Integer.parseInt(dados[3]);
                produtos.add(new Produto(codigo, nome, preco, quantidade));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return produtos;
    }

    public void salvarTodos(List<Produto> produtos) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO))) {
            for (Produto p : produtos) {
                writer.write(p.getCodigo() + ";" + p.getNome() + ";" + p.getPreco() + ";" + p.getQuantidade());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

