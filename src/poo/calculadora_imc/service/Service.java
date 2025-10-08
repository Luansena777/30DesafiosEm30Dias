package poo.calculadora_imc.service;

import poo.calculadora_imc.model.Atleta;
import poo.calculadora_imc.model.Pessoa;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public class Service {
    private final Map<Long, Pessoa> pessoas = new HashMap<>();

    public Pessoa cadastrarPessoa(String nome, double altura, double peso) {
        Pessoa pCadastrada = new Pessoa(nome, altura, peso);
        pessoas.put(pCadastrada.getId(), pCadastrada);
        return pCadastrada;
    }

    public Atleta cadastrarAtleta(String nome, double altura, double peso, String esporte) {
        Atleta aCadastrada = new Atleta(nome, altura, peso, esporte);
        pessoas.put(aCadastrada.getId(), aCadastrada);
        return aCadastrada;
    }

    public void exibirPessoas() {
        for (Map.Entry<Long, Pessoa> pessoaEntry : pessoas.entrySet()) {
            System.out.println(pessoaEntry);
        }
    }

    public Pessoa buscarPessoaById(Long id) {
        Pessoa p = pessoas.get(id);
        if (p == null) throw new NoSuchElementException("Pessoa não cadastrada.");
        return p;
    }
}
