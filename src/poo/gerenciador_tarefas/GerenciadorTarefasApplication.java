package poo.gerenciador_tarefas;

import poo.gerenciador_tarefas.model.Tarefa;
import poo.gerenciador_tarefas.service.TarefaService;

public class GerenciadorTarefasApplication {
    public static void main(String[] args) {
        TarefaService tarefaService = new TarefaService();

        Tarefa t1 = tarefaService.adicionarTarefa(1, "Orar");
        Tarefa t2 = tarefaService.adicionarTarefa(1, "Estudar");
        Tarefa t3 = tarefaService.adicionarTarefa(2, "Arrumar a Cama");
        Tarefa t4 = tarefaService.adicionarTarefa(3, "Tomar café");
//        Tarefa t5 = tarefaService.adicionarTarefa(0, "Ler");

        tarefaService.listarTarefas();

        tarefaService.marcarConcluida(t4);
        System.out.println("=================================");
        System.out.println("Tarefas");
        tarefaService.listarTarefas();
        tarefaService.marcarConcluida(t2);

        System.out.println("=================================");
        System.out.println("Tarefas Concluidas");
        tarefaService.listarTarefasConcluidas();
        System.out.println("=================================");

        tarefaService.listarTarefas();


    }
}
