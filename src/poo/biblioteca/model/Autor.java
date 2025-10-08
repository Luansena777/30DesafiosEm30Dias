package poo.biblioteca.model;

import java.util.concurrent.atomic.AtomicLong;

public class Autor {
    private final Long id;
    private final String name;
    private static final AtomicLong NEXT_ID = new AtomicLong();

    public Autor(String name) {
        if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("O nome do autor é obrigatório");
        }
        this.id = NEXT_ID.getAndIncrement();
        this.name = name.trim();
    }

    @Override
    public String toString() {
        return "Autor{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
