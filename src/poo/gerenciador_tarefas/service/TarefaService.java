package poo.gerenciador_tarefas.service;

import poo.gerenciador_tarefas.model.Tarefa;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

public class TarefaService {
    private List<Tarefa> tarefas = new ArrayList<>();
    private List<Tarefa> tarefasConcluidas = new ArrayList<>();

    public Tarefa adicionarTarefa(int prioridade, String descricao) {
        Tarefa t = new Tarefa(prioridade, descricao);
        tarefas.add(t);
        return t;
    }

    public void marcarConcluida(Tarefa tarefa) {
        Tarefa tarefaById = buscarTarefaById(tarefa.getId());
            tarefaById.setConcluida(true);
            tarefasConcluidas.add(tarefaById);
            tarefas.remove(tarefaById);

    }

    private Tarefa buscarTarefaById(Long id) {
        for (Tarefa tarefa : tarefas) {
            if (Objects.equals(tarefa.getId(), id)) {
                return tarefa;
            }
        }
        throw new NoSuchElementException("A tarefa solicitada não está pendente.");
    }

    public void listarTarefas() {
        if (tarefas.isEmpty()){
            System.out.println("Lista vazia.");
            return;
        }
        for (Tarefa tarefa : tarefas) {
            System.out.println(tarefa);
        }
    }

    public void listarTarefasConcluidas() {
        if (tarefas.isEmpty()){
            System.out.println("Lista vazia.");
            return;
        }
        for (Tarefa tarefa : tarefasConcluidas) {
            System.out.println(tarefa);
        }
    }
}
