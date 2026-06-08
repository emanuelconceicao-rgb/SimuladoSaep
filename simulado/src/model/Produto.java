package model;

public class Produto {

    private int id; 
    private String nome;
    private int estoque;

    
    public Produto(int id, String nome, int estoque) {
        this.id = id;    
        this.nome = nome;
        this.estoque = estoque;
    }

    public int getId() {
        return id; 
    }

    public String getNome() {
        return nome;
    }

    public int getEstoque() {
        return estoque;
    }

    public void adicionarEstoque(int quantidade) {
        estoque += quantidade;
    }

    public void removerEstoque(int quantidade) {
        estoque -= quantidade;
    }
}