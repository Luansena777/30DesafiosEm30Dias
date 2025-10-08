package poo.gerenciador_tarefas.model;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

public class Tarefa {
    private Long id;
    private int prioridade;
    private final String descricao;
    private boolean concluida = false;
    private static final AtomicLong NEXT_ID = new AtomicLong();

    public Tarefa(int prioridade, String descricao) {
        if (prioridade <= 0 || prioridade > 5) throw new IllegalArgumentException("Prioridade deve ser de 1-5");
        if (descricao.equals(" ") || descricao.isBlank()) throw new IllegalArgumentException("A descricao nao deve ser vazio ou nulo");
        this.id = NEXT_ID.getAndIncrement();
        this.prioridade = prioridade;
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return "Tarefa{" +
                "id=" + id +
                ", prioridade=" + prioridade +
                ", descricao='" + descricao + '\'' +
                ", concluida=" + concluida +
                '}';
    }


    public int getPrioridade() {
        return prioridade;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    public Long getId() {
        return id;
    }

    public void setPrioridade(int prioridade) {
        if (prioridade < 0) throw new IllegalArgumentException("Prioridade não pode ser negativa.");
        this.prioridade = prioridade;
    }
}
