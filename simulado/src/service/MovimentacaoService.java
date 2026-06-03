package service;

import java.util.ArrayList;
import java.util.List;

import model.Movimentacao;
import model.Produto;
import model.Usuario;

public class MovimentacaoService {

    private List<Movimentacao> historico = new ArrayList<>();

    public boolean registrarSaida(
            Produto produto,
            int quantidade,
            Usuario usuario) {

        if (quantidade > produto.getEstoque()) {

            System.out.println(
                "Saída não permitida: estoque insuficiente. "
                + "Disponível: "
                + produto.getEstoque()
                + ". Solicitado: "
                + quantidade);

            return false;
        }

        produto.removerEstoque(quantidade);

        historico.add(
            new Movimentacao(
                produto,
                usuario,
                "SAIDA",
                quantidade));

        return true;
    }

    public void registrarEntrada(
            Produto produto,
            int quantidade,
            Usuario usuario) {

        produto.adicionarEstoque(quantidade);

        historico.add(
            new Movimentacao(
                produto,
                usuario,
                "ENTRADA",
                quantidade));
    }

    public void listarMovimentacoes() {
        historico.forEach(System.out::println);
    }
}