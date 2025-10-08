package poo.calculadora_imc.model;

public class Atleta extends Pessoa{
    private String esporte;

    public Atleta(String nome, double altura, double peso, String esporte) {
        super(nome, altura, peso);
        this.esporte = esporte;
    }

    @Override
    public String toString() {
        return "Atleta{" +
                "id=" + getId() +
                ", nome='" + getNome() + '\'' +
                ", altura=" + getAltura() +
                ", peso=" + getPeso() +
                ", esporte=" + esporte +
                '}';
    }

    public String getEsporte() {
        return esporte;
    }

    public void setEsporte(String esporte) {
        this.esporte = esporte;
    }
}
