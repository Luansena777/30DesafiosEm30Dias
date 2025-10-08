package poo.biblioteca.service;

import poo.biblioteca.exception.AlreadyBorrowedException;
import poo.biblioteca.exception.BusinessException;
import poo.biblioteca.exception.NotFoundException;
import poo.biblioteca.model.Autor;
import poo.biblioteca.model.Livro;
import poo.biblioteca.model.Usuario;

import java.util.*;

public class LivroService {
    private final Map<Long, Livro> livros = new HashMap<>();
    private final AutorService autorService;
    private final UsuarioService usuarioService;

    public LivroService(AutorService autorService, UsuarioService usuarioService) {
        this.autorService = autorService;
        this.usuarioService = usuarioService;
    }

    public Livro cadastrarLivro(String titulo, Long autorId, String isbn) {
        Autor a = autorService.buscarAutorById(autorId);
        Livro livro = new Livro(titulo, a, isbn);
        livros.put(livro.getId(), livro);
        return livro;
    }

    public Livro buscarLivroPorId(Long id) {
        Livro l = livros.get(id);
        if (l == null) throw new NotFoundException("Livro não encontrado " + id);
        return l;
    }

    public void emprestarLivro(Long livroId, Long userId) {
        Livro l = buscarLivroPorId(livroId);
        Usuario u = usuarioService.buscarUserById(userId);
        if (l.isEmprestado()) {
            throw new AlreadyBorrowedException("Livro '" + l.getTitulo() + "' já emprestado.");
        }
        l.marcarEmprestado(u.getId());
    }

    public void devolverLivro(Long livroId, Long userId) {
        Livro l = buscarLivroPorId(livroId);
        if (!l.isEmprestado()) throw new BusinessException("Livro não está emprestado");
        if (!Objects.equals(l.getEmprestadoParaUsuarioId(), userId)) {
            throw new BusinessException("Livro não está emprestado para esse usuário");
        }
        l.devolver();
    }

    public List<Livro> findlAllLivros() {
        return new ArrayList<>(livros.values());
    }

    public List<Livro> listarLivrosDisponiveis() {
        List<Livro> livroDisponiveis = new ArrayList<>();
        for (Livro value : livros.values()) {
            if (!value.isEmprestado()) {
                livroDisponiveis.add(value);
            }
        }
        return livroDisponiveis;
    }

    public List<Livro> listarLivrosEmprestados() {
        List<Livro> livroEmprestados = new ArrayList<>();
        for (Livro value : livros.values()) {
            if (value.isEmprestado()) {
                livroEmprestados.add(value);
            }
        }
        return livroEmprestados;
    }
}
