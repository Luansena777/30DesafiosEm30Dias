package poo.biblioteca.model;

import java.util.concurrent.atomic.AtomicLong;


public class Usuario {
    private final long id;
    private final String nome;
    private final String email;
    private static final AtomicLong NEXT_ID = new AtomicLong();


    public Usuario(String nome, String email) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("O nome do Usuario é obrigatório");
        if (email == null) throw new IllegalArgumentException("Email é obrigatório");
        this.id = NEXT_ID.getAndIncrement();
        this.nome = nome.trim();
        this.email = email.trim();
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}
