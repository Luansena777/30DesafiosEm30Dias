package poo.calculadora_imc.model;

public class DetalheIMC {
    private Pessoa individuo;
    private double imc;
    private String classificacao;

    public DetalheIMC(Pessoa individuo) {
        this.individuo = individuo;
    }

    public DetalheIMC(Pessoa individuo, double imc, String classificacao) {
        this(individuo);
        this.imc = imc;
        this.classificacao = classificacao;
    }

    @Override
    public String toString() {
        return "DetalheIMC{" +
                "individuo=" + individuo +
                ", imc=" + imc +
                ", classificacao='" + classificacao + '\'' +
                '}';
    }

    public Pessoa getIndividuo() {
        return individuo;
    }

    public String getClassificacao() {
        return classificacao;
    }

    public double getImc() {
        return imc;
    }
}
