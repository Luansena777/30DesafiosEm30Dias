package poo.biblioteca.service;

import poo.biblioteca.exception.NotFoundException;
import poo.biblioteca.model.Usuario;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UsuarioService {
    private final Map<Long, Usuario> usuarios = new HashMap<>();

    public Usuario cadastrarUsuario(String nome, String email) {
        Usuario user = new Usuario(nome, email);
        usuarios.put(user.getId(), user);
        return user;
    }

    public Usuario buscarUserById(Long id) {
        Usuario user = usuarios.get(id);
        if (user == null) throw new NotFoundException("Usuario não encontrado " + id);
        return user;
    }

    public List<Usuario> findAllUsers() {
        return new ArrayList<>(usuarios.values());
    }


}
