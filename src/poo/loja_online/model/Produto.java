package poo.loja_online.model;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

public class Produto {
    private Long id;
    private String name;
    private String descricao;
    private double preco;
    private int quantidade;
    private static AtomicLong NEXT_ID = new AtomicLong(1);

    public Produto(String name, String descricao, double preco, int quantidade) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("O nome é obrigatório.");
        if (preco < 0) throw new IllegalArgumentException("O preço deve ser zero ou maior.");
        if (quantidade < 0) throw new IllegalArgumentException("A quantidade deve ser zero ou maior.");
        this.id = NEXT_ID.getAndIncrement();
        this.name = name;
        this.descricao = descricao;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return String.format(
                "Produto{id=%d, nome='%s', descricao='%s', preco=%.2f, quantidade=%d}",
                id, name, descricao, preco, quantidade
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Produto produto = (Produto) o;
        return Objects.equals(name, produto.name) && Objects.equals(descricao, produto.descricao);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, descricao);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public static AtomicLong getNextId() {
        return NEXT_ID;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("O nome é obrigatório.");
        this.name = name;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setPreco(double preco) {
        if (preco < 0) throw new IllegalArgumentException("O preço deve ser zero ou maior.");
        this.preco = preco;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade < 0) throw new IllegalArgumentException("A quantidade deve ser zero ou maior.");
        this.quantidade = quantidade;
    }
}
