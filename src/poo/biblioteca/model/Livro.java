package poo.biblioteca.model;

import poo.biblioteca.exception.AlreadyBorrowedException;

import java.time.LocalDate;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

public class Livro {
    private final Long id;
    private final String titulo;
    private final Autor autor;
    private final String isbn;
    private static final AtomicLong NEXT_ID = new AtomicLong();


    private boolean emprestado = false;
    private Long emprestadoParaUsuarioId;
    private LocalDate dataEmprestimo;

    public Livro(String titulo, Autor autor, String isbn) {
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("O nome do autor é obrigatório");
        if (autor == null) throw new IllegalArgumentException("Autor é obrigatório");
        this.id = NEXT_ID.getAndIncrement();
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn == null ? "" : isbn.trim();
    }

    public void marcarEmprestado(Long userId) {
        if (emprestado) throw new AlreadyBorrowedException("Livro já emprestado");
        this.emprestado = true;
        this.emprestadoParaUsuarioId = userId;
        this.dataEmprestimo = LocalDate.now();
    }

    public void devolver() {
        if (!emprestado) throw new IllegalArgumentException("Livro não está emprestado");
        this.emprestado = false;
        this.emprestadoParaUsuarioId = null;
        this.dataEmprestimo = null;
    }

    @Override
    public String toString() {
        return "Livro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor=" + autor +
                ", isbn='" + isbn + '\'' +
                ", emprestado='" + emprestado + '\'' +
                (emprestado ? " paraUserId=" + emprestadoParaUsuarioId + ", data=" + dataEmprestimo : "") +
                '}';
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isEmprestado() {
        return emprestado;
    }

    public Long getEmprestadoParaUsuarioId() {
        return emprestadoParaUsuarioId;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }
}