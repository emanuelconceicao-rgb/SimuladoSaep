package model;

import java.time.LocalDateTime;

public class Movimentacao {

    private Produto produto;
    private Usuario usuario;
    private String tipo;
    private int quantidade;
    private LocalDateTime dataHora;

    public Movimentacao(
            Produto produto,
            Usuario usuario,
            String tipo,
            int quantidade) {

        this.produto = produto;
        this.usuario = usuario;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.dataHora = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return tipo +
                " | Produto: " + produto.getNome() +
                " | Quantidade: " + quantidade +
                " | Usuário: " + usuario.getNome() +
                " | Data: " + dataHora;
    }
}