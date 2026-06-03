package service;

import java.util.ArrayList;
import java.util.List;

import model.Produto;

public class ProdutoService {

    private List<Produto> produtos = new ArrayList<>();

    public void cadastrarProduto(Produto produto) {
        produtos.add(produto);
        System.out.println("Produto cadastrado com sucesso!");
    }

    public List<Produto> listarProdutos() {
        return produtos;
    }

    public Produto buscarPorNome(String nome) {

        for (Produto produto : produtos) {

            if (produto.getNome().equalsIgnoreCase(nome)) {
                return produto;
            }
        }

        return null;
    }

    public void excluirProduto(String nome) {

        Produto produto = buscarPorNome(nome);

        if (produto != null) {
            produtos.remove(produto);
            System.out.println("Produto removido.");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }
}