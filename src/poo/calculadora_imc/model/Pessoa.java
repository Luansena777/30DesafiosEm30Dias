package poo.calculadora_imc.model;

import java.util.concurrent.atomic.AtomicLong;

public class Pessoa {
    private final Long id;
    private final String nome;
    private double altura;
    private double peso;
    private static final AtomicLong ID = new AtomicLong(0);

    public Pessoa(String nome, double altura, double peso) {
        if (altura <= 0 || peso <= 0) throw new IllegalArgumentException("Insira valores positivos.");
        this.id = ID.getAndIncrement();
        this.nome = nome;
        this.altura = altura;
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "Pessoa{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", altura=" + altura +
                ", peso=" + peso +
                '}';
    }

    public double getAltura() {
        return altura;
    }

    public double getPeso() {
        return peso;
    }

    public String getNome() {
        return nome;
    }

    public Long getId() {
        return id;
    }

}
