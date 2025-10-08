package poo.biblioteca;

import poo.biblioteca.exception.AlreadyBorrowedException;
import poo.biblioteca.exception.BusinessException;
import poo.biblioteca.model.Autor;
import poo.biblioteca.model.Livro;
import poo.biblioteca.model.Usuario;
import poo.biblioteca.service.AutorService;
import poo.biblioteca.service.LivroService;
import poo.biblioteca.service.UsuarioService;

public class BibliotecaApplication {
    public static void main(String[] args) {
        AutorService autorService = new AutorService();
        UsuarioService usuarioService = new UsuarioService();
        LivroService livroService = new LivroService(autorService, usuarioService);

        // 1) Cadastrar autores
        Autor a1 = autorService.cadastrarAutor("George Orwell");
        Autor a2 = autorService.cadastrarAutor("J. K. Rowling");

        // 2) Cadastrar livros
        Livro l1 = livroService.cadastrarLivro("1984", a1.getId(), "ISBN-1984");
        Livro l2 = livroService.cadastrarLivro("Animal Farm", a1.getId(), "ISBN-AF");
        Livro l3 = livroService.cadastrarLivro("Harry Potter e a Pedra Filosofal", a2.getId(), "ISBN-HP1");

        // 3) Cadastrar usuários
        Usuario u1 = usuarioService.cadastrarUsuario("Alice", "alice@example.com");
        Usuario u2 = usuarioService.cadastrarUsuario("Bob", "bob@example.com");

        System.out.println("=== Todos os livros ===");
        livroService.findlAllLivros().forEach(System.out::println);

        // 4) Emprestar um livro
        livroService.emprestarLivro(l1.getId(), u2.getId());

        // 5) Tentar emprestar o mesmo livro novamente (deve lançar exceção)
        try {
            livroService.emprestarLivro(l1.getId(), u2.getId());
        } catch (AlreadyBorrowedException ex) {
            System.out.println("Erro esperado ao tentar emprestar novamente: " + ex.getMessage());
        }

        // 6) Listar disponíveis e emprestados
        System.out.println("\n=== Livros disponíveis ===");
        livroService.listarLivrosDisponiveis().forEach(System.out::println);

        System.out.println("\n=== Livros emprestados ===");
        livroService.listarLivrosEmprestados().forEach(System.out::println);

        // 7) Devolver um livro
        livroService.devolverLivro(l1.getId(), u2.getId());

        System.out.println("\n=== Estado final dos livros ===");
        livroService.findlAllLivros().forEach(System.out::println);

        // 8) Tentar devolver livro que não está emprestado
        try {
            livroService.devolverLivro(l2.getId(), u1.getId());
        } catch (BusinessException ex) {
            System.out.println("\nErro esperado ao tentar devolver livro não emprestado: " + ex.getMessage());
        }
    }
}
