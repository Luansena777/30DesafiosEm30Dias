package poo.calculadora_imc.service;

import poo.calculadora_imc.model.Atleta;
import poo.calculadora_imc.model.DetalheIMC;
import poo.calculadora_imc.model.Pessoa;

import java.util.ArrayList;
import java.util.List;

public class CalculadoraIMCService {
    private final List<DetalheIMC> historico = new ArrayList<>();

    public DetalheIMC calcularIMC(Pessoa pessoa) {
        return executarCalculoERegistro(pessoa, pessoa.getPeso());
    }

    public DetalheIMC calcularIMC(Atleta atleta) {
        double pesoAjustado = atleta.getPeso() - 4;
        return executarCalculoERegistro(atleta, pesoAjustado);
    }

    public void exibirHistorico() {
        for (DetalheIMC c : historico) {
            System.out.println(c);
        }
    }

    private String auxClassificacaoIMC(double imc) {
        String classificacao = "";
        if (imc < 16) {
            classificacao = "Magreza Grau III";
        } else if (imc < 17) {
            classificacao = "Magreza Grau II";
        } else if (imc < 18.5) {
            classificacao = "Magreza Grau I";
        } else if (imc < 25) {
            classificacao = "Peso Normal";
        } else if (imc < 30) {
            classificacao = "Pré-Obesidade";
        } else if (imc < 35) {
            classificacao = "Obesidade Moderada (Grau I)";
        } else if (imc < 40) {
            classificacao = "Obesidade Severa (Grau II)";
        } else {
            classificacao = "Obesidade Morbida (Grau III)";
        }
        return classificacao;
    }

    private DetalheIMC executarCalculoERegistro(Pessoa pessoa, double pesoAjustado) {
        if (pessoa.getAltura() <= 0)
            throw new IllegalArgumentException("Não é possivel divisão por zero.");

        double imc = pesoAjustado / Math.pow(pessoa.getAltura(), 2);
        String classificacao = auxClassificacaoIMC(imc);
        DetalheIMC resultImc = new DetalheIMC(pessoa, imc, classificacao);

        historico.add(resultImc);
        return resultImc;
    }


}
